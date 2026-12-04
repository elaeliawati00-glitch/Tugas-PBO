package SRC.pertemuan_10;

public class darat extends hewan  {
    private double berattubuh;

    // Constructor
    public darat(String nama, String jenis_hewan,
                         String senjata, String habitat,
                         double berattubuh) {

        super(nama, jenis_hewan, senjata, habitat);
        this.berattubuh = berattubuh;
    }

     @Override 
    public void tampilkannama() {
        super.tampilkannama();
        System.out.println("beruang madu");
    }

    @Override 
    protected void tampilkanjenishewan(){
        super.tampilkanjenishewan();
            System.out.println("karnifora");
        }

    @Override 
    protected void tampilkansenjata(){
        super.tampilkansenjata();
        System.out.print("cakar");
    }
    
    @Override 
    protected void tampilkanhaabitat(){
        super.tampilkanhaabitat();
    System.out.print("hutan lebat,");
    }

    protected void tampilkanberattubuh(){
        System.out.print("berat tubuh : 25 kg ");
    }

}
