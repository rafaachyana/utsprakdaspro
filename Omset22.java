import java.util.Scanner;

public class Omset22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan omset Anda: Rp ");
        int omset = sc.nextInt();
        if (omset <= 0) {
            System.out.println("Omset harus lebih dari 0.");
            sc.close();
            return;
        }
        System.out.print("Masukkan rating: ");
        int rating = sc.nextInt();
        if (rating < 1 || rating > 100) {
            System.out.println("Rating harus antara 1 sampai 100.");
            sc.close();
            return;
        }
        System.out.print("Masukkan sertifikasi (ya/tidak): ");
        String sertifikasi = sc.nextLine().trim().toLowerCase();
        if (!sertifikasi.equals("ya") && !sertifikasi.equals("tidak")) {
            System.out.println("Input sertifikasi harus 'ya' atau 'tidak'.");
            sc.close();
            return;
        }
        double persentase = 0;
        double bonusSertifikasi = 0;
        if (rating >= 70) {
            if (omset < 50000000) {
                persentase = 0.01;
            } else if (omset <= 100000000) {
                persentase = 0.02;
            } else {
                persentase = 0.03;
            }
            if (rating >= 90) {
                persentase += 0.01;
            }
            if (sertifikasi.equals("ya")) {
                bonusSertifikasi = 500000;
            }
        }
        double komisi = omset * persentase;
        double total = komisi + bonusSertifikasi;
        System.out.printf("Persentase komisi: %.2f%%\n", persentase * 100);
        System.out.printf("Jumlah komisi: Rp", komisi);
        System.out.printf("Bonus sertifikasi: Rp", bonusSertifikasi);
        System.out.printf("Total komisi yang diterima: Rp", total);

        sc.close();
    }
}

