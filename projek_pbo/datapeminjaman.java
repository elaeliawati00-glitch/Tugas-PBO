package projek_pbo;

public class datapeminjaman {
    public String namabarang ="";
    public int jumblahbarang =0;

    public datapeminjaman(String namabarang, int jumblahbarang){
        this.namabarang = namabarang;
        this.jumblahbarang = jumblahbarang;
    }

    public String getnamabarang(){
        return namabarang;
    }
    public int getjumblahbarang(){
        return jumblahbarang;
    }

    // setter
    public void setnamabarang(){
        
    }
}
