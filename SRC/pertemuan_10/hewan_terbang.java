package SRC.pertemuan_10;

public class hewan_terbang extends hewan {

    private double lebarsayap;

    // Constructor
    public hewan_terbang(String nama, String jenis_hewan,
                         String senjata, String habitat,
                         double lebarsayap) {

        super(nama, jenis_hewan, senjata, habitat);
        this.lebarsayap = lebarsayap;
    }

    @Override 
    public void tampilkannama() {
        super.tampilkannama();
        System.out.println("elang");
    }

    @Override 
    protected void tampilkanjenishewan(){
        super.tampilkanjenishewan();
            System.out.println(" karnifora");
        }

    @Override 
    protected void tampilkansenjata(){
        super.tampilkansenjata();
        System.out.print("cakar");
    }
    
    @Override 
    protected void tampilkanhaabitat(){
        super.tampilkanhaabitat();
    System.out.print("hutan lebat, dataran tinggi");
    }

   
    protected void tampilkanlebarsayap() {
        System.out.println("Lebar sayap: 10 meter");
    }


}
