import java.util.*;

class Carte {
    String titlu;
    String categorie;
    int copiiDisponibile;

    public Carte(String titlu, String categorie, int copiiDisponibile) {
        this.titlu = titlu;
        this.categorie = categorie;
        this.copiiDisponibile = copiiDisponibile;
    }
}

class Biblioteca {
    private Map<String, Carte> carti = new HashMap<>();
    private Map<String, List<Carte>> cartiImprumutate = new HashMap<>();
    private Set<String> categorii = new HashSet<>();
    private List<String> persoane = new ArrayList<>();

    public void initializare() {
        categorii.addAll(Arrays.asList("Stiinta ", "Literatura ", "Limbi Straine "));
        persoane.addAll(Arrays.asList("Ion Popescu ", "Maria Ionescu ", "Matei Vasile "));
        carti.put("Matematica ", new Carte("Matematica ", "Stiinta ", 3));
        carti.put("Ion ", new Carte("Ion ", "Literatura 1", 2));
        carti.put("Limba Germana ", new Carte("Limba Germana ", "Limbi Straine ", 4));
    }

    public void afisareCarti() {
        for (Carte carte : carti.values()) {
            System.out.println(carte.titlu + " - " + carte.categorie + carte.copiiDisponibile);
        }
    }

    public void adaugareCarte(String titlu, String categorie, int copii) {
        carti.put(titlu, new Carte(titlu, categorie, copii));
    }

    public void imprumutCarte(String persoana, String titlu) {
        if (carti.containsKey(titlu) && carti.get(titlu).copiiDisponibile > 0) {
            carti.get(titlu).copiiDisponibile--;
            cartiImprumutate.putIfAbsent(persoana, new ArrayList<>());
            cartiImprumutate.get(persoana).add(carti.get(titlu));
        } else {
            System.out.println("Cartea nu este disponibila!");
        }
    }

    public void returnareCarte(String persoana, String titlu) {
        if (cartiImprumutate.containsKey(persoana)) {
            List<Carte> lista = cartiImprumutate.get(persoana);
            lista.removeIf(c -> c.titlu.equals(titlu));
            carti.get(titlu).copiiDisponibile++;
        }
    }

    public void cautareCarte(String prefix) {
        for (Carte carte : carti.values()) {
            if (carte.titlu.startsWith(prefix)) {
                System.out.println(carte.titlu);
            }
        }
    }

    public void transferCarte(String titlu, String categorieNoua) {
        if (carti.containsKey(titlu)) {
            carti.get(titlu).categorie = categorieNoua;
        }
    }

    public void meniu() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("1. Afisare carti");
            System.out.println("2. Adaugare carte");
            System.out.println("3. Imprumut carte");
            System.out.println("4. Returnare carte");
            System.out.println("5. Cautare carte");
            System.out.println("6. Transfer carte");
            System.out.println("7. Iesire");
            int optiune = scanner.nextInt();
            scanner.nextLine();

            switch (optiune) {
                case 1:
                    afisareCarti();
                    break;
                case 2:
                    System.out.print("Titlu: ");
                    String titlu = scanner.nextLine();
                    System.out.print("Categorie: ");
                    String categorie = scanner.nextLine();
                    System.out.print("Numar copii: ");
                    int copii = scanner.nextInt();
                    adaugareCarte(titlu, categorie, copii);
                    break;
                case 3:
                    System.out.print("Persoana: ");
                    String persoana = scanner.nextLine();
                    System.out.print("Titlu: ");
                    titlu = scanner.nextLine();
                    imprumutCarte(persoana, titlu);
                    break;
                case 4:
                    System.out.print("Persoana: ");
                    persoana = scanner.nextLine();
                    System.out.print("Titlu: ");
                    titlu = scanner.nextLine();
                    returnareCarte(persoana, titlu);
                    break;
                case 5:
                    System.out.print("Cautare: ");
                    String prefix = scanner.nextLine();
                    cautareCarte(prefix);
                    break;
                case 6:
                    System.out.print("Titlu: ");
                    titlu = scanner.nextLine();
                    System.out.print("Noua categorie: ");
                    categorie = scanner.nextLine();
                    transferCarte(titlu, categorie);
                    break;
                case 7:
                    return;
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        biblioteca.initializare();
        biblioteca.meniu();
    }
}
