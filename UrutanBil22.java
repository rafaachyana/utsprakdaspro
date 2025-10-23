import java.util.Scanner;

public class UrutanBil22 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan angka pertama: ");
        double a = input.nextDouble();
        System.out.print("Masukkan angka kedua: ");
        double b = input.nextDouble();
        System.out.print("Masukkan angka ketiga: ");
        double c = input.nextDouble();
        double angka;
        if (a <= b && a <= c) {
            angka = a;
        } else if (b <= a && b <= c) {
            angka = b;
        } else {
            angka = c;
        }
        boolean aKecil = a == angka;
        boolean bKecil = b == angka;
        boolean cKecil = c == angka;

        int jumlahMin = (aKecil ? 1 : 0) + (bKecil ? 1 : 0) + (cKecil ? 1 : 0);
        if (jumlahMin == 1) {
            System.out.println("Angka terkecil adalah: " + angka);
        } else {
            System.out.print("Ada beberapa angka terkecil dengan nilai yang sama: ");
            if (aKecil) {
                System.out.print(a + " ");
            }else if (bKecil) {
                System.out.print(b + " ");
            } else {    
                System.out.print(c + " ");
            }
        }

        input.close();
    }
}

    