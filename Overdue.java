import java.util.Scanner;
class due_calc{
    Scanner S=new Scanner(System.in);
    int days,c_id,cat,amt,fine,grace;
    int penalty[][]={{5,10,15},{4,8,12},{3,6,10}};
    int lim[][]={{10,20},{15,25},{20,30}};
    due_calc(int days,int c_id,int cat,int amt){
        this.days=days;
        this.c_id=c_id;
        this.cat=cat;
        this.amt=amt;
        if (cat==1) grace=5;
        else if (cat==2) grace=7;
        else grace=10;
    }
    due_calc(){
        init();
        if (cat==1) grace=5;
        else if (cat==2) grace=7;
        else grace=10;
    }
    void init(){
        System.out.print("Enter your customer I'd:");
        c_id=S.nextInt();
        System.out.println("Ctaegory: 1-Silver 2-Gold 3-Platinum");
        System.out.print("Enter your category number(The number before your category name):");
        while (cat<0 || cat>0){
            System.out.println("Enter valid category:");
            cat=S.nextInt();
        }
        cat=S.nextInt();
        System.out.print("Enter due days:");
        days=S.nextInt();
        while (days<0){
            System.out.println("Enter valid days:");
            days=S.nextInt();
        }
        System.out.print("Enter your bill amount:");
        amt=S.nextInt();
        while (amt<0){
            System.out.println("Enter valid bill amount:");
            amt=S.nextInt();
        }
        if (cat==1) grace=5;
        else if (cat==2) grace=7;
        else grace=10;
    }
    void fine_calc(int days){
        if (cat==1){
            if (days<=grace) fine=0;
            else if (days<=10){
                fine=(days-5)*5;
            }
            else if (days<=20){
                fine=(days-10)*10+25;
            }
            else if (days>20){
                fine=(days-20)*15+125;
            }
        }
        else if (cat==2){
            if (days<=grace) fine=0;
            else if (days<=15){
                fine=(days-7)*4;
            }
            else if (days<=25){
                fine=(days-15)*8+32;
            }
            else if (days>25){
                fine=(days-25)*12+212;
            }
        }
        else{
            if (days<=grace) fine=0;
            else if (days<=20){
                fine=(days-10)*3;
            }
            else if (days<=30){
                fine=(days-20)*6+30;
            }
            else if (days>30){
                fine=(days-30)*12+90;
            }
        }
    }
    void fine_calc(){
        if (cat==1){
            if (days<=grace) fine=0;
            else if (days<=10){
                fine=(days-5)*5;
            }
            else if (days<=20){
                fine=(days-10)*10+25;
            }
            else if (days>20){
                fine=(days-20)*15+125;
            }
        }
        else if (cat==2){
            if (days<=grace) fine=0;
            else if (days<=15){
                fine=(days-7)*4;
            }
            else if (days<=25){
                fine=(days-15)*8+32;
            }
            else if (days>25){
                fine=(days-25)*12+212;
            }
        }
        else{
            if (days<=grace) fine=0;
            else if (days<=20){
                fine=(days-10)*3;
            }
            else if (days<=30){
                fine=(days-20)*6+30;
            }
            else if (days>30){
                fine=(days-30)*12+90;
            }
        }
    }
    int total=amt+fine;
    void disp(){
        int total=amt+fine;
        String category[]={"Silver","Gold","Platinum"};
        System.out.println("Customer I'd:"+c_id);
        System.out.println("category:"+category[cat-1]);
        System.out.println("Due days:"+days);
        System.out.println("Bill amount:"+amt);
        System.out.println("Fine:"+fine);
        System.out.println("Total:"+total);
    }
}
public class Overdue {
    public static void main(String[] args){
        Scanner S=new Scanner(System.in);
        System.out.print("Enter number of customers:");
        int n=S.nextInt();
        due_calc dc[]=new due_calc[n];
        int days,c_id,cat,amt;
        for (int i=0;i<n;i++){
            if (i%2==0) {
                System.out.print("Enter your customer I'd:");
                c_id=S.nextInt();
                System.out.println("Ctaegory: 1-Silver 2-Gold 3-Platinum");
                System.out.print("Enter your category number(The number before your category name):");
                cat=S.nextInt();
                while (cat<1 || cat>3){
                    System.out.println("Enter valid category:");
                    cat=S.nextInt();
                }
                System.out.print("Enter due days:");
                days=S.nextInt();
                while (days<0){
                    System.out.println("Enter valid days:");
                    days=S.nextInt();
                }
                System.out.print("Enter your bill amount:");
                amt=S.nextInt();
                while (amt<0){
                    System.out.println("Enter valid bill amount:");
                    amt=S.nextInt();
                }
                dc[i]=new due_calc(days,c_id,cat,amt);
                dc[i].fine_calc(days);
            }
            else{
                dc[i]=new due_calc();
                dc[i].fine_calc();
            }
        }
        for (int i=0;i<n;i++){
            dc[i].disp();
        }
        S.close();
    }
}