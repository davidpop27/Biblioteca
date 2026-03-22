📚 Sistem de Gestiune Bibliotecă (Java)
O aplicație consolă simplă și eficientă realizată în Java pentru gestionarea inventarului unei biblioteci, evidența împrumuturilor și administrarea categoriilor de cărți.

🚀 Funcționalități
Aplicația oferă un meniu interactiv cu următoarele opțiuni:

Afișare Cărți: Vizualizarea tuturor cărților disponibile, a categoriilor acestora și a numărului de exemplare.

Adăugare Carte: Introducerea de noi volume în baza de date a bibliotecii.

Împrumut Carte: Scăderea stocului disponibil și atribuirea unei cărți unui utilizator.

Returnare Carte: Actualizarea stocului la returnarea cărții de către o persoană.

Căutare după Prefix: Filtrarea rapidă a cărților folosind primele litere din titlu.

Transfer Categorie: Modificarea dinamica a categoriei unei cărți existente.

🛠️ Structura Proiectului
Codul utilizează colectiile standard din Java pentru performanță optimă:

HashMap: Pentru stocarea cărților și a evidenței împrumuturilor (căutare rapidă după cheie).

ArrayList: Pentru gestionarea listelor de persoane și a cărților per utilizator.

HashSet: Pentru menținerea unei liste unice de categorii.

💻 Cum se rulează
Asigură-te că ai Java JDK instalat (versiunea 8 sau mai recentă).

Descarcă fișierul Main.java (sau fișierele corespunzătoare).

Compilează codul:

Bash
javac Main.java
Rulează aplicația:

Bash
java Main
📝 Exemplu de utilizare
La pornire, aplicația vine pre-populată cu câteva date de test (Matematică, Literatură, Limbi Străine). Interfața în consolă va arăta astfel:

Plaintext
1. Afisare carti
2. Adaugare carte
3. Imprumut carte
...
Alege o opțiune:
