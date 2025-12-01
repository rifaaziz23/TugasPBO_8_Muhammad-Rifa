package TugasPBO_8_Muhammad_Rifa;

class Pangkat {
    public double angka, pangkat;
    
    public void hitungPangkat(int angka, double pangkat){
        this.angka = angka;
        this.pangkat = pangkat;
        System.out.println(this.angka + " Pangkat " + this.pangkat + " = " + Math.pow(angka, pangkat));
    }
}

public class PangkatNo2 {
    public static void main(String[] args) {
        Pangkat p = new Pangkat();
        
        p.hitungPangkat(4, 2);
    }
}
