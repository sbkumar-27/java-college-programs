import java.util.Scanner;
public class hrbs {
    public static void main(String[] args) {
        Scanner S=new Scanner(System.in);
        cbkg bkg[]=new cbkg[100];
        boolean flag=true;
        int temp,i=0;
        int roomno[],roomtype,days,rno,temp2,rid;
        String Cname;
        long phno;
        System.out.println();
        System.out.println("--------------------BK HOTELS--------------------");
        while (flag){
            System.out.println();
            System.out.println("Enter 1 to make a booking");
            System.out.println("Enter 2 to Checkout");
            System.out.println("Enter 3 to close");
            System.out.print("Enter you option:");
            temp=S.nextInt();
            if (temp==1){
                System.out.print("Enter your name:");
                S.nextLine();
                Cname=S.nextLine();
                System.out.print("Enter your phone Number:");
                phno=S.nextLong();
                System.out.print("Enter number of rooms booked:");
                rno=S.nextInt();
                roomno=new int[rno];
                System.out.println("Enter 1-Standard 2-Deluxe 3-Suite");
                System.out.print("Room Type(The number before corresponding type):");
                roomtype=S.nextInt();
                for (int j=0;j<rno;j++){
                    System.out.print("Enter "+(j+1)+" room number:");
                    roomno[j]=S.nextInt();
                }
                rid=rtype.id;
                System.out.println("Your Booking I'd:"+rid);
                bkg[i++]=new cbkg(roomno, rno, Cname, phno, roomtype,rid);
            }
            else if (temp==2){
                System.out.print("Enter your Booking I'd:");
                temp2=S.nextInt();
                for (int j=0;j<i;j++){
                    if (temp2==bkg[j].rid){
                        System.out.print("Enter number of days stayed:");
                        days=S.nextInt();
                        bkg[j].getDays(days);
                        bkg[j].total_cal();
                        bkg[j].disp();
                        break;
                    }
                    if (i-j==1){
                        System.out.println("No such record found:");
                    }
                }
            }
            else if(temp==3){
                System.out.println();
                rtype.rdisp();
                flag=false;
            }
            else{
                System.out.println("Invalid Option");
                continue;
            }
        } 
        S.close();
    } 
}
abstract class rtype{
    final static String rname="BK HOTELS";
    static int id=100,bkgs=0;
    static {
        id++;
    }
    String rtypes[]={"STANDARD","DELUXE","SUITE"};
    int roomno[],roomtype,days,rno,price,amt;
    double total;
    String Cname;
    long phno;
    abstract void disp();
    abstract void total_cal();
    static void rdisp(){
        System.out.println("Total Bookings:"+bkgs);
    }
}
class  cbkg extends rtype{
    int roomno[],roomtype,days,rno,price[]={750,1000,5000},amt;
    double total;
    final int rid;
    final double tax=0.12;
    double tpaid;
    String Cname;
    long phno;
    {
        id++;
        bkgs++;
    }
    cbkg(int roomno[],int rno,String Cname,long phno,int roomtype,int rid){
        this.Cname=Cname;
        this.phno=phno;
        this.rno=rno;
        this.roomno=new int[rno];
        this.roomno=roomno;
        this.roomtype=roomtype;
        this.rid=rid;
    }
    int giveId(){
        return rid;
    }
    void total_cal(){
        amt=price[roomtype-1]*rno*days;
        tpaid=(amt*tax);
        total=amt+tpaid;
    }
    void getDays(int d){
        days=d;
    } 
    void disp(){
        System.out.println();
        System.out.println("---------------BILL---------------");
        System.out.println("Name:"+Cname);
        System.out.println("Phone Number:"+phno);
        System.out.println("Number of rooms booked:"+rno);
        System.out.println("Number of days stayed:"+days);
        System.out.println("Room Type:"+rtypes[roomtype-1]);
        System.out.println("Rooms booked");
        for (int i=0;i<rno;i++){
            System.out.println("Room "+(i+1)+":"+roomno[i]+" ");
        }
        System.out.println("Bill amount:"+amt);
        System.out.println("Tax:"+tpaid);
        System.out.println("Total amount:"+total);
        System.out.println();
        System.out.println("-------------------THANK YOU--------------------");
    }
}