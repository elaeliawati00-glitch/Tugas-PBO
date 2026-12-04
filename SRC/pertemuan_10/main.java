
package SRC.pertemuan_10;

public class main {
    public static void main(String[] args) {

        // Membuat objek hewan terbang
        hewan elang = new hewan_terbang(
            "Elang",
            "karnifora",
            "Paruh",
            "Hutan",
            10.0
        );

        // Membuat objek hewan laut
        hewan buntal = new laut(
            "Ikan buntal",
            "omnivora",
            "Racun",
            "Laut tropis",
            "Dapat mengembungkan tubuhnya"
        );

        // Menampilkan data hewan terbang
        System.out.println("===== HEWAN TERBANG =====");
        elang.tampilkannama();
        elang.tampilkanjenishewan();
        elang.tampilkansenjata();
        elang.tampilkanhaabitat();

        // Menampilkan data tambahan elang
        ((hewan_terbang) elang).tampilkanlebarsayap();


        // Menampilkan data hewan laut
        System.out.println("\n===== HEWAN LAUT =====");
        buntal.tampilkannama();
        buntal.tampilkanjenishewan();
        buntal.tampilkansenjata();
        buntal.tampilkanhaabitat();

        // Menampilkan data tambahan ikan buntal
        ((laut) buntal).tampilkankeunikan();
    }
}
