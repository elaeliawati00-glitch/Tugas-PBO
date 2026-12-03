public class contoh_Call_Frames_ReferenceVariables{
public static void main(String[] args) {
        Buku buku = new Buku();

        buku.judul = "Belajar Java";

        System.out.println(buku.judul);
    }
}

class Buku {
    String judul;
}