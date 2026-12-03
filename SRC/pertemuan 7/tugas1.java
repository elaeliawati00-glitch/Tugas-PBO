
class buku {
    String judul;
    String penulis;
    String tahunterbit;

    void tambah( String judul,String penulis,String tahunterbit){
        this.judul =  judul;
        this.penulis = penulis;
        this.tahunterbit = tahunterbit;
    }
    
    void bentuk(){
        System.out.println("judul buku : "+ judul);
        System.out.println("penulis :" + penulis);
        System.out.println("tahun terbit :" +tahunterbit);
    
    }
}


public class tugas1 {
public static void main(String [] args) {

    buku buku1 = new buku();
    buku1.tambah("bumu", "tereliye", "2016");

    
    buku buku2 = new buku();
    buku2.tambah("ninja", "jio", "2005");

        System.out.println("===== DATA BUKU 1 =====");
        buku1.bentuk();

        // Menampilkan data buku kedua
        System.out.println("\n===== DATA BUKU 2 =====");
        buku2.bentuk();
    }
}



   



