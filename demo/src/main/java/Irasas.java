import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "irasas")
public class Irasas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String pavadinimas;
    private String kategorija;
    private double suma;
    private String data;
    private IrasoTipas tipas;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    public Irasas() {
    }

    public Irasas(int id, String pavadinimas, String kategorija, double suma, String data, IrasoTipas tipas) {
        this.id = id;
        this.pavadinimas = pavadinimas;
        this.kategorija = kategorija;
        this.suma = suma;
        this.data = data;
        this.tipas = tipas;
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
    public Double getSuma() {
        return suma;
    }
    public IrasoTipas getTipas() {
        return tipas;
    }
    public User getUser(){
        return user;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setPavadinimas(String pavadinimas) {
        this.pavadinimas = pavadinimas;
    }
    public void setKategorija(String kategorija) {
        this.kategorija = kategorija;
    }
    public void setSuma(double suma) {
        this.suma = suma;
    }
    public void setData(String data) {
        this.data = data;
    }
    public void setTipas(IrasoTipas tipas) {
        this.tipas = tipas;
    }
    public void setUser(User user) {
        this.user = user;
    }
}
