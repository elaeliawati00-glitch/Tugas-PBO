import java.util.Scanner;

public class LuasBangun {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //luas segitiga 
        System.out.println("=== Luas Segitiga ===");
        System.out.print("Masukkan alas: ");
        double alas = input.nextDouble();
        System.out.print("Masukkan tinggi: ");
        double tinggi = input.nextDouble();
        double luasSegitiga = Math.PI * alas * tinggi;
        System.out.println("Luas segitiga = " + luasSegitiga);

        //laus persegi panjang
        System.out.println("\n=== Luas Persegi Panjang ===");
        System.out.print("Masukkan panjang: ");
        double panjang = input.nextDouble();
        System.out.print("Masukkan lebar: ");
        double lebar = input.nextDouble();
        double luasPersegiPanjang = panjang * lebar;
        System.out.println("Luas persegi panjang = " + luasPersegiPanjang);

        //keliling lingkaran 
        System.out.println("\n=== Keliling Lingkaran ===");
        System.out.print("Masukkan jari-jari: ");
        double jariJari = input.nextDouble();
        double kelilingLingkaran = 2 * Math.PI * jariJari;
        System.out.println("Keliling lingkaran = " + kelilingLingkaran);
        input.close();
    }
}
