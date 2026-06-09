package documento;

public class Usuario {
    public enum Perfil { ADMIN, LEITOR }

    private String nome;
    private Perfil perfil;

    public Usuario(String nome, Perfil perfil) {
        this.nome = nome;
        this.perfil = perfil;
    }

    public String getNome()  { return nome; }
    public Perfil getPerfil() { return perfil; }
}
