package TugasPBO_8_Muhammad_Rifa;

class PersegiPanjang {
    private int panjang;
    private int lebar;

    public PersegiPanjang(int panjang, int lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    public int hitungLuas() {
        return this.panjang * this.lebar;
    }
}

public class PersegiPanjangNo5 {
    public static int hitungLuasBidangHitam(PersegiPanjang besar, PersegiPanjang kecil) {
        int luasBesar = besar.hitungLuas(); 
        int luasKecil = kecil.hitungLuas();

        return luasBesar - luasKecil;
    }

    public static void main(String[] args) {
        PersegiPanjang ppBesar = new PersegiPanjang(10, 8);
        PersegiPanjang ppKecil = new PersegiPanjang(5, 4);

        int luasHitam = hitungLuasBidangHitam(ppBesar, ppKecil);

        System.out.println("--- Perhitungan Luas Bidang Hitam ---");
        System.out.println("Luas Persegi Panjang Besar: " + ppBesar.hitungLuas());
        System.out.println("Luas Persegi Panjang Kecil: " + ppKecil.hitungLuas());
        System.out.println("-------------------------------------");
        System.out.println("Luas Bidang Berwarna Hitam adalah: " + luasHitam);
    }
}
