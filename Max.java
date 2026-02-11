public class Max {
    public static void main(String [] args)
    {
        int [] tab = {10,15,45};
       int result = operation(tab);
       System.out.println(result);
       int [] tab_sort = sortierung(tab);
       for(int element : tab_sort)
       {
         System.out.println(element);
       }
    }
    public static int operation(int [] t)
    {
        int min = t[0];
        int max = t[0];
        int produkt;
        for(int i =0 ; i < t.length ; i++)
        {
            if(min > t[i])
            {
                min = t[i];
            }
            if(max < t[i])
            {
                max = t[i];
            }
        }
        System.out.println(min);
        System.out.println(max);
        return produkt = max * min;

    }
    public static int [] sortierung(int [] array)
    {
        int temp=0;
        for(int i=0; i < array.length ; i++)
        {
          for (int j=i+1 ; j < array.length ; j++)
          {
                if(array[j] < array[i])
                {
                    array[i] = array[j];
                    temp = array[i];
                    array[j] = temp;
                }
          }
    }
    return array;
}
}
