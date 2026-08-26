import java.util.Scanner;
class ftriangle{
public static void main(String[] args){
int n;
Scanner S=new Scanner(System.in);
System.out.print("Enter number of rows:");
n=S.nextInt();
int i=1;
while(i<=n){
int j=1;
while(j<=n-i){
System.out.print(" ");
j++;
}
int k=1;
while(k<=2*i-1){
System.out.print("*");
k++;
}
i++;
System.out.println();
}
S.close();
}
}
