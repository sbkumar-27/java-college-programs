import java.util.Scanner;
import java.util.*;
class pp2{
    public static void main(String args[]){
        Scanner S=new Scanner(System.in);
        String fname,lname;
        System.out.println("Enter your first name:");
        fname=S.nextLine();
        System.out.println("Enter your last name:");
        lname=S.nextLine();
        String email=fname.substring(0, 3)+"."+lname.substring(0, 3)+"@xxmail.com";
        System.out.println("Email: " + email);
    }
}