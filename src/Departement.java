import java.util.Objects;

public class Departement {

    private int id;
    private String nomDepartement;
    private int nombreEmployes;

    // ✅ Constructeur par défaut
    public Departement() {
    }

    // ✅ Constructeur paramétré
    public Departement(int id, String nomDepartement, int nombreEmployes) {
        this.id = id;
        this.nomDepartement = nomDepartement;
        this.nombreEmployes = nombreEmployes;
    }

    // ✅ Getters & Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomDepartement() {
        return nomDepartement;
    }

    public void setNomDepartement(String nomDepartement) {
        this.nomDepartement = nomDepartement;
    }

    public int getNombreEmployes() {
        return nombreEmployes;
    }

    public void setNombreEmployes(int nombreEmployes) {
        this.nombreEmployes = nombreEmployes;
    }

    // ✅ equals basé sur id et nom
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Departement)) return false;
        Departement d = (Departement) obj;
        return id == d.id && Objects.equals(nomDepartement, d.nomDepartement);
    }

    // ✅ Important pour HashSet
    @Override
    public int hashCode() {
        return Objects.hash(id, nomDepartement);
    }

    // ✅ toString
    @Override
    public String toString() {
        return "Departement{" +
                "id=" + id +
                ", nom='" + nomDepartement + '\'' +
                ", nombreEmployes=" + nombreEmployes +
                '}';
    }
}
