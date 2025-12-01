package TugasPBO_8_Muhammad_Rifa;

class Faktorial {
    public int angka;
    
    public int hitungFaktorial(int n){
        if(n < 0){
            System.out.println("Angka tidak boleh lebih kecil daripada 0");
        } else if(n == 0 || n == 1) {
            return 1;
        } else {
            this.angka =  n * hitungFaktorial(n - 1);
        }
        return this.angka;
    }
}


public class FaktorialNo1 {
    public static void main(String[] args) {
        Faktorial f = new Faktorial();
        
        System.out.print("Faktorialnya adalah : ");
        System.out.println(f.hitungFaktorial(5));
    }
}
