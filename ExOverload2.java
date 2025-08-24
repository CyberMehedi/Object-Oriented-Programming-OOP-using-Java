class ExOverload2{
int a =10;  int b = 5;

void add(){  
System.out.println (a+b);
}

void add(double num1, double num2){
System.out.println (num1 + num2);
}

void add (int n1, int n2, int n3){
System.out.println (n1 + n2 + n3);
}

void add (String n1, String n2){
System.out.println (n1 +" "+ n2 );
}

public static void main (String [] args){
ExOverload2 obj1 = new ExOverload2();
obj1.add(); 	
obj1.add(2.3, 4.8);
obj1.add(2,4,7);	
obj1.add("Hello","World");}}

