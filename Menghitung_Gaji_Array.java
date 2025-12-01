// Program gaji karyawan dengan array
import java.util.Scanner;

public class Menghitung_Gaji_Array {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {

            // Deklarasi Array Gaji dan Persentase Lembur
            // Array Gaji Pokok: [A, B, C]
            int[] gajiPokokArray = {5000000, 6500000, 9500000};
            
            // Array Persentase Lembur: [1 Jam, 2 Jam, 3 Jam, 4 Jam, 5+ Jam]
            double[] persenLemburArray = {0.30, 0.32, 0.34, 0.36, 0.38};

            // Deklarasi variabel
            String golongan;
            int jamLembur;
            int gajiPokok;
            double persenLembur = 0.0;
            int gajiLembur;
            int totalPenghasilan;
            int indeksGaji;
            int indeksLembur = -1;

            // Input golongan
            System.out.print("Masukkan Golongan Karyawan (A, B, C): ");
            golongan = input.nextLine();
            
            // Menentukan Indeks Gaji Pokok 
            if (golongan.equals("A")) {
                indeksGaji = 0;
            } else if (golongan.equals("B")) {
                indeksGaji = 1;
            } else if (golongan.equals("C")) {
                indeksGaji = 2;
            } else {
                System.out.println("Golongan tidak valid.");
            
                return; 
            }
            
             // Mengambil Gaji Pokok dari Array menggunakan indeks
            gajiPokok = gajiPokokArray[indeksGaji];

            // Input Jam lembur
            System.out.print("Masukkan Jumlah Jam Lembur: ");
            jamLembur = input.nextInt();

            // Menentukan Indeks Persentase Lembur
            if (jamLembur == 1) {
                indeksLembur = 0;
            } else if (jamLembur == 2) {
                indeksLembur = 1;
            } else if (jamLembur == 3) {
                indeksLembur = 2;
            } else if (jamLembur == 4) {
                indeksLembur = 3;
            } else if (jamLembur >= 5) {
                indeksLembur = 4;
            }  else {
                 // Jika jam lembur 0 persenLembur tetap 0.0
            }
            
            // Mengambil Persentase Lembur dari Array 
            if (indeksLembur != -1) {
                persenLembur = persenLemburArray[indeksLembur];
            }

            // Melakukan Perhitungan
            gajiLembur = (int) (gajiPokok * persenLembur); 
            totalPenghasilan = gajiPokok + gajiLembur;
            
            // Menampilkan Output
            System.out.println("Total Penghasilan: Rp. " + String.format("%,d", totalPenghasilan));
        
        }
    }
}