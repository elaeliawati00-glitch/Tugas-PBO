package projek_pbo;

public class dataacara{
    public String namaacara ="";
    public String tanggal  ="";
    public String tempat ="";
    public String narasumber ="";

    public dataacara(String namaacara, String tanggal, String tempat, String narasumber){
        this.namaacara = namaacara;
        this.tanggal = tanggal;
        this.tempat = tempat;
        this.narasumber = narasumber;
    }

    // getter
    public String getnamaacaraa() {
        return namaacara;
    }
    public String gettanggal() {
        return tanggal;
    }
    public String gettempat() {
        return tempat;
    }
    public String getnarasumber() {
        return narasumber;
    }

   // seter
     public void setnamaacara(String namaacara) {
        this.namaacara = namaacara;
    }
    public void settanggal(String tanggal) {
        this.tanggal = tanggal;
    }
    public void settempat(String tempat) {
        this.tempat = tempat;
    }
    public void setnarasumber(String narasumber) {
        this.narasumber = narasumber;
    }

    void getdataacara(){
        System.out.println("Nama Acara :"+ namaacara);
        System.out.println("Tanggal Acara :"+ tanggal);
        System.out.println("Tempat Acara :"+ tempat);
        System.out.println("Narasumber :"+ narasumber);
       }
}