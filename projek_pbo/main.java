package projek_pbo;

import java.util.Scanner;
import java.util.ArrayList;

public class main {
    public static void main(String[] args) { // A TYPICAL CALLING SEQUENCE
        Scanner input = new Scanner(System.in); // CALL FRAMES – REFERENCE VARIABLES

        // Menyimpan seluruh data
        ArrayList<dataacara> daftaracara = new ArrayList<>();
        ArrayList<tanggungjawab> daftarpanitia = new ArrayList<>();
        ArrayList<datasponsor> daftarsponsor = new ArrayList<>();
        ArrayList<datastatus> daftarstatus = new ArrayList<>();

        int pilih;
        do {
            System.out.println("\n=========================================");
            System.out.println("       SISTEM MANAJEMEN EVENT");
            System.out.println("=========================================");
            System.out.println("1. Masukkan data acara");
            System.out.println("2. Menampilkan seluruh data");
            System.out.println("3. Edit data acara");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            // Menghindari program berhenti jika input bukan angka
            try {
                pilih = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka!");
                pilih = -1;
                continue;
            }

            switch (pilih) {
                case 1:
                    // ======== DATA ACARA ========
                    System.out.println("\n======== DATA ACARA ========");
                    System.out.print("Nama acara: ");
                    String namaacara = input.nextLine();

                    System.out.print("Tanggal acara: ");
                    String tanggal = input.nextLine();

                    System.out.print("Tempat acara: ");
                    String tempat = input.nextLine();

                    System.out.print("Narasumber: ");
                    String narasumber = input.nextLine();

                    // Membuat dan menyimpan objek acara
                    dataacara acara = new dataacara(
                        namaacara, tanggal, tempat, narasumber
                    );
                    daftaracara.add(acara);

                    // ======== DATA PANITIA ========
        
                    System.out.println("\n======== DATA PANITIA ========");

                    System.out.print("Nama ketua: ");
                    String ketua = input.nextLine();

                    System.out.print("Jabatan ketua: ");
                    String jabatan = input.nextLine();

                    System.out.print("Tanggung jawab ketua: ");
                    String tugas = input.nextLine();

                    // Membuat objek dari Grandchild Class
                    tanggungjawab panitia = new tanggungjawab(
                        ketua, jabatan, tugas
                    );

                    // ======== DATA DIVISI DAN ANGGOTA ========
                    System.out.println("\n======== DATA DIVISI DAN ANGGOTA ========");
                    String ulang;

                       do {
                            System.out.print("Nama divisi: ");
                            String devisi = input.nextLine();

                            System.out.print("Nama anggota: ");
                            String anggota = input.nextLine();

                            panitia.tambahdevisi(devisi, anggota);

                            System.out.print("Tambah divisi dan anggota lagi? (y/n): ");
                                 ulang = input.nextLine();
                            } while (ulang.equalsIgnoreCase("y"));


                    // ======== DATA BARANG ========
                    System.out.println("\n======== DATA BARANG ========");
                    String ulangBarang;
                    do {
                        System.out.println("Nama barang: ");
                        String namabarang = input.nextLine();

                        System.out.println("Jumlah barang: ");
                        String jumblahbarang = input.nextLine();

                        panitia.tambahbarang(namabarang, jumblahbarang);

                        System.out.println("Tambah barang lagi? (y/n): ");
                        ulangBarang = input.nextLine();
                    } while (ulangBarang.equalsIgnoreCase("y"));

                    // Menyimpan objek panitia
                    daftarpanitia.add(panitia);
                    // ======== DATA SPONSOR ========
                    System.out.println("\n======== DATA SPONSOR ========");
                    System.out.print("Nama sponsor: ");
                    String namasponsor = input.nextLine();

                    System.out.print("Bentuk kerja sama: ");
                    String bentukkerjasama = input.nextLine();

                    System.out.print("Yang ditawarkan: ");
                    String ditawarkan = input.nextLine();

                    // Membuat dan menyimpan objek sponsor
                    datasponsor sponsor = new datasponsor(
                        namasponsor, bentukkerjasama, ditawarkan
                    );
                    daftarsponsor.add(sponsor);

                    // ======== STATUS ACARA ========
                    System.out.println("\n======== STATUS ACARA ========");
                    System.out.print("Masukkan status (selesai/belum): ");
                    String status = input.nextLine();

                    // Membuat dan menyimpan objek status
                    datastatus dataStatus = new datastatus(status);
                    daftarstatus.add(dataStatus);

                    System.out.println("\nSemua data berhasil disimpan!");
                    break;

                case 2:
                    // ======== MENAMPILKAN DATA ACARA ========
                    System.out.println("\n=== SELURUH DATA ACARA ===");

                    if (daftaracara.isEmpty()) {
                        System.out.println("Belum ada data acara.");
                    } else {
                        for (int i = 0; i < daftaracara.size(); i++) {
                            System.out.println("\nData acara ke-" + (i + 1));

                            dataacara dataacara = daftaracara.get(i);
                           dataacara. getdataacara();
                        }
                    }
                         
                    // ======== MENAMPILKAN DATA PANITIA ========
                    System.out.println("\n=== SELURUH DATA PANITIA ===");

                    if (daftarpanitia.isEmpty()) {
                        System.out.println("Belum ada data panitia.");
                    } else {
                        for (int i = 0; i < daftarpanitia.size(); i++) {
                            System.out.println("\nData panitia ke-" + (i + 1));
                           
                            tanggungjawab datapanitia = daftarpanitia.get(i);
                            datapanitia.tampilkantanggungjawab();
                        }
                    }

                    // ======== MENAMPILKAN DATA SPONSOR ========
                    System.out.println("\n=== SELURUH DATA SPONSOR ===");

                    if (daftarsponsor.isEmpty()) {
                        System.out.println("Belum ada data sponsor.");
                    } else {
                        for (int i = 0; i < daftarsponsor.size(); i++) {
                            System.out.println("\nData sponsor ke-" + (i + 1));
                            datasponsor datasponsor = daftarsponsor.get(i);
                            datasponsor. getsponsor();
                        }
                    }

                    // ======== MENAMPILKAN STATUS ACARA ========
                    System.out.println("\n=== SELURUH STATUS ACARA ===");

                    if (daftarstatus.isEmpty()) {
                        System.out.println("Belum ada data status.");
                    } else {
                        for (int i = 0; i < daftarstatus.size(); i++) {
                            System.out.println("\nStatus acara ke-" + (i + 1)); 
                        }
                    }
                    break;

                case 3:
                    // ======== EDIT DATA ACARA ========
                    if (daftaracara.isEmpty()) {
                        System.out.println("Belum ada data acara yang dapat diedit.");
                        break;
                    }

                    System.out.println("\n=== DAFTAR DATA ACARA ===");
                    for (int i = 0; i < daftaracara.size(); i++) {
                        System.out.println("====== Data acara ke-" + (i + 1) + "=========");
                    }
                    System.out.print("Pilih nomor acara yang ingin diedit: ");

                    try {
                        int nomor = Integer.parseInt(input.nextLine());
                        if (nomor < 1 || nomor > daftaracara.size()) {
                            System.out.println("Nomor acara tidak tersedia.");
                            break;
                        }

                        int indeks = nomor - 1;
                        System.out.println("=====Masukkan data acara yang baru=====");
                        System.out.print("Nama acara baru: ");
                        String namaBaru = input.nextLine();

                        System.out.print("Tanggal acara baru: ");
                        String tanggalBaru = input.nextLine();

                        System.out.print("Tempat acara baru: ");
                        String tempatBaru = input.nextLine();

                        System.out.print("Narasumber baru: ");
                        String narasumberBaru = input.nextLine();

                        // Mengganti data pada indeks yang dipilih
                        dataacara acaraBaru = new dataacara(
                            namaBaru, tanggalBaru,
                            tempatBaru, narasumberBaru
                        );

                        daftaracara.set(indeks, acaraBaru);
                        System.out.println("Data acara berhasil diedit!");
                    } catch (NumberFormatException e) {
                        System.out.println("Nomor harus berupa angka!");
                    }
                    break;

                case 0:
                    System.out.println("Terima kasih. Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
                    break;
            }

        } while (pilih != 0);

        input.close();
    }
}
