import java.util.Scanner;
class numtriangle{
public static void main(String[] args){
int n;
Scanner S=new Scanner(System.in);
System.out.print("Enter number of rows:");
n=S.nextInt();
int i=1;
do{
int j=1;
do{
System.out.print(j+" ");
j++;
}while(j<=i);
i++;
System.out.println();
}while(i<=n);
}
}