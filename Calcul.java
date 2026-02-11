
import java.util.Scanner;

public class Calcul  {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Donnez un nombre:");
       int nbre1= sc.nextInt();
       System.out.println("Donnez un autre nombre:");
       int nbre2=sc.nextInt();
       addition(nbre1, nbre2);
       sc.close();
   }
   public static int  addition( int a ,  int b)
   {
     int va = a;
     int vb = b;
     int r = 1;
     int vr = 1;
     while(r != 0)
     {
        vr = r;
        r = va % vb;
        va = vb;
        vb = r;
        System.out.println(va);
     }
     return vr;
   } 
}
