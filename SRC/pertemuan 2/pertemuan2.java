import java.util.Scanner;

public class pertemuan2{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.println("==== luas trapesium ===");
        System.out.print("masukkan panjang :");
        double panjang = input.nextDouble();
        System.out.print("masukkan sisi sejajar bawah :");
        double b = input.nextDouble();
        System.out.print("tinggi :");
        double tinggi = input.nextDouble();
        double luastrapesium = 0.5*(panjang + b)* tinggi;
        System.out.println("luas trapesium =" + luastrapesium);

    }
}