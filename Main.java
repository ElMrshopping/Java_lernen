
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.InputMismatchException;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Scanner;
import java.util.Stack;
import java.util.StringTokenizer;
import mypack.Car;
import mypack.Carsable;
import mypack.Ensemble;
import mypack.Etudiantant;
import mypack.Files;
import mypack.Individue;
import mypack.Ships;
import mypack.Students;
import mypack.Teacher;
import mypack.Vehicules;
public class Main {
    public static void main(String[] args) throws Exception {
        var time = 22;
        String result = (time < 18) ? "Guten Morgen" 
        : (time == 20) ? "Guten Abend"
        : "Gute Nacht" ;
        System.out.println(result);
        var age = 20;
        var isCitizen = true;
        if (age >= 18) {
            System.out.println("Old enought to vote");

        if (isCitizen) {
            System.out.println("And you are citizen , so you can vote");
        } 
        else
        {
            isCitizen= false;
            System.out.println("But you  musst be a citizen");
        }
    }
        else {
            
            System.out.println("Not old enough to vote");

        }
        var x = 15;
        var y = 18;
        String solution = !(x<y) ? "x ist größer als y" : "y ist größer als x";
        System.out.println(solution);
        var nbre = 4;
        switch (nbre) {
            case 4:
                for (int i = 0; i <= 10; i++) {
                    System.out.println(i+"*"+nbre+"="+i*nbre);
                }
                break;
        
            default:
            System.out.println("Noch mal versuchen");
                break;
        }
        int [] cars = {1,2,3,4,5,6,7,8,9,10};
        for (int car : cars) {
            if (car%2 != 0) {
                continue;
            }
            System.out.println(car);
        }
        Cat c1 = new Cat("albert", 12);
        Cat c2 = new Cat ("charles", 12);
        Stack<Cat> catg = new Stack<Cat>();
        catg.push(c1);
        catg.push(c2);
        ListIterator<Cat> licat = catg.listIterator();
        while(licat.hasNext())
        {
            licat.next().miauow();
        }
        catg.peek().miauow();// on recupere le premier element (etant donne que Stack utilise la structure LIFO par consequent le dernier est en effet le premier)
        prog();
        var s1 = addition(1,1);
        var s2 = addition(2.145 , 14.4558);
        System.out.println(s1);
        System.out.println(s2);
        LinkedList<Player> player = new LinkedList<Player>();// LinkedList est une liste enchaine et permet l'acces rapide a une donnee
        Player pl1 = new Player();
        Player pl2 = new Player("Boby");
        Player pl3 = new Player("Sow",3);
        player.addFirst(pl2);
        player.add(pl1);
        player.addLast(pl3);
        System.out.println("Enregistrement :"+ Registration.getnumberreg());
        Registration sr = new Registration(2020);
        System.out.println("Enregistrement :"+ Registration.getnumberreg());
        Registration sr1 = new Registration(2025);
        /*sr.setexpiration(2025);
        var z = sr.getexpiration();
        System.out.println(z);*/
        int [][] tab =
   {
    {1,2,3},
    {4,5,6}
   } ;
     /*for (int i = 0; i < tab.length; i++) {
     for(int j = 0;  j< tab[i].length; j++) {
             System.out.println(tab[i][j]); 
         }
     }
     for (int [] elem : tab) {
        for (int re : elem) {
             System.out.println(re);
        }
         
     }*/
    printTab(tab);
    String ch = "Hallo";
    String ch1 = "world";
    System.out.println(ch.length());
    System.out.println(ch.toLowerCase());
    System.out.println(ch.trim());
    System.out.println(ch.concat(ch1));
    System.out.println(ch.replace("Hallo", "Guten Morgen"));// pour remlacer une chaine de caractere par une autre
    System.err.println(ch1.charAt(3));//pour afficher un caractere precis dans une chaine de caractere
    System.out.println(ch.substring(0,3));// pour plusieurs caractere dans une chaine
    System.out.println(ch.equals(ch1));// compare deux chaines de caracteres et retourne un bolean
    System.out.println(ch.compareTo(ch1));// compare deux chaines selon la table ASCII tout en soustrant leurs valeurs ASCII
    String s = "www/boby-tresor/jkkk";
    StringTokenizer st = new StringTokenizer(s, "bby");// permet de manipuler une chaime de caractere tout en la subdivisant selon un delimiiteur
     while(st.hasMoreTokens())
        System.out.println(st.nextToken());
    StringBuffer sbuffer = new StringBuffer();// avec StringBuilder/ StringBuffer on alloue une capcite 16 par defaut pour le chaine de caractere
    sbuffer.insert(0,"Ich bin Boby");// avec insert on peut preciser l'indice ou sera stocker la chaine
    System.out.println(sbuffer);
    sbuffer.append("ich komme aus Kamerun");
    System.out.println(sbuffer);
    Teacher te = new Teacher();
    te.Anmeldung("Boby Tetsa Djou");
    te.Gehalt("01234567");
    Students eleve = new Students();
    eleve.Age(18 , "Aurel Marc");
    InputStreamReader saisi = new InputStreamReader(System.in);
    BufferedReader sv = new BufferedReader(saisi);
    System.out.println("VEillez siaisir votre Nom");
    String nom = sv.readLine();
    System.out.println(nom);
    int z;
    try{
    Scanner src = new Scanner(System.in);
    System.out.println("vgeben sie bitte ein Zahl");
     z = src.nextInt();
    }
    catch(InputMismatchException e)
    {
       
        //e.printStackTrace();//permet d'afficher les exceptions leves sous forme de pile
        String m =e.getMessage();// permet de recuperer le message lien a l'execption levee
        System.out.println(m);
        
    }
    // finally est utilise pour executer une instruction malgre qu'un execption soit levee ou pas
    finally
    {
        z = 1;
        System.out.println(z);
    }
    int [][] matrice = new int[2][3];
    for (int i = 0; i < matrice.length; i++) {
        for (int j = 0; j < matrice[i].length; j++) {
            Scanner vr = new Scanner(System.in);
            System.out.println("Entrez un nombre");
            matrice[i][j] = vr.nextInt();
            vr.close();
        }
    }
    /*int compteur = 0;
    for(int []tab2 : matrice)
    {
        for(int res : tab2)
        {
            System.out.println("Element  : " + compteur + " " +res) ;
            compteur = compteur + 1;
        }
    }*/
    System.out.println(matrice[0][1]);
    Individue jemand = new Individue();
    jemand.individue();
    jemand.vote();
    jemand.pass();
    Vehicules []sommeVehicules = new Vehicules[2];
    sommeVehicules[0] = new Car();
    sommeVehicules[1] = new Ships();
    Carsable [] element = new Carsable[2];
    element[0] = new Car();
    element[1] = new Ships();
    for(Carsable e : element)
    {
        e.prix();
    }
    Etudiantant cv = new Etudiantant();
    cv.inscription();
    Files fil = new Files();
    fil.file();
    Ensemble tr = new Ensemble();
    tr.hashset();
    tr.treeset();
    }
    public static  void prog(){ // static: indique a la machine java que cette methode appartient a la classe Main donc pas besoin de creer un objet lors de l'execution
        System.out.println("bonjour tous le monde");
    }
    public static int addition(int a, int b) {
        return a+b;
    }
    public static double addition(double a , double b){
        return a+b;
    }
    public static void printTab(int [][] t) {
        for (int[] t2 : t) {
            for (int resultat  : t2) {
                System.out.println(resultat);
            }
        }
    }
   
}
