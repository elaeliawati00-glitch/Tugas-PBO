import java.util.Scanner;

class Employee {
    protected String nama;
    protected String jabatan;
    protected double gaji;

    public Employee(String nama, String jabatan, double gaji) {
        this.nama = nama;
        this.jabatan = jabatan;
        this.gaji = gaji;
    }
    public void tampilkanData() {
        System.out.println("Nama    : " + nama);
        System.out.println("Jabatan : " + jabatan);
        System.out.println("Gaji    : " + gaji);
    }
}

class Manager extends Employee{
    public Manager(String nama, double gaji) {
        super(nama, "Manager", gaji);
    }
    public void memimpinTim() {
        System.out.println(nama + " sedang memimpin tim.");
    }
    public void membuatLaporan() {
        System.out.println(nama + " sedang membuat laporan.");
    }
}

class Developer extends Employee {
    public Developer(String nama, double gaji) {
        super(nama, "Developer", gaji);
    }
    public void membuatProgram() {
        System.out.println(nama + " sedang membuat program.");
    }
}

class Designer extends Employee {
    public Designer(String nama, double gaji) {
        super(nama, "Designer", gaji);
    }

    public void membuatDesain() {
        System.out.println(nama + " sedang membuat desain.");
    }
}

class Director extends Manager {
    public Director(String nama, double gaji) {
        super(nama, gaji);
    }
    public void mengambilKeputusan() {
        System.out.println(nama + " sedang mengambil keputusan perusahaan.");
    }
}


public class quis8 {
 public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama manager: ");
        String nama = input.nextLine();

        System.out.print("Masukkan gaji manager: ");
        double gaji = input.nextDouble();

        Manager m1 = new Manager(nama, gaji);

        System.out.println("\n=== DATA EMPLOYEE ===");
        m1.tampilkanData();

        System.out.println("\n=== AKTIVITAS MANAGER ===");
        m1.memimpinTim();
        m1.membuatLaporan();

        Director d1 = new Director("Andi", 15.000000);

        System.out.println("\n=== DATA DIRECTOR ===");
        d1.tampilkanData();
        d1.memimpinTim();
        d1.membuatLaporan();
        d1.mengambilKeputusan();    
        input.close();
    
    }

}
