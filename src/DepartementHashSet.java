import java.util.*;

public class DepartementHashSet implements IDepartement<Departement> {

    private Set<Departement> departements;

    public DepartementHashSet() {
        departements = new HashSet<>();
    }

    // ✅ Ajouter
    @Override
    public void ajouterDepartement(Departement d) {
        if (departements.add(d)) {
            System.out.println("Département ajouté avec succès.");
        } else {
            System.out.println("Département déjà existant !");
        }
    }

    // ✅ Rechercher par nom
    @Override
    public boolean rechercherDepartement(String nomDepartement) {
        for (Departement d : departements) {
            if (d.getNomDepartement().equalsIgnoreCase(nomDepartement)) {
                return true;
            }
        }
        return false;
    }

    // ✅ Rechercher par objet
    @Override
    public boolean rechercherDepartement(Departement d) {
        return departements.contains(d);
    }

    // ✅ Supprimer
    @Override
    public void supprimerDepartement(Departement d) {
        if (departements.remove(d)) {
            System.out.println("Département supprimé avec succès.");
        } else {
            System.out.println("Département introuvable !");
        }
    }

    // ✅ Afficher
    @Override
    public void afficherDepartements() {
        if (departements.isEmpty()) {
            System.out.println("Aucun département.");
        } else {
            for (Departement d : departements) {
                System.out.println(d);
            }
        }
    }

    // ✅ Trier par ID
    @Override
    public void trierDepartementsParId() {
        List<Departement> list = new ArrayList<>(departements);
        list.sort(Comparator.comparingInt(Departement::getId));

        System.out.println("---- Tri par ID ----");
        for (Departement d : list) {
            System.out.println(d);
        }
    }

    // ✅ Trier par Nom puis Nombre d'employés
    @Override
    public void trierDepartementsParNomEtNombreEmployes() {
        List<Departement> list = new ArrayList<>(departements);

        list.sort(Comparator
                .comparing(Departement::getNomDepartement)
                .thenComparingInt(Departement::getNombreEmployes));

        System.out.println("---- Tri par Nom & Nombre Employés ----");
        for (Departement d : list) {
            System.out.println(d);
        }
    }
}
