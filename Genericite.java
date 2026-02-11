import java.util.ArrayList;
public class Genericite <T>{
    public void affichage(T nom)
    {
       ArrayList <T> list = new ArrayList<>();
       list.add(nom);
       for (T elem : list) {
           System.out.println(elem);
       }
    }
}
