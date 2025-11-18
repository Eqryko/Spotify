public class Artista {
    private int id;
    private String nome;
    private String paese;
    private String genere;
    private Canzone[] canzoni;

    public Artista(int id, String nome, String paese, String genere) {
        this.id = id;
        this.nome = nome;
        this.paese = paese;
        this.genere = genere;
    }

    public Artista(String nome, String paese, String genere) {
        this.nome = nome;
        this.paese = paese;
        this.genere = genere;
    }

    @Override
    public String toString() {
        return id + "\t" +  nome + "\t" + paese + "\t" + genere + "\n";
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getPaese() {
        return paese;
    }

    public String getGenere() {
        return genere;
    }
}
