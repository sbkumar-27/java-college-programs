import java.util.Scanner;
class pp2{
public static void main(String[] args){
int num,sum,face,place,temp;
sum=0;
place=1;
System.out.println("Enter a number:");
Scanner S= new Scanner(System.in);
num=S.nextInt();
temp=num;
while(temp>0){
sum+=temp%10;
temp=temp/10;
}
System.out.println("sum:"+sum);
System.out.println("Enter a number:");
face=S.nextInt();
temp=num;
while(temp>0){
if (temp%10==face){
break;
}
temp=temp/10;
place=place*10;
}
place*=face;
System.out.println("Place:"+place);
System.out.println("Face:"+face);
}
}