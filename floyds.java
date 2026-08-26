import java.util.Scanner;
class floyds{
public static void main(String[] args){
int n,count=1;
Scanner S=new Scanner(System.in);
System.out.print("Enter number of rows:");
n=S.nextInt();
for (int i=0;i<n;i++){
for (int j=0;j<=i;j++){
System.out.print(count++ + " ");
}
System.out.println();
}
S.close();
}
}
