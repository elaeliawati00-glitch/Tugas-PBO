
import java.util.Scanner;
import java.util.ArrayList;

// Class untuk menyimpan data event
class iven {
    private String namaacara = "";
    private String tanggal = "";
    private String tempat = "";

    // =====Setter====
    public void setNamaacara(String namaacara) {
        this.namaacara = namaacara;
    }
    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }
    public void setTempat(String tempat) {
        this.tempat = tempat;
    }
    //===== Getter =====
    public String getNamaacara() {
        return namaacara;
    }

    public String getTanggal() {
        return tanggal;
    }

    public String getTempat() {
        return tempat;
    }

    public void dataiven() {
        System.out.println("Nama acara : " + getNamaacara());
        System.out.println("Tanggal acara : " + getTanggal());
        System.out.println("Tempat acara : " + getTempat());
    }
}

// Class untuk menyimpan data panitia
class panitia {
    private String nama = "";
    private String jabatan = "";
    private String devisi = "";
    private String anggota = "";

    // Setter
    public void setNama(String nama) {
        this.nama = nama;
    }
    public void setJabatan(String jabatan) {
        this.jabatan = jabatan;
    }
    public void setDevisi(String devisi) {
        this.devisi = devisi;
    }
    public void setAnggota(String anggota) {
        this.anggota = anggota;
    }
    // Getter
    public String getNama() {
        return nama;
    }
    public String getJabatan() {
        return jabatan;
    }
    public String getDevisi() {
        return devisi;
    }
    public String getAnggota() {
        return anggota;
    }

    public void datapanitia() {
        System.out.println("Nama ketua : " + getNama());
        System.out.println("Jabatan : " + getJabatan());
        System.out.println("Divisi : " + getDevisi());
        System.out.println("Jumlah anggota : " + getAnggota());
    }
}

// Class untuk menyimpan status tugas
class status {
    private String cekstatus = "";

    public void setCekstatus(String cekstatus) {
        this.cekstatus = cekstatus;
    }

    public String getCekstatus() {
        return cekstatus;
    }

    public void Status() {
        if (getCekstatus().equalsIgnoreCase("selesai")) {
            System.out.println("Tugas selesai");
        } else {
            System.out.println("Tugas belum selesai");
        }
    }
}

// Class utama program
public class ivecode {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // ArrayList untuk menyimpan banyak data
        ArrayList<iven> daftarAcara = new ArrayList<>();
        ArrayList<panitia> daftarPanitia = new ArrayList<>();
        ArrayList<status> daftarStatus = new ArrayList<>();

        int pilih;

        do {
            System.out.println("\n=== SISTEM MANAJEMEN EVENT ===");
            System.out.println("1. Data acara");
            System.out.println("2. Data panitia");
            System.out.println("3. Status acara");
            System.out.println("4. Menampilkan seluruh data");
            System.out.println("5. Tambah data");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");

            try {
                pilih = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang benar.");
                pilih = -1;
                continue;
            }

            switch (pilih) {
                case 1:
                    if (daftarAcara.isEmpty()) {
                        System.out.println("Belum ada data acara.");
                    } else {
                        for (int i = 0; i < daftarAcara.size(); i++) {
                            System.out.println("\nData acara ke-" + (i + 1));
                            daftarAcara.get(i).dataiven();
                        }
                    }
                    break;

                case 2:
                    if (daftarPanitia.isEmpty()) {
                        System.out.println("Belum ada data panitia.");
                    } else {
                        for (int i = 0; i < daftarPanitia.size(); i++) {
                            System.out.println("\nData panitia ke-" + (i + 1));
                            daftarPanitia.get(i).datapanitia();
                        }
                    }
                    break;

                case 3:
                    if (daftarStatus.isEmpty()) {
                        System.out.println("Belum ada data status.");
                    } else {
                        for (int i = 0; i < daftarStatus.size(); i++) {
                            System.out.println("\nStatus acara ke-" + (i + 1));
                            daftarStatus.get(i).Status();
                        }
                    }
                    break;

                case 4:
                    System.out.println("\n=== SELURUH DATA ACARA ===");
                    if (daftarAcara.isEmpty()) {
                        System.out.println("Belum ada data acara.");
                    }
                    for (int i = 0; i < daftarAcara.size(); i++) {
                        System.out.println("\nData acara ke-" + (i + 1));
                        daftarAcara.get(i).dataiven();
                    }

                    System.out.println("\n=== SELURUH DATA PANITIA ===");
                    if (daftarPanitia.isEmpty()) {
                        System.out.println("Belum ada data panitia.");
                    }
                    for (int i = 0; i < daftarPanitia.size(); i++) {
                        System.out.println("\nData panitia ke-" + (i + 1));
                        daftarPanitia.get(i).datapanitia();
                    }

                    System.out.println("\n=== SELURUH STATUS ACARA ===");
                    if (daftarStatus.isEmpty()) {
                        System.out.println("Belum ada data status.");
                    }
                    for (int i = 0; i < daftarStatus.size(); i++) {
                        System.out.println("\nStatus acara ke-" + (i + 1));
                        daftarStatus.get(i).Status();
                    }
                    break;

                case 5:
                    System.out.println("\n=== TAMBAH DATA ACARA ===");
                    iven acaraBaru = new iven();
                    
                    System.out.print("Masukkan nama acara: ");
                    acaraBaru.setNamaacara(input.nextLine());
                    System.out.print("Masukkan tanggal acara: ");
                    acaraBaru.setTanggal(input.nextLine());
                    System.out.print("Masukkan tempat acara: ");
                    acaraBaru.setTempat(input.nextLine());
                    daftarAcara.add(acaraBaru);

                    System.out.println("\n=== TAMBAH DATA PANITIA ===");
                    panitia panitiaBaru = new panitia();
                    System.out.print("Masukkan nama ketua: ");
                    panitiaBaru.setNama(input.nextLine());
                    System.out.print("Masukkan jabatan ketua: ");
                    panitiaBaru.setJabatan(input.nextLine());
                    System.out.print("Masukkan divisi: ");
                    panitiaBaru.setDevisi(input.nextLine());
                    System.out.print("Masukkan jumlah anggota: ");
                    panitiaBaru.setAnggota(input.nextLine());
                    daftarPanitia.add(panitiaBaru);

                    System.out.println("\n=== TAMBAH STATUS ACARA ===");
                    status statusBaru = new status();
                    System.out.print("Masukkan status (selesai/belum): ");
                    statusBaru.setCekstatus(input.nextLine());
                    daftarStatus.add(statusBaru);
                    System.out.println("\nData berhasil ditambahkan.");
                    break;

                case 0:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilih != 0);

        input.close();
    }
}
