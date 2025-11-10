
import java.util.Scanner;

public class Perpustakaan {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        SistemPerpus library = new SistemPerpus();

        // Tambah data awal
        library.addBook(new Buku("Laskar Pelangi", "Andrea Hirata"));
        library.addBook(new Buku("Cry or Better yet beg", "Solche"));
        library.addBook(new Buku("Doraemon", "Fujiko Fujio"));

        int pilihan;
        do {
            System.out.println("\n=== SISTEM PERPUSTAKAAN ===");
            System.out.println("1. Lihat semua buku");
            System.out.println("2. Mencari buku");
            System.out.println("3. Memninjam buku");
            System.out.println("4. Mengembalikan buku");
            System.out.println("0. Keluar dari menu");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine(); // hapus newline

            switch (pilihan) {
                case 1:
                    library.showAllBooks();
                    break;
                case 2:
                    System.out.print("Masukkan judul buku yang ingin dicari: ");
                    String keyword = input.nextLine();
                    library.searchBook(keyword);
                    break;
                case 3:
                    System.out.print("Masukkan judul buku yang ingin dipinjam: ");
                    String borrowTitle = input.nextLine();
                    library.borrowBook(borrowTitle);
                    break;
                case 4:
                    System.out.print("Masukkan judul buku yang ingin dikembalikan: ");
                    String returnTitle = input.nextLine();
                    library.returnBook(returnTitle);
                    break;
                case 0:
                    System.out.println("Makasih yaa udah pake sistem PerpusOO <3, SEE YA!");
                    break;
                default:
                    System.out.println("Waduh, pilihannya ngga ada, Ulangi lagi yaa <3");
            }
        } while (pilihan != 0);

        input.close();
    }

  
    }

