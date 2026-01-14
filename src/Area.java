package src;

public class Area {

    private int id;
    private String descricao;

    public Area(String descricao) {
        this.descricao = descricao;
    }

    public Area(int id, String descricao) {
        this.id = id;
        this.descricao = descricao;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }
}