import java.util.Scanner;


public class diskon_terbatas3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan jumlah pembelian: Rp ");
        double pembelian = input.nextDouble();
        double diskon;

        if (pembelian >= 500000) {
            diskon = 0.20;
        } else if (pembelian >= 250000) {
            diskon = 0.10;
        } else if (pembelian >= 100000) {
            diskon = 0.05;
        } else {
            diskon = 0;
        }

        double jumlahDiskon = pembelian * diskon;
        double totalBayar = pembelian - jumlahDiskon;
        System.out.println("\n===== HASIL PEMBAYARAN =====");
        System.out.println("Jumlah Pembelian : Rp " + pembelian);
        System.out.println("Diskon           : " + (diskon * 100) + "%");
        System.out.println("Potongan Harga   : Rp " + jumlahDiskon);
        System.out.println("Total Bayar      : Rp " + totalBayar);
        input.close();
    }
}