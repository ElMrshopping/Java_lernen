public class Cat {
    private String vnom;
    private int vage;
    public Cat(String nom , int age)
    {
        System.out.println("je suis un chat :" +this);//this : contient l'adresse memoire
        this.vnom = nom;
        this.vage = age;

    }
    public void miauow ()
    {
        System.out.println(this.vnom + "a " + " " +this.vage);
    }
}
