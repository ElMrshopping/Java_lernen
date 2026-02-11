public class Player {
    private  String nameplayer;
    private int level;
    public   Player() {
      this.nameplayer = "Iconnu";
      this.level = 1;
      System.out.println("Name Player:" + this.nameplayer +"\n"+ "Level :" + this.level);
    }
    public   Player(String name ){
      this.nameplayer = name;
      this.level = 2;
      System.out.println("Name Player:" + this.nameplayer +"\n" + "Level :" + this.level);
    }
    public   Player(String name , int level){
      this.nameplayer = name;
      this.level = level;
      System.out.println("Name Player:" + this.nameplayer +"\n"+ "Level :" + this.level);
    }
}
