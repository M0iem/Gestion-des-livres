public class BibliothequeApp { 
    public static void main(String[] args) { 
 
        Adherent adh = new Adherent("Ali", "Karim", "ali@mail.com", "0612345678", 22, 101); 
 
        Auteur aut = new Auteur("Hugo", "Victor", "vhugo@mail.com", "0677889900", 55, 500); 
 
        Livre livre = new Livre(12345, "Les Misérables", aut); 
 
        System.out.println("Adhérent : " + adh); 
        System.out.println("Livre : " + livre); 
    } 
} 
 