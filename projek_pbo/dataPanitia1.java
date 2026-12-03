package projek_pbo;

import java.util.ArrayList;
// induk class
public class dataPanitia1{
    public String ketua = " ";
    public String jabatan = " ";

    public dataPanitia1(String ketua, String jabatan){
        this.ketua = ketua;
        this.jabatan = jabatan;
    }

    public String getketua(){
    return ketua;
    }
    public String getjabatan(){
        return jabatan;
    }

    public void setketua(String ketua){
        this.ketua = ketua;
    }
    public void setjabatan(String jabatan){
        this.jabatan = jabatan;
    }

    public void getpanitia(){
        System.out.println("Nama ketua :" + ketua);
        System.out.println("Jabatan Ketua :" + jabatan);
    }
}
// chile clas
class detailpanitia extends dataPanitia1{
    public ArrayList<String> devisi = new ArrayList<>();
    public ArrayList<String> anggota = new ArrayList<>();
    public ArrayList<String> namabarang = new ArrayList<>();
    public ArrayList<String> jumblahbarang = new ArrayList<>();

    public detailpanitia(String ketua, String jabatan){
        super(ketua,jabatan);
    }

    public void tambahdevisi(String devisi,String anggota){
        this.devisi.add(devisi);
        this.anggota.add(anggota);
    }

    public void tambahbarang(String namabaranga, String jumblahbarang){
        this.namabarang.add(namabaranga);
        this.jumblahbarang.add(jumblahbarang);
    }
   
    public void tampilkanpanitia1(){
        getpanitia();

        System.out.print("\n=== Data Divis ===\n");
        for (int i = 0; i < devisi.size(); i++){
            System.out.println((i+1)+ "."+ devisi.get(i));
        }

        System.out.print("\n=== Data anggota ===");
        for(int i = 0; i < devisi.size(); i++){
            System.out.println("\nDivisi :" + devisi.get(i));
            
        for(int j=0; j < anggota.size(); j++){
            if(devisi.get(j). equals(devisi.get(i))){
                System.out.print("-" + anggota.get(j));
                }
            }
        }

       System.out.println("\n=== Data Barang ===");
       for(int i = 0; i < namabarang.size(); i++){
        System.out.println(
        (i+1) + ". Nama Barang : " + namabarang.get(i)
        + " - Jumlah : " + jumblahbarang.get(i)
    );
}
    }
}
// chile calss dari detail panitia 
class tanggungjawab extends detailpanitia{
    public String tugas = " ";

    public tanggungjawab(String ketua, String jabatan, String tugas){
    super(ketua, jabatan);
    this.tugas = tugas;
}

    public void tampilkantanggungjawab(){
        tampilkanpanitia1();

        System.out.println("\n=== tangung jawab ===\n");
        System.out.println("Tugas : "+ tugas);
    }

}


