package mypack;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Files { 
    public void file() throws Exception
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Donnez un nombre");
        int nbre = sc.nextInt();
        sc.close();
        PriorityQueue<Integer> file = new PriorityQueue<Integer>();
        for (int i = 0; i < 10; i++) {
            int result = nbre * i;
            file.add(result);
        }
       Iterator<Integer> interateur = file.iterator();
       while(interateur.hasNext())
       {
        System.out.println(interateur.next());
       }
       BufferedReader st =new BufferedReader(new InputStreamReader(System.in));
       ArrayDeque<String>tab = new ArrayDeque<String>(6);
       String name;
       for(int y = 0; y <= 5 ; y++)
       {
        System.out.println("Veillez saisir un nom:");
         name = st.readLine();
        tab.add(name);
       }
       Iterator<String> interator = tab.iterator();
       while(interator.hasNext())
       {
        System.out.println(interator.next());
       }
    }
}
