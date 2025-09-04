import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;
import java.util.ArrayList;
import java.text.NumberFormat;

public class Main {
    public static void main(String[] args) {

        System.out.println("==== Sales Report System ====");
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        System.out.println("Masukkan penjualan harian selama 7 hari!");

        int totalPenjualan = 0;
        String pesan = "";
        for (int i=0;i<7;i++){
            System.out.print("Hari ke-" + (i+1) + ": ");
            list.add(input.nextInt());
            totalPenjualan += (list.get(i));
            if(list.get(i) == 0){
                pesan = "Ada hari tanpa penjualan!";
            }
        }

        input.close();

        String statusPenjualan;
        if(totalPenjualan >= 1000000){
            statusPenjualan = "Target Tercapai!";
        } else {
            statusPenjualan = "Belum Tercapai!";
        }

        NumberFormat rupiahFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

        System.out.println("\n==== Sales Report Conclusion ====");
        System.out.println("Total Penjualan \t: " + rupiahFormat.format(totalPenjualan));
        System.out.println("Status \t\t\t\t: " + statusPenjualan);
        if(!pesan.isEmpty()) {
            System.out.println("Pesan \t\t\t\t: " + pesan);
        }
    }
}