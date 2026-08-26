import java.util.Scanner;
class p8{
public static void main(String[] args){
Scanner S=new Scanner(System.in);
System.out.print("Enter the marks obtained:");
int marks=S.nextInt();
boolean result;
if (marks>50) result=true;
else result=false;
if (result) System.out.println("PASS");
else System.out.println("FAIL");
S.close();
}
}