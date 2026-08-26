import java.util.Scanner;
class ihalftriangle{
public static void main(String[] args){
int n;
Scanner S=new Scanner(System.in);
System.out.print("Enter number of rows:");
n=S.nextInt();
for (int i=n;i>0;i--){
for (int j=0;j<i;j++) System.out.print("*");
System.out.println();
}
}
}
