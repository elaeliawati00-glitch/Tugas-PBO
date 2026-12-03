//Introduction to Object Oriented Programming
//Data Type, Variable, Method and Expression
//Control Statement (if, switvh)


import java.util.Scanner;
import java.util.ArrayList;

class iven{
   public String namaacara ="";
   public String tanggal ="";
   public String tempat ="";

    void dataiven(){// parameter(method)
        System.out.println("nama acara :"+ namaacara);
        System.out.println("tanggal acara :"+ tanggal);
        System.out.println("tempat acra :"+ tempat);
    }
}   

class panitia {
    String nama ="";
    String jabatan ="";
    String devisi ="";
    String anggota ="";

    void datapanitia(){
        System.out.println("nama ketua :"+nama);
        System.out.println("jabtan saat ini :"+ jabatan);
        System.out.println("devisi :"+ devisi);
        System.out.println("jumblah anggota :"+ anggota);
    }
}

class status {
   private String cekstatus ="";

   public void setcekstatus (String cekstatus){
    this.cekstatus = cekstatus;
   }
   public String cekstatus(){
    return cekstatus;
   }

  public  void Status(){
        if(cekstatus().equalsIgnoreCase("selesai")){//pernyataan kontrol
            System.out.println("tugas selesai");
        }else {System.out.println("tugas belum selesai");}
    }    
}

class sponsor {
    public String namasponsor = "";
    private String kerjasama ="";

    // Setter untuk mengisi bentuk kerja sama
    public void kerjasama(String kerjasama){
        this.kerjasama = kerjasama;
    }
    // Getter untuk mengambil bentuk kerja sama
    public String getkerjasama(){
        return kerjasama;
    }

    void datasponsor(){
        System.out.print("nama sponsor :"+ namasponsor);
        System.out.print("bentuk kerjasama : "+ kerjasama);
    }
}

public class  proyek_peribadi{
    public static void main(String [] args){
        Scanner input = new Scanner (System.in);

        //variabel objek
       ArrayList<iven> acara = new ArrayList<>();
       ArrayList<panitia> anggota = new ArrayList<>();
       ArrayList<status> satatus = new ArrayList<>();
       ArrayList<sponsor> sekerjasama = new ArrayList<>();

    int pilih =-1;

    do{//pernyataan kontrol
        System.out.println("\n1. masukkan data acara ");
        System.out.println("2. tampilkan seluruh data");
        System.out.println("3. Status acara ");
        System.out.println("4. menampilkan seluruh data");
        System.out.println("5. sponsor");
        System.out.println("0. keluar");
        System.out.println("pilih");
     
        try{
            pilih = Integer.parseInt(input.nextLine());
        }catch(NumberFormatException e){
            System.out.print("masukkan anggka yang benar :");
            pilih = -1;
            continue;
        }

        switch (pilih){//pernyataan kontrol
            case 1: 
            System.out.println("=== Data acara ===");
            iven acarabaru = new iven();
            System.out.print("masukkan nama acara :");
            acarabaru.namaacara = input.nextLine();
            System.out.print("masukkan tanggal acara :");
            acarabaru.tanggal = input.nextLine();
            System.out.print("masukkan tempat acara :");
            acarabaru.tempat = input.nextLine();
            //menyimpan objek 
            acara.add(acarabaru);


            System.out.println("=== Data Panitia ===");
            panitia anggotabaru = new panitia();
            System.out.print("masukkan nama ketua :");
            anggotabaru.nama = input.nextLine();
            System.out.print("jabatan yang diraihnya :");
            anggotabaru.jabatan = input.nextLine();
            int batasdevisi = 1;
            anggota.add(anggotabaru);

            System.out.print("Masukkan batas jumlah divisi: ");
            try {
                batasdevisi = Integer.parseInt(input.nextLine());
                 if (batasdevisi <= 0) {
                    System.out.println("Jumlah divisi harus lebih dari 0. Digunakan 1 divisi."
                            );
                            batasdevisi = 1;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println(
                            "Input salah. Digunakan 1 divisi."
                        );
              batasdevisi = 1;
                    }

                    // INPUT DIVISI
                    for (int i = 0; i < batasdevisi; i++) {
                        

                        System.out.println(
                            "\n=== DATA DIVISI KE-" + (i + 1) + " ==="
                        );
                    }

           

            System.out.println("=== Status Acara ===");
            status statusbaru = new status();   
            System.out.print("masukkan status (selesai/belum selesai)");
            statusbaru.setcekstatus(input.nextLine());
            break;

            case 2:
            System.out.print("=== SELURUH DATA ACARA ===");
            if(acara.isEmpty()){
                System.out.print("data belum ada");
            }
            for(int i=0;i < acara.size(); i++){
                System.out.print("\n dat acara ke_ " + (i+1));
                acara.get(i).dataiven();
            }
            System.out.print("=== SELURUH DATA PANITIA ===");
            if (anggota.isEmpty()) {
                System.out.println("Belum ada data panitia.");
            }
            for (int i = 0; i < anggota.size(); i++) {
                System.out.println("\nData panitia ke-" + (i + 1));
                anggota.get(i).datapanitia();
            }
            System.out.println("\n=== SELURUH STATUS ACARA ===");
            if (satatus.isEmpty()) {
                System.out.println("Belum ada data status.");
            }
                for (int i = 0; i < satatus.size(); i++) {
                System.out.println("\nStatus acara ke-" + (i + 1));
                satatus.get(i).Status();
            }

            break;

            case 3:
            System.out.println("=== STATUS ACARA ===");
            if (satatus.isEmpty()) {
            System.out.println("Data status belum tersedia.");
            }

            for (int i = 0; i < satatus.size(); i++) {
            System.out.println("\nStatus acara ke-" + (i + 1));
            satatus.get(i).Status();
            }
            break;
            
            case 4:
        
        }
        }while(pilih!= 0);
    }
}
