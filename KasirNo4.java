package TugasPBO_8_Muhammad_Rifa;

class Kasir {
    public double total_harga;
    
    public Kasir(double harga_brg) {
        this.total_harga = harga_brg;
        System.out.println("1 Params Constructor");
        System.out.println("Total Harga : " + this.total_harga);
    }

    public Kasir(double harga_brg, int jml_brg) {
        this.total_harga = harga_brg * jml_brg;
        System.out.println("2 Params Constructor");
        System.out.println("Total Harga : " + this.total_harga);
    }

    public Kasir(double harga_brg, int jml_brg, double diskon) {
        this.total_harga = (harga_brg * jml_brg) * diskon;
        System.out.println("3 Params Constructor");
        System.out.println("Total Harga : " + this.total_harga);
    }
}

public class KasirNo4 {
    public static void main(String[] args) {
        Kasir ksr1 = new Kasir(5000);
        Kasir ksr2 = new Kasir(5000, 5);
        Kasir ksr3 = new Kasir(5000,5,0.5);
        
        
    }
}
