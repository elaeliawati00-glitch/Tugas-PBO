package SRC.pertemuan_10;

public class hewan {
    public  String nama;
    protected String jenis_hewan;
    protected String habitat;
    private String senjata;

        public hewan(String nama, String jenis_hewan,
                 String senjata, String habitat) {

        this.nama = nama;
        this.jenis_hewan = jenis_hewan;
        this.senjata = senjata;
        this.habitat = habitat;
    }

public void tampilkannama(){
    System.out.print("nama hewan :");
}

protected void tampilkanjenishewan(){
    System.out.print("jenis hewan :");
}

protected  String getsenjata(){
        return senjata;
}

protected void tampilkansenjata(){
    System.out.print("senjata yang di gunakan :");
}

protected void tampilkanhaabitat(){
    System.out.print("habitat hewan itu hidup :");
}

public void tampilan(){
    System.out.print("nama :"+ nama);
    System.out.print("jenis hewan :"+ jenis_hewan);
    System.out.print( "habitat :"+habitat);
    System.out.print( "senjata yang di gunakan :"+senjata);
}
}

