import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
//HashMap : 
public class Carte {
 public static void main(String[] args) throws Exception { 
    System.out.println("Bienvenue sur le Systeme d' Enregistrement");
     HashMap<Integer , String> hash = new HashMap<>();
     BufferedReader buffer = new BufferedReader(new InputStreamReader(System.in));
     System.out.println("Nom :");
     String nom = buffer.readLine();
     Scanner sc = new Scanner(System.in);
     System.out.println("Matricule :");
     int matricule= sc.nextInt();
     hash.put(matricule , nom);
     sc.close();
    for(Map.Entry<Integer , String> ent : hash.entrySet())
    {
        System.out.println(ent.getKey() +"->" + ent.getValue());
    }
    Color couleur = Color.GREEN;
    for(Color c : couleur.values())
    System.out.println(c.toString());
 }   
}
//TreeMap : pas de doublons(sauf pour les valeurs) , acces rapide ,trie automatiquement , mais lent
//HashMap : pas de doublons(sauf pour les valeurs) , acces rapide , pas de trie , rapide