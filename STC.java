import java.util.Scanner;
public class STC {
    public static void main(String[] args){
        Scanner S=new Scanner(System.in);
        double discount;
        double phsc,distance,sc;
        int time[]=new int[3];
        System.out.print("Enter the distance travelled:");
        distance=S.nextDouble();
        System.out.print("Enter percentage of Service Charge:");
        sc=S.nextDouble();
        System.out.print("Enter percentage of Peak Hour Service Charge:");
        phsc=S.nextDouble();
        System.out.print("Enter percentage of Discount:");
        discount=S.nextDouble();
        System.out.print("Enter Hour:");
        time[0]=S.nextInt();
        System.out.print("Enter Minutes:");
        time[1]=S.nextInt();
        System.out.print("Enter 0-AM 1-PM:");
        time[2]=S.nextInt();
        stcbc s=new stcbc(discount, phsc, distance, sc, time);
        s.isPeak();
        s.kmfare();
        s.total_cal();
        s.disp();
        S.close();
    }
}
interface cc{
    default void isPeak(){}
}
interface bc extends cc{
    final String name="BK BOOKING";
    static void disp(){}
    void total_cal();
}
interface ac{
    void kmfare();
}
class stcbc implements bc,ac{
    double discount,km;
    double phsc,fare,distance,sc;
    int time[]=new int[3];
    boolean peak=false;
    stcbc(double discount,double phsc,double distance,double sc,int time[]){
        this.discount=discount/100;
        this.distance=distance;
        this.phsc=phsc/100;
        this.sc=sc/100;
        this.time=time;
    }
    public void disp(){
        System.out.println();
        System.out.println(name);
        System.out.println("Amount:"+km);
        System.out.println("Service Charges:"+sc);
        System.out.println("Peak Hour Charges:"+phsc);
        System.out.println("Discount:"+discount);
        System.out.println("Total Fare:"+fare);
    }
    public void isPeak(){
        if ((time[0]>9 && time[2]==0)||(time[0]<10 && time[2]==1)){
            peak=true;
        }
        else{
            phsc=0;
        }
    }
    public void kmfare(){
        if (distance<=10){
            km=distance*250;
            
        }
        else if(distance<=25){
            km=(distance-10)*200+2500;
        }
        else{
            km=(distance-25)*150+5500;
        }
        sc*=km;
        discount*=km;
        phsc*=km;
    }
    public void total_cal(){
        if (peak){
            fare=km+phsc-discount+sc;
        }
        else{
            fare=km+phsc-discount+sc;
        }
    }
}