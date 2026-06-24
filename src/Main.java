import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner s= new Scanner(System.in);
        s.useLocale(Locale.US);
        System.out.print("Nhập vận tốc (km/h):");
        Float Speed=s.nextFloat();
        System.out.print("Nhập thời gian đi (giờ)");
        Float Time=s.nextFloat();

        Float Distance= Speed*Time;

        System.out.printf(Locale.US,"Quãng đường đi được:%.2f",Distance);

        s.close();
    }
}