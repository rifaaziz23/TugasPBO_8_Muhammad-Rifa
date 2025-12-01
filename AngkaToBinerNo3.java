package TugasPBO_8_Muhammad_Rifa;

import java.util.Scanner;

public class AngkaToBinerNo3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Masukkan bilangan desimal: ");
            int angka = input.nextInt();

            String hasilBiner = Integer.toBinaryString(angka);

            System.out.println("Hasil Biner: " + hasilBiner);

        } catch (Exception e) {
            System.out.println("Input harus berupa angka bulat!");
        } finally {
            input.close();
        }
    }
}
