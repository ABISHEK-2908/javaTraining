import java.util.ArrayList;

public class search {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Apple");
        fruits.add("banana");
        System.out.println(fruits);
        boolean hasBanana = fruits.contains("banana"); // true
        int firstApple = fruits.indexOf("Apple");   
        int lastApple = fruits.lastIndexOf("Apple"); 
        int missing = fruits.indexOf("Orange");   
        boolean torf = fruits.contains("banana");
        System.out.println("firstapple:" + firstApple );
        System.out.println("lastapple:" + lastApple );
        System.out.println("t or f :" + hasBanana);
        System.out.println("missing:" + missing );
        //
    }
}

