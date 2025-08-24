public class TypeC1 {
public static void main(String[] args) {
       
int input = 7; 
TypeC1 ls=new TypeC1();
ls.TypeC(7);

}

public static String TypeC(int input) {

int number=input;
String result = (number % 2 == 0) ? "Even" : "Odd";
System.out.println(result);    
}

}
