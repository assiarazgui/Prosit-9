public class Main {
    public static void main(String[] args) {

        Departement d1 = new Departement(1, "Informatique", 20);
        Departement d2 = new Departement(2, "RH", 10);
        Departement d3 = new Departement(3, "Marketing", 15);

        DepartementHashSet gestion = new DepartementHashSet();

        gestion.ajouterDepartement(d1);
        gestion.ajouterDepartement(d2);
        gestion.ajouterDepartement(d3);

        System.out.println("\nRecherche RH : " + gestion.rechercherDepartement("RH"));

        System.out.println("\nListe des départements :");
        gestion.afficherDepartements();

        System.out.println("\nTri par ID :");
        gestion.trierDepartementsParId();

        System.out.println("\nTri par Nom & Nombre d'employés :");
        gestion.trierDepartementsParNomEtNombreEmployes();

        gestion.supprimerDepartement(d2);

        System.out.println("\nAprès suppression RH :");
        gestion.afficherDepartements();
    }
}
