import java.util.ArrayList;

// CSC262 discussion example: arrays compared with ArrayList
public class DifferenceArraysArrayLists
{
   public static void main(String[] args)
   {
      System.out.println("Arrays vs ArrayList");
      System.out.println();

      fixedSizeVsGrowing();
      System.out.println();
      accessAndChange();
      System.out.println();
      insertAndRemove();
      System.out.println();
      primitivesVsWrappers();
   }

   // Array length stays the same after you create it. ArrayList can grow.
   public static void fixedSizeVsGrowing()
   {
      System.out.println("1. Fixed size vs growing size");

      // array needs a size when you create it
      String[] names = new String[3];
      names[0] = "Ana";
      names[1] = "Ben";
      names[2] = "Cara";
      // names[3] = "Dan"; // runtime error: index out of bounds

      System.out.print("array length " + names.length + ": ");
      for (int i = 0; i < names.length; i++)
      {
         System.out.print(names[i]);
         if (i < names.length - 1)
         {
            System.out.print(", ");
         }
      }
      System.out.println();

      // ArrayList starts empty; add() can keep adding items
      ArrayList<String> nameList = new ArrayList<String>();
      nameList.add("Ana");
      nameList.add("Ben");
      nameList.add("Cara");
      nameList.add("Dan"); // this is fine; the list grows

      System.out.print("ArrayList size " + nameList.size() + ": ");
      for (int i = 0; i < nameList.size(); i++)
      {
         System.out.print(nameList.get(i));
         if (i < nameList.size() - 1)
         {
            System.out.print(", ");
         }
      }
      System.out.println();
   }

   // array uses [], ArrayList uses get and set
   public static void accessAndChange()
   {
      System.out.println("2. Access and change values");

      int[] scores = { 88, 91, 75 };
      scores[1] = 95;
      System.out.println("array after scores[1] = 95: "
         + scores[0] + ", " + scores[1] + ", " + scores[2]);

      ArrayList<Integer> scoreList = new ArrayList<Integer>();
      scoreList.add(88);
      scoreList.add(91);
      scoreList.add(75);
      scoreList.set(1, 95);
      System.out.println("ArrayList after set(1, 95): "
         + scoreList.get(0) + ", " + scoreList.get(1) + ", " + scoreList.get(2));
   }

   // inserting in an array means shifting by hand; ArrayList has add(index, value)
   public static void insertAndRemove()
   {
      System.out.println("3. Insert and remove");

      // partially filled array: 5 slots, only 3 used so far
      String[] cities = new String[5];
      cities[0] = "Seattle";
      cities[1] = "Portland";
      cities[2] = "Boise";
      int count = 3;

      // put Spokane at index 1: move items right, then store it
      for (int i = count; i > 1; i--)
      {
         cities[i] = cities[i - 1];
      }
      cities[1] = "Spokane";
      count++;

      System.out.print("array after insert at 1: ");
      for (int i = 0; i < count; i++)
      {
         System.out.print(cities[i]);
         if (i < count - 1)
         {
            System.out.print(", ");
         }
      }
      System.out.println(" (using " + count + " of " + cities.length + ")");

      ArrayList<String> cityList = new ArrayList<String>();
      cityList.add("Seattle");
      cityList.add("Portland");
      cityList.add("Boise");
      cityList.add(1, "Spokane"); // one call to insert
      cityList.remove(2); // removes Portland

      System.out.print("ArrayList after add(1, ...) and remove(2): ");
      for (int i = 0; i < cityList.size(); i++)
      {
         System.out.print(cityList.get(i));
         if (i < cityList.size() - 1)
         {
            System.out.print(", ");
         }
      }
      System.out.println();
   }

   // arrays can use int/double directly; ArrayList needs Integer/Double
   public static void primitivesVsWrappers()
   {
      System.out.println("4. Primitives vs wrapper types");

      double[] temps = { 68.5, 71.0, 66.2 };
      System.out.print("double[]: ");
      for (int i = 0; i < temps.length; i++)
      {
         System.out.print(temps[i]);
         if (i < temps.length - 1)
         {
            System.out.print(", ");
         }
      }
      System.out.println();

      // ArrayList<double> does not compile; use Double
      ArrayList<Double> tempList = new ArrayList<Double>();
      tempList.add(68.5); // auto-boxing turns double into Double
      tempList.add(71.0);
      tempList.add(66.2);

      System.out.print("ArrayList<Double>: ");
      for (int i = 0; i < tempList.size(); i++)
      {
         System.out.print(tempList.get(i));
         if (i < tempList.size() - 1)
         {
            System.out.print(", ");
         }
      }
      System.out.println();
   }
}
