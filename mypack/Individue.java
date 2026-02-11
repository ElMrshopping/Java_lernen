package mypack;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Individue extends Kameruners  {
    public void individue() throws Exception
    {
        BufferedReader sc = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Donnez votre Nationalite");
        String nationality = sc.readLine();
        super.Nationalite(nationality);
    }
    public void vote()
    {
        Scanner srv = new Scanner(System.in);
        System.out.println("Donnez votre age");
        int age = srv.nextByte();
        srv.close();
        if(age < 21)
        {
            System.out.println("Impossible de voter");
        }
        else{
            System.out.println("Eligible au vote");
        }
    }
    public void pass()
    {
        if(result == true)
        {
            System.out.println("Vous pouvez obtenir le passport Camerounais");
        }
        else{
            System.out.println("Vous ne pouvez pas obtenir le passport Camerounais");
        }
    }
}
