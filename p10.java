import java.util.Scanner;
class p10{
public static void main(String[] args){
byte age;
float population;
long number;
double temperature;
char grade;
boolean result;
float distance;
double percentage;
Scanner S=new Scanner(System.in);
System.out.print("Enter the age of the student:");
age=S.nextByte();
System.out.println();
System.out.print("Enter the population of city:");
population=S.nextFloat();
System.out.println();
System.out.print("Enter the phone number:");
number=S.nextLong();
System.out.println();
System.out.print("Enter the temperature of the city:");
temperature=S.nextDouble();
System.out.println();
System.out.print("Enter the Grade of the student:");
grade=S.next().charAt(0);
System.out.println();
System.out.print("Enter if the student is pass/fail(true if pass and false if fail):");
result=S.nextBoolean();
System.out.println();
System.out.print("Enter the distance between two cities:");
distance=S.nextFloat();
System.out.println();
System.out.print("Enter the percentageof marks scored by the student:");
percentage=S.nextDouble();
System.out.println();
System.out.println("Age:"+age);
System.out.println("Population:"+population);
System.out.println("Number:"+number);
System.out.println("Temperature:"+temperature);
System.out.println("Grade:"+grade);
System.out.println("Result:"+result);
System.out.println("Distance:"+distance);
System.out.println("Percentage:"+percentage);
}
}