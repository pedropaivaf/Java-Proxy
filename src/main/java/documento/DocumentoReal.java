package documento;

public class DocumentoReal implements Documento {
    private String titulo;
    private String conteudo;

    public DocumentoReal(String titulo, String conteudo) {
        this.titulo = titulo;
        this.conteudo = conteudo;
    }

    @Override
    public String ler() {
        return "[" + titulo + "] " + conteudo;
    }

    @Override
    public boolean editar(String novoConteudo) {
        this.conteudo = novoConteudo;
        return true;
    }
}
