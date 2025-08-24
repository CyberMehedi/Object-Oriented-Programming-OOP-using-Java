class ReturnValue1{
public static void main(String[]args){

ReturnValue1 value1= new ReturnValue1();
int IntValue =value1.getIntValue();

ReturnValue1 value2=new ReturnValue1();
float FloatValue = value2.getFloatValue();

System.out.println("This return an Integer value is "+ IntValue);

System.out.println("This return a Float value is "+FloatValue);

}

public int getIntValue(){

int low, highest, Total;
low =20;
highest = 50;
Total= low +highest;
return Total;

}

public float getFloatValue(){

float num1, num2, NewLastV;
num1 = 12.5f;
num2 = 25.5f;
NewLastV = num2-num1;
return NewLastV;
}
}