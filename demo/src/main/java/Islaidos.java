import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "islaidos")
public class Islaidos {
    @Id
    private int id;
    private String pavadinimas;
    private String kategorija;
    private double suma;
    private String data;

    public Islaidos(int id, String pavadinimas, String kategorija, double suma, String data) {
        this.id = id;
        this.pavadinimas = pavadinimas;
        this.kategorija = kategorija;
        this.suma = suma;
        this.data = data;
    }

    public int getId() {
        return id;
    }

    public String getPavadinimas() {
        return pavadinimas;
    }

    public String getKategorija() {
        return kategorija;
    }

    public String getData() {
        return data;
    }

    public double getSuma() {
        return suma;
    }
}
