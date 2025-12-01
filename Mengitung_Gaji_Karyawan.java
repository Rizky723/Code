//Menghitung gaji karyawan berdasarkan golongan dan jam lembur
import java.util.Scanner;

public class Mengitung_Gaji_Karyawan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Deklarasi variabel
        String golongan;
        int jamLembur;
        int gajiPokok;
        double persenLembur;
        int gajiLembur;
        int totalPenghasilan;
        
        // Input Golongan 
        System.out.print("Masukkan Golongan Karyawan (A, B, C): ");
        golongan = input.nextLine();
        
        // Menentukan Gaji Pokok
        if (golongan.equals("A")) {
            gajiPokok = 5000000;
        } else if (golongan.equals("B")) {
            gajiPokok = 6500000;
        } else if (golongan.equals("C")) {
            gajiPokok = 9500000;
        } else {
            System.out.print("Golongan tidak valid.");

            input.close();

            return; 
        }

        // input jam lembur
         System.out.print("Masukkan Jumlah Jam Lembur: ");
        jamLembur = input.nextInt();
        
        // Menentukan Persentase Gaji Lembur
        if (jamLembur == 1) {
            persenLembur = 0.30;
        } else if (jamLembur == 2) {
            persenLembur = 0.32;
        } else if (jamLembur == 3) {
            persenLembur = 0.34;
        } else if (jamLembur == 4) {
            persenLembur = 0.36;
        } else if (jamLembur >= 5) {
            persenLembur = 0.38;
        } else {
            persenLembur = 0.0;   // Jika Jam Lembur 0 persen Lembur dianggap 0
        }
        
        // Melakukan Perhitungan
        gajiLembur = (int) (gajiPokok * persenLembur);
        totalPenghasilan = (gajiPokok + gajiLembur);
        
        // Menampilkan Output
        System.out.print("Total Penghasilan: Rp. " + String.format("%,d", totalPenghasilan));
        
        // Menutup objek Scanner
        input.close();
    }
}