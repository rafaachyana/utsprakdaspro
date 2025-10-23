import java.util.Scanner;

public class HeartRate22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan umur Anda: ");
        int umur = sc.nextInt();
        if (umur < 1 || umur > 100) {
            System.out.println("Angka tidak valid. Harus antara 1 dan 100.");
            sc.close();
            return; 
        }

        System.out.print("Masukkan detak jantung Anda saat ini (HR): ");
        int HR = sc.nextInt();
        if (HR <= 0) {
            System.out.println("Detak jantung tidak valid. Harus lebih dari 0.");
            sc.close();
            return; 
        }

        int MHR = 220 - umur;
        double mhr = (double) HR / MHR * 100; 

        String kategori, Pesan;
        if (mhr > 85) {
            kategori = "Sangat Berat";
        } else if (mhr > 70) {
            kategori = "Kuat";
        } else if (mhr > 60) {
            kategori = "Sedang";
        } else if (mhr > 50) {
            kategori = "Ringan";
        } else {
            kategori = "Sangat Ringan";
        }

        if (mhr > 85) {
            Pesan = "Pemanasan, manfaat minimal";
        } else if (mhr > 70) {
            Pesan = "Peningkatan dasar kebugaran";
        } else if (mhr > 60) {
            Pesan = "Zona aerobik nyaman";
        } else if (mhr > 50) {
            Pesan = "Meningkatkan kapasitas kardiorespirasi";
        } else {
            Pesan = "Berisiko bagi pemula, batasi durasi";
        }

        System.out.println("MHR Anda adalah: " + MHR);
        System.out.printf("Persentase MHR Anda adalah: %.2f%%\n", mhr);
        System.out.println("Kategori latihan Anda adalah: " + kategori);
        System.out.println("Pesan: " + Pesan);

        sc.close();
    }
}
