/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Fibi
 * NIM = 25104410035
 * Kelas = Teknik Informatika Kelas 2B
 * Proji = Teknik Informatika
 */
public class Mahasiswa {
    // Encapsulation (private)
    private String nim;
    private String nama;
    private String jurusan;
    private int semester;
    private double ipk;


    // konstructor tanpa parameter
    public Mahasiswa() {
    }

    // Constructor nim & nama
    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
    }

    // Constructor semua parameter
    public Mahasiswa(String nim, String nama, String jurusan, int semester, double ipk) {
        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan;
        this.semester = semester;
        this.ipk = ipk;
    }

    // =========================
    // GETTER & SETTER
    // =========================
    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        if (!nim.isEmpty()) {
            this.nim = nim;
        } else {
            System.out.println("NIM tidak boleh kosong!");
        }
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getJurusan() {
        return jurusan;
    }

    public void setJurusan(String jurusan) {
        this.jurusan = jurusan;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        if (semester >= 1 && semester <= 8) {
            this.semester = semester;
        } else {
            System.out.println("Semester harus antara 1 - 8!");
        }
    }

    public double getIpk() {
        return ipk;
    }

    public void setIpk(double ipk) {
        if (ipk >= 0.0 && ipk <= 4.0) {
            this.ipk = ipk;
        } else {
            System.out.println("IPK harus antara 0.0 - 4.0!");
        }
    }

    // =========================
    // METHOD OVERLOADING
    // =========================

    // tampil tanpa header
    public void tampilData() {
        System.out.println("NIM      : " + nim);
        System.out.println("Nama     : " + nama);
        System.out.println("Jurusan  : " + jurusan);
        System.out.println("Semester : " + semester);
        System.out.println("IPK      : " + ipk);
        System.out.println("---------------------------");
    }

    // tampil dengan header
    public void tampilData(boolean denganHeader) {
        if (denganHeader) {
            System.out.println("=== DATA MAHASISWA ===");
        }
        tampilData();
    }

    // METHOD TAMBAHAN

    public boolean isLulus() {
        return ipk >= 3.0;
    }

    public void naikSemester() {
        if (semester < 8) {
            semester++;
        }
    }

}
