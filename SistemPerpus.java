
import java.util.ArrayList;
public class SistemPerpus {
    ArrayList<Buku> books = new ArrayList<>();

    public void addBook(Buku book) {
        books.add(book);
    }

    public void showAllBooks() {
        System.out.println("\n=== DAFTAR BUKU ===");
        for (Buku b : books) {
            b.infokamu();
        }
    }

    public void searchBook(String keyword) {
        System.out.println("\nHasil pencarian untuk: " + keyword);
        boolean found = false;
        for (Buku b : books) {
            if (b.getJudul().toLowerCase().contains(keyword.toLowerCase())) {
                b.infokamu();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Tidak ada buku dengan judul tersebut.");
        }
    }

    public void borrowBook(String title) {
        for (Buku b : books) {
            if (b.getJudul().equalsIgnoreCase(title)) {
                b.borrowBook();
                return;
            }
        }
        System.out.println("Buku tidak ditemukan.");
    }

    public void returnBook(String title) {
        for (Buku b : books) {
            if (b.getJudul().equalsIgnoreCase(title)) {
                b.returnBook();
                return;
            }
        }
        System.out.println("Buku tidak ditemukan.");
    }
}
