public enum Jour
{
    LUNDI,MARDI,MERCREDI,JEUDI,VENDREDI,SAMEDI,DIMANCHE;
    public boolean weekend()
    {
        return this == SAMEDI || this == DIMANCHE;
    }
    public boolean ouvrable()
    {
        return !weekend();
    }
}