import java.util.ArrayList;

/**
   CSC262 Module 3 Discussion
   Demonstrates conceptual differences between arrays and ArrayLists.
*/
public class DifferenceArraysArrayLists
{
   public static void main(String[] args)
   {
      System.out.println("=== Arrays vs ArrayList demo ===");
      System.out.println();

      showFixedSizeVsDynamic();
      System.out.println();
      showAccessAndUpdate();
      System.out.println();
      showInsertAndRemove();
      System.out.println();
      showPrimitiveVsWrapper();
   }

   // Array length is fixed after creation. ArrayList size can grow and shrink.
   public static void showFixedSizeVsDynamic()
   {
      System.out.println("1) Fixed size (array) vs dynamic size (ArrayList)");

      // Array: must choose length up front (here, 3 slots).
      String[] namesArray = new String[3];
      namesArray[0] = "Ana";
      namesArray[1] = "Ben";
      namesArray[2] = "Cara";
      // namesArray[3] = "Dan"; // would throw ArrayIndexOutOfBoundsException

      System.out.print("Array (length " + namesArray.length + "): ");
      printArray(namesArray);

      // ArrayList: start empty and add as needed; size() reports current count.
      ArrayList<String> namesList = new ArrayList<String>();
      namesList.add("Ana");
      namesList.add("Ben");
      namesList.add("Cara");
      namesList.add("Dan"); // allowed — list grows

      System.out.print("ArrayList (size " + namesList.size() + "): ");
      printArrayList(namesList);
   }

   // Array uses [index]. ArrayList uses get(index) and set(index, value).
   public static void showAccessAndUpdate()
   {
      System.out.println("2) Access and update syntax");

      int[] scoresArray = { 88, 91, 75 };
      scoresArray[1] = 95; // replace element at index 1
      System.out.println("Array after scoresArray[1] = 95: "
         + scoresArray[0] + ", " + scoresArray[1] + ", " + scoresArray[2]);

      ArrayList<Integer> scoresList = new ArrayList<Integer>();
      scoresList.add(88);
      scoresList.add(91);
      scoresList.add(75);
      scoresList.set(1, 95); // same idea, method call instead of []
      System.out.println("ArrayList after set(1, 95): "
         + scoresList.get(0) + ", " + scoresList.get(1) + ", " + scoresList.get(2));
   }

   // Inserting or removing in the middle is awkward with arrays (manual shift).
   // ArrayList add/remove at an index shifts elements for you.
   public static void showInsertAndRemove()
   {
      System.out.println("3) Insert and remove in the middle");

      // Partially filled array: capacity 5, only first 3 used.
      String[] cities = new String[5];
      cities[0] = "Seattle";
      cities[1] = "Portland";
      cities[2] = "Boise";
      int cityCount = 3;

      // Insert "Spokane" at index 1: shift right, then place value, then bump count.
      for (int i = cityCount; i > 1; i--)
      {
         cities[i] = cities[i - 1];
      }
      cities[1] = "Spokane";
      cityCount++;

      System.out.print("Array after manual insert at index 1: ");
      for (int i = 0; i < cityCount; i++)
      {
         System.out.print(cities[i]);
         if (i < cityCount - 1)
         {
            System.out.print(", ");
         }
      }
      System.out.println(" (filled " + cityCount + " of " + cities.length + ")");

      ArrayList<String> cityList = new ArrayList<String>();
      cityList.add("Seattle");
      cityList.add("Portland");
      cityList.add("Boise");
      cityList.add(1, "Spokane"); // insert at index 1 in one call
      cityList.remove(2);        // remove "Portland" (now at index 2)

      System.out.print("ArrayList after add(1, ...) and remove(2): ");
      printArrayList(cityList);
   }

   // Arrays can hold primitives directly (int, double, ...).
   // ArrayList stores objects, so use wrapper types (Integer, Double, ...).
   public static void showPrimitiveVsWrapper()
   {
      System.out.println("4) Primitives (array) vs wrappers (ArrayList)");

      double[] tempsArray = { 68.5, 71.0, 66.2 };
      System.out.print("double[] elements: ");
      for (int i = 0; i < tempsArray.length; i++)
      {
         System.out.print(tempsArray[i]);
         if (i < tempsArray.length - 1)
         {
            System.out.print(", ");
         }
      }
      System.out.println();

      // ArrayList<double> is illegal; use Double (wrapper class).
      ArrayList<Double> tempsList = new ArrayList<Double>();
      tempsList.add(68.5); // auto-boxing: double -> Double
      tempsList.add(71.0);
      tempsList.add(66.2);

      System.out.print("ArrayList<Double> elements: ");
      printDoubleList(tempsList);
   }

   public static void printArray(String[] values)
   {
      for (int i = 0; i < values.length; i++)
      {
         System.out.print(values[i]);
         if (i < values.length - 1)
         {
            System.out.print(", ");
         }
      }
      System.out.println();
   }

   public static void printArrayList(ArrayList<String> values)
   {
      for (int i = 0; i < values.size(); i++)
      {
         System.out.print(values.get(i));
         if (i < values.size() - 1)
         {
            System.out.print(", ");
         }
      }
      System.out.println();
   }

   public static void printDoubleList(ArrayList<Double> values)
   {
      for (int i = 0; i < values.size(); i++)
      {
         System.out.print(values.get(i));
         if (i < values.size() - 1)
         {
            System.out.print(", ");
         }
      }
      System.out.println();
   }
}
