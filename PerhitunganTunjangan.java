import java.util.Scanner;

public class PerhitunganTunjangan {
    public static double hitungTunjangan(double gajiKotor, int jumlahAnak) {
        double persentaseTunjangan;

        if (jumlahAnak < 3) {   
            persentaseTunjangan = 0.20; 
        } else {
            persentaseTunjangan = 0.30; 
        }

        double tunjangan = gajiKotor * persentaseTunjangan;
        return tunjangan;
    }

    public static void main(String[] args) {
        double gaji1 = 5000000;
        int anak1 = 2;
        
        double tunjangan1 = hitungTunjangan(gaji1, anak1);

        System.out.println("--- Perhitungan Tunjangan Pegawai 1 ---");
        System.out.println("Gaji Kotor: Rp" + gaji1);
        System.out.println("Jumlah Anak: " + anak1);
        System.out.println("Tunjangan (20%): Rp" + tunjangan1); 
        
        System.out.println("\n----------------------------------------\n");

        double gaji2 = 7500000;
        int anak2 = 4;
        
        double tunjangan2 = hitungTunjangan(gaji2, anak2);

        System.out.println("--- Perhitungan Tunjangan Pegawai 2 ---");
        System.out.println("Gaji Kotor: Rp" + gaji2);
        System.out.println("Jumlah Anak: " + anak2);
        System.out.println("Tunjangan (30%): Rp" + tunjangan2); 
    }
}