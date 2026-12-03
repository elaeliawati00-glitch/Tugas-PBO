import java.util.Scanner;

class mahasiswa{
    int nim = 0;
    String nama = " ";
    int nilaitugas = 0;
    int uts = 0;
    int uas = 0;

    private  void tambah(int nim,String nama, int nilaitugas,int uts,int uas){
    this.nim = nim;
    this.nama = nama;
    this.nilaitugas = nilaitugas;
    this.uts = uts;
    this.uas = uas;
    }

    public void bentuk(){
    System.out.println("NIM Mahasiswa :" +nim);
    System.out.println("Nama Mahasiswa :" +nama);
    System.out.println("NIlai Tugas Mahasiswa :" +nilaitugas);
    System.out.println("Nila UTS Mahasiswa :" +uts);
    System.out.println("Nilai UAs Mahasiswa :" +uas);
    }   

}

public class tugas2 {
    public static void main(String[] argss){
       Scanner input = new Scanner(System.in);

     mahasiswa mhs =new mahasiswa();

      System.out.println("=========MASUKKAN DATA MAHASISWA========");
            System.out.print("NIM Mahasiswa :");
            mhs.nim = input.nextInt();

            System.out.println("Nama Mahasiswa :");
            mhs.nama = input.nextLine();

            System.out.println("NIlai Tugas Mahasiswa :");
            mhs.nilaitugas = input.nextInt();

            System.out.println("Nila UTS Mahasiswa :");
            mhs.uts = input.nextInt();
            
            System.out.println("Nilai UAS Mahasiswa :" );
            mhs.uas = input.nextInt();

        System.out.println("=========MASUKKAN DATA MAHASISWA========");
            mhs.bentuk();

        

        
    }
}
