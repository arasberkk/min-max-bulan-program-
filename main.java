import java.util.Scanner;
public class min_max_bulan_program {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Kaç tane tam sayı giriceksiniz");
        int n = input.nextInt();

        int enBuyuk = Integer.MIN_VALUE;
        int enKucuk = Integer.MAX_VALUE;

        if( n > 0){
            System.out.println("lütfen pozitif bir tam sayı giriniz");

            for(int i = 1; i <= n; i++){
                System.out.println(i + "sayıyı giriniz");
                int sayi  = input.nextInt();

                if(sayi > enBuyuk){
                    enBuyuk = sayi;
                }
                if(sayi < enKucuk){
                     enKucuk = sayi;
                }
            }
            System.out.println("en büyük sayıyı giriniz : "+ enBuyuk);
            System.out.println("en küçük sayıyı giriniz : "+ enKucuk);
        }
        input.close();

    }
}
