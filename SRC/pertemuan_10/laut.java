package SRC.pertemuan_10;

public class laut extends hewan {
    private String keunikan;

    public laut(String nama, String jenis_hewan,
                         String senjata, String habitat,
                         String keunikan) {

        super(nama, jenis_hewan, senjata, habitat);
        this.keunikan = keunikan;
    }

        @Override 
    public void tampilkannama() {
        super.tampilkannama();
        System.out.println("ikan buntal");
    }

    @Override 
    protected void tampilkanjenishewan(){
        super.tampilkanjenishewan();
            System.out.println("omnivora");
        }

    @Override 
    protected void tampilkansenjata(){
        super.tampilkansenjata();
        System.out.print("racun");
    }
    
    @Override 
    protected void tampilkanhaabitat(){
        super.tampilkanhaabitat();
    System.out.print("perairan laut tropis");
    }

    protected void tampilkankeunikan() {
        System.out.println("keunikan : dapan menggebungkan tubuhnya");
    }
}
