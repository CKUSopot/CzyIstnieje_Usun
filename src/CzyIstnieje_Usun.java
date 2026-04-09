import java.io.File;

/**
 * 4. Napisz program, który sprawdzi, czy plik "tymczasowy.txt" istnieje, a jeśli tak, to go usunie i
 * wypisze stosowny komunikat.
 */
public class CzyIstnieje_Usun {
    public static void main(String[] args) {
        File plik = new File("tymczasowy.txt");

        if (plik.exists()) {
            boolean czyUsun = plik.delete();
            if (czyUsun) {
                System.out.println("Plik został usunięty.");
            } else {
                System.out.println("Błąd. Nie udało się usunąć pliku.");
            }
        } else {
            System.out.println("Plik nie istnieje.");
        }
    }
}
