public class Buku {
    private String judul;
    private String author;
    private boolean ada;

    public Buku(String judul, String author) {
        this.judul = judul;
        this.author = author;
        this.ada= true;
    }

    public String getJudul() {
        return judul;
    }

    public String getAuthor() {
        return author;
    }

    public boolean ada() {
        return ada;
    }

    public void borrowBook() {
        if (ada) {
            ada = false;
            System.out.println("Horee! Buku \"" + judul + "\" berhasil dipinjem. Janlup balikin lho!");
        } else {
            System.out.println("Buku \"" + judul + "\" lagi engga tersedia nih :(, yang lain yaa!");
        }
    }

    public void returnBook() {
        ada = true;
        System.out.println("Buku \"" + judul + "\" telah dikembalikan. Makasih yaa udah tanggungjawab");
    }

    public void infokamu() {
        System.out.println("Judul: " + judul + " | Penulis: " + author + " | Status: " + (ada ? "Tersedia" : "Dipinjam"));
    }
}
