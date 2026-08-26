import java.util.Scanner;
class p5{
public static void main(String[] args){
char a,c;
int i;
Scanner S=new Scanner(System.in);
System.out.print("Enter a character:");
a=S.next().charAt(0);
i=(int) a;
System.out.println("Unicode Vlaue:"+i);
i+=5;
a = (char) i;
System.out.println("After Changes:"+a);
}
}
