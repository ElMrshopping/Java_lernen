package mypack;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;
import java.util.TreeSet;
public class Ensemble {
    public void hashset()
    {
       HashSet<Integer> hs = new HashSet<Integer>();//HashSet fait pas de trie automatiquement , pas de doublons
       Scanner sc = new Scanner(System.in);
       for(int i=0 ; i <= 5 ; i++)
       {
         System.out.println("Gibt ein Zahl :");
         hs.add(sc.nextInt());
       }
       Iterator<Integer> interateur = hs.iterator();
       while(interateur.hasNext())
       {
        System.out.println(interateur.next());
       }
       sc.close();
    }
    public void treeset() throws Exception
    {
        TreeSet<String> tr = new TreeSet<String>();//Treeset fait un trie automatiquement, pas de doublons
        BufferedReader buffer = new BufferedReader(new InputStreamReader(System.in));
        for (int y = 0; y < 5; y++) {
            System.out.println("Buchtaben bitten :");
            tr.add(buffer.readLine());
        }
        Iterator<String> inter = tr.iterator();
        while(inter.hasNext())
        {
            System.out.println(inter.next());
        }
    }
}
