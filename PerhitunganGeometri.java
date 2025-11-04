public class PerhitunganGeometri {
    
    public static double hitungLuasPersegiPanjang(double panjang, double lebar) {
        double luas = panjang * lebar;
        return luas;
    }

    public static void main(String[] args) {
        double p = 10.5;
        double l = 5.0;

        double hasilLuas = hitungLuasPersegiPanjang(p, l);

        
        System.out.println("--- Perhitungan Luas Persegi Panjang ---");
        System.out.println("Panjang: " + p);
        System.out.println("Lebar: " + l);
        System.out.println("Luas: " + hasilLuas); 
    }
}
