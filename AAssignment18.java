/*
  Assigment 18 (Print the day name)
  declare an array of weekdays 
  User will give a day number you have to print the equivalent day name
  
  Example 1
  input-> Enter day number (1-7) : 1
  output-> Monday
  
  Example 2
  input-> Enter day number (1-7) : 3
  output-> Wednesday
 */


import java.util.Scanner;

public class AAssignment18 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int daynumber;
        String[]weekdays={"MONDAY","TUESDAY","WEDNESDAY","ThursDAY","Friday","saturday","sunday"};
        
        System.out.print("enter day number(1-7): ");
        daynumber=input.nextInt();
       
        for(int i=0;i<weekdays.length;i++){
            
            if(daynumber==i+1){
                System.out.println(weekdays[i]);
            }
        }
        
        
        
    }
}