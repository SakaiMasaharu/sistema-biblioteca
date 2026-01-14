package src;

public class Autor {

    private int id; // ID vindo do banco
    private String nome;

    public Autor(String nome) {
        this.nome = nome;
    }

    /* Usado pelo DAO ao ler do banco */
    public Autor(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }
}