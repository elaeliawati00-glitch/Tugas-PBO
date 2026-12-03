import java.util.Scanner;

class Fruits {
    protected String nama;
    protected String warna;

    public Fruits(String nama, String warna) {
        this.nama = nama;
        this.warna = warna;
    }
    public void tampilkanBuah() {
        System.out.println("Nama buah  : " + nama);
        System.out.println("Warna buah : " + warna);
    }
}

class Apple extends Fruits {

    public Apple(String warna) {
        super("Apel", warna);
    }
    public void dimakan() {
        System.out.println("Apel dapat dimakan langsung.");
    }
}

class Banana extends Fruits {

    public Banana(String warna) {
        super("Pisang", warna);
    }
    public void dimakan() {
        System.out.println("Pisang dapat dimakan langsung.");
    }
}

class Citrus extends Fruits {
    public Citrus(String nama, String warna) {
        super(nama, warna);
    }
    public void rasaAsam() {
        System.out.println(nama + " memiliki rasa segar.");
    }
}

class Orange extends Citrus {
    public Orange() {
        super("Jeruk", "Orange");
    }
    public void dimakan() {
        System.out.println("Jeruk dapat dimakan langsung.");
    }
    public void diolah() {
        System.out.println("Jeruk dapat diolah menjadi jus.");
    }
}

public class quis8_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== PILIH BUAH ===");
        System.out.println("1. Apel");
        System.out.println("2. Pisang");
        System.out.println("3. Jeruk");
        System.out.print("Pilih buah: ");
        int pilih = input.nextInt();

        if (pilih == 1) {
            Apple a1 = new Apple("Merah");
            a1.tampilkanBuah();
            a1.dimakan();

        } else if (pilih == 2) {
            Banana b1 = new Banana("Kuning");
            b1.tampilkanBuah();
            b1.dimakan();

        } else if (pilih == 3) {
            Orange o1 = new Orange();
            o1.tampilkanBuah();
            o1.rasaAsam();
            o1.dimakan();
            o1.diolah();
        } else {
            System.out.println("Pilihan tidak tersedia.");
        }
        input.close();
    }
}
