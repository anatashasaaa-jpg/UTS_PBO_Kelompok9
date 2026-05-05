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

import java.util.Scanner;
public class ManajemenMahasiswa {
   

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Array of Object1
        
        Mahasiswa[] daftar = new Mahasiswa[10];
        int jumlah = 0;

        int pilihan;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Tambah Mahasiswa");
            System.out.println("2. Tampilkan Semua");
            System.out.println("3. Cari berdasarkan NIM");
            System.out.println("4. Tampilkan yang Lulus");
            System.out.println("5. Naikkan Semester Semua");
            System.out.println("6. Keluar");
            System.out.println("Pilih: ");
            
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:
                    if (jumlah < 10) {
                        System.out.print("NIM: ");
                        String nim = input.nextLine();

                        System.out.print("Nama: ");
                        String nama = input.nextLine();

                        System.out.print("Jurusan: ");
                        String jurusan = input.nextLine();

                        System.out.print("Semester: ");
                        int semester = input.nextInt();

                        System.out.print("IPK: ");
                        double ipk = input.nextDouble();
                        input.nextLine();

                        // gunakan constructor lengkap
                        daftar[jumlah] = new Mahasiswa(nim, nama, jurusan, semester, ipk);
                        jumlah++;

                        System.out.println("Data berhasil ditambahkan!");
                    } else {
                        System.out.println("Data penuh!");
                    }
                    break;

                case 2:
                    if (jumlah == 0) {
                        System.out.println("Belum ada data.");
                    } else {
                        for (int i = 0; i < jumlah; i++) {
                            daftar[i].tampilData(true);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Masukkan NIM: ");
                    String cari = input.nextLine();
                    boolean ditemukan = false;

                    for (int i = 0; i < jumlah; i++) {
                        if (daftar[i].getNim().equals(cari)) {
                            daftar[i].tampilData(true);
                            ditemukan = true;
                            break;
                        }
                    }

                    if (!ditemukan) {
                        System.out.println("Data tidak ditemukan!");
                    }
                    break;

                case 4:
                    boolean ada = false;
                    for (int i = 0; i < jumlah; i++) {
                        if (daftar[i].isLulus()) {
                            daftar[i].tampilData(true);
                            ada = true;
                        }
                    }

                    if (!ada) {
                        System.out.println("Tidak ada mahasiswa lulus.");
                    }
                    break;

        
                case 5:
                    for (int i = 0; i < jumlah; i++) {
                        daftar[i].naikSemester();
                    }
                    System.out.println("Semester semua mahasiswa berhasil dinaikkan!");
                    break;

                case 6:
                    System.out.println("Terima kasih!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 6);

        input.close();
    }


}


