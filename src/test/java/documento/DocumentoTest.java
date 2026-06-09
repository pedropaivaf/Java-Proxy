package documento;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DocumentoTest {

    DocumentoReal real;
    Usuario admin;
    Usuario leitor;

    @BeforeEach
    public void setUp() {
        real   = new DocumentoReal("Contrato", "Conteudo original");
        admin  = new Usuario("Carlos", Usuario.Perfil.ADMIN);
        leitor = new Usuario("Ana", Usuario.Perfil.LEITOR);
    }

    // Leitura: qualquer perfil pode ler

    @Test
    public void devePermitirLeituraParaAdmin() {
        Documento proxy = new DocumentoProxy(real, admin);
        System.out.println("[PROXY] ler() com perfil ADMIN");
        String conteudo = proxy.ler();
        System.out.println("  -> " + conteudo);
        assertTrue(conteudo.contains("Contrato"));
        assertTrue(conteudo.contains("Conteudo original"));
    }

    @Test
    public void devePermitirLeituraParaLeitor() {
        Documento proxy = new DocumentoProxy(real, leitor);
        System.out.println("[PROXY] ler() com perfil LEITOR");
        String conteudo = proxy.ler();
        System.out.println("  -> " + conteudo);
        assertTrue(conteudo.contains("Contrato"));
    }

    // Edição: apenas ADMIN

    @Test
    public void devePermitirEdicaoParaAdmin() {
        Documento proxy = new DocumentoProxy(real, admin);
        System.out.println("[PROXY] editar() com perfil ADMIN");
        boolean resultado = proxy.editar("Novo conteudo aprovado");
        System.out.println("  -> retornou: " + resultado + " (esperado: true)");
        assertTrue(resultado);
        assertTrue(proxy.ler().contains("Novo conteudo aprovado"));
    }

    @Test
    public void naoDevePermitirEdicaoParaLeitor() {
        Documento proxy = new DocumentoProxy(real, leitor);
        System.out.println("[PROXY] editar() com perfil LEITOR (bloqueado)");
        boolean resultado = proxy.editar("Tentativa nao autorizada");
        System.out.println("  -> retornou: " + resultado + " (esperado: false)");
        assertFalse(resultado);
    }

    @Test
    public void devePreservarConteudoOriginalAposEdicaoNegada() {
        Documento proxy = new DocumentoProxy(real, leitor);
        proxy.editar("Conteudo nao autorizado");
        System.out.println("[PROXY] conteudo deve permanecer original apos edicao bloqueada");
        String conteudo = proxy.ler();
        System.out.println("  -> " + conteudo);
        assertTrue(conteudo.contains("Conteudo original"));
        assertFalse(conteudo.contains("Conteudo nao autorizado"));
    }

    @Test
    public void deveAtualizarConteudoAposEdicaoAutorizada() {
        Documento proxy = new DocumentoProxy(real, admin);
        proxy.editar("Versao final do contrato");
        System.out.println("[PROXY] conteudo atualizado apos edicao autorizada");
        String conteudo = proxy.ler();
        System.out.println("  -> " + conteudo);
        assertTrue(conteudo.contains("Versao final do contrato"));
    }

    @Test
    public void devePermitirMultiplasEdicoesComoAdmin() {
        Documento proxy = new DocumentoProxy(real, admin);
        proxy.editar("Versao 1");
        proxy.editar("Versao 2");
        System.out.println("[PROXY] multiplas edicoes como ADMIN");
        String conteudo = proxy.ler();
        System.out.println("  -> " + conteudo + " (esperado: Versao 2)");
        assertTrue(conteudo.contains("Versao 2"));
    }
}
