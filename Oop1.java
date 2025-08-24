class Oop1{

String a ="java";  String b = "program";

void poly(){  
System.out.println (a+" "+b);
}

void poly(int num1, int num2){
System.out.println (num1 + num2);
}

void poly (double num1, double num2, double num3){
System.out.println (num1 + num2 + num3);
}

void poly (char ch1, char ch2){
System.out.println (ch1 +" "+ ch2 );
}

public static void main (String [] args){
Oop1 ob1 = new Oop1();
ob1.poly(); 	
ob1.poly(2, 4);
ob1.poly(2.5,4.5,7.5);	
ob1.poly('A','B');}

}