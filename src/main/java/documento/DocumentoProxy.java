package documento;

public class DocumentoProxy implements Documento {
    private DocumentoReal documentoReal;
    private Usuario usuario;

    public DocumentoProxy(DocumentoReal documentoReal, Usuario usuario) {
        this.documentoReal = documentoReal;
        this.usuario = usuario;
    }

    @Override
    public String ler() {
        return documentoReal.ler();
    }

    @Override
    public boolean editar(String novoConteudo) {
        if (usuario.getPerfil() == Usuario.Perfil.ADMIN) {
            return documentoReal.editar(novoConteudo);
        }
        return false;
    }
}
