import java.util.ArrayList;

public class ArrayListDemo2 {
    public static void main(String[] args) {
        ArrayList<Integer> number = new ArrayList<>();

        System.out.println("size = " + number.size());

        // Adding elements
        number.add(10);
        number.add(20);
        number.add(30);
        number.add(3, 40);  // Adds 40 at index 3
	
	for(int x:number){
	System.out.println(" "+x);

}

       System.out.println(); 
	System.out.println("size = " + number.size());
    }
}
