
class Person {
    String nama;
    int umur;

    public Person(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }
    public void tampilkanPerson() {
        System.out.println("Nama : " + nama);
        System.out.println("Umur : " + umur);
    }
}

class Student extends Person {
    String nim;
    String jurusan;

    public Student(String nama, int umur, String nim, String jurusan) {
        super(nama, umur);
        this.nim = nim;
        this.jurusan = jurusan;
    }
    public void tampilkanStudent() {
        tampilkanPerson();
        System.out.println("NIM : " + nim);
        System.out.println("Jurusan : " + jurusan);
    }
}


class GraduateStudent extends Student {
    String judulPenelitian;

    public GraduateStudent(String nama, int umur, String nim, String jurusan, String judulPenelitian) {
        super(nama, umur, nim, jurusan);
        this.judulPenelitian = judulPenelitian;
    }
    public void tampilkanGraduateStudent() {
        tampilkanStudent();
        System.out.println("Judul Penelitian : " + judulPenelitian);
    }
}

public class quis8_3{
    public static void main(String[] args) {

        GraduateStudent mahasiswa = new GraduateStudent(
            "Ela",
            20,
            "20250801001",
            "Teknik Informatika",
            "Pengembangan Sistem Kecerdasan Buatan"
        );

        mahasiswa.tampilkanGraduateStudent();
    }
}
