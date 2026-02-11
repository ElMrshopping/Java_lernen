package mypack;

public abstract class Vehicules {
    protected int speed;
    public void vitesse(int vitesse)
    {
       this.speed = vitesse;
       System.out.println(this.speed);
    }
    public abstract void essence();
}
