package TugasPBO_8_Muhammad_Rifa;

class RataRata {
    double nilaiRataRata;
    int totalPenjumlahan;
    int banyakData;

    public RataRata(double rata, int total, int banyak) {
        this.nilaiRataRata = rata;
        this.totalPenjumlahan = total;
        this.banyakData = banyak;
    }
    
    public void cetakInfo() {
        System.out.println("--- Nilai Rata Rata ---");
        System.out.println("Total Nilai : " + this.totalPenjumlahan);
        System.out.println("Banyak Data : " + this.banyakData);
        System.out.println("Rata - Rata : " + this.nilaiRataRata);
        System.out.println("-------------------------");
    }
}

public class HitungRataRataNo6 {
    private int[] dataAngka;

    public HitungRataRataNo6(int[] dataAwal) {
        this.dataAngka = dataAwal;
    }

    public RataRata avg() {
        int total = 0;
        for (int angka : this.dataAngka) {
            total += angka;
        }

        double rataRata = (double) total / this.dataAngka.length;

        return new RataRata(rataRata, total, this.dataAngka.length);
    }

    public static void main(String[] args) {
        int[] nilai = {80, 90, 75, 85, 95};

        HitungRataRataNo6 stat = new HitungRataRataNo6(nilai);

        RataRata laporan = stat.avg();

        laporan.cetakInfo();

        System.out.println("Cek Manual Rata-rata: " + laporan.nilaiRataRata);
    }
}