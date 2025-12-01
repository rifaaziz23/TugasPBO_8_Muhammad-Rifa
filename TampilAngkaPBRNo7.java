package TugasPBO_8_Muhammad_Rifa;

class DeretAngka {

    public void isiDeret(int[] arr) {
        int angka = 6;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = angka;
            angka *= 2;
        }
    }
    
}

public class TampilAngkaPBRNo7 {
    public static void main(String[] args) {
        DeretAngka da = new DeretAngka();
        
        int[] data = new int[5];

        da.isiDeret(data);

        System.out.print("{");
        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i]);
            if (i < data.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("}");
    }
}


