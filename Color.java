public enum Color {
    RED("Rouge" , "FF0000"),
    GREEN("Vert" , "15666");
     final String name;
     final String hexname;
    private Color(final String name , final String hexname)
    {
        this.name = name;
        this.hexname = hexname;
    }
    public String toString()
    {
        return this.name;
    }
}
