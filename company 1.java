import java.util.Scanner;
public class company {
    public static void main(String[] args){
        Scanner S=new Scanner(System.in);
        System.out.print("Enter number of employee:");
        int n=S.nextInt();
        S.nextLine();
        employee emp[]=new employee[n];
        String Cname,location;
        int empid,hr,category,lm;
        for (int i=0;i<n;i++){
            System.out.print("Enter company name:");
            Cname=S.nextLine();
            System.out.print("Enter company location:");
            location=S.nextLine();
            System.out.print("Enter employee I'd:");
            empid=S.nextInt();
            System.out.println("Category 1-Fulltime 2-Contract");
            System.out.print("Enter you Category:");
            category=S.nextInt();
            System.out.print("Enter daily limit:");
            lm=S.nextInt();
            System.out.print("Enter number of hours worked:");
            hr=S.nextInt();
            S.nextLine();
            if (i%2==0){
                emp[i]=new fulltime(Cname,location,empid,hr,category,lm);
            }
            else{
                emp[i]=new contract(Cname, location, empid, hr, category, lm);
            }
        }
        for (int i=0;i<n;i++){
            emp[i].sal_cal();
            emp[i].display();
        }
        S.close();
    }
}

class Comp{
    String Cname,location;
    Comp(String Cname,String location){
        this.Cname=Cname;
        this.location=location;
    }
    void sal_cal(){}
    void display(){
        System.out.println("Company name:"+Cname);
        System.out.println("Location:"+location);
    };
}
class employee extends Comp{
    int empid,hr;
    int category;
    employee(String Cname,String location,int empid,int category,int hr){
        super(Cname,location);
        this.empid=empid;
        this.category=category;
        this.hr=hr;
    }
    void display(){
        super.display();
        String cat[]={"Full time","Contract"};
        System.out.println("Employee I'd:"+empid);
        System.out.println("Category:"+cat[category-1]);
    }
    void sal_cal(){}
}

class fulltime extends employee {
    int category = 1;
    int sal, ic, lm, wg, icg, ehr;

    fulltime(String Cname, String location, int empid, int hr, int category, int lm) {
        super(Cname, location, empid, category, hr);
        ic = 1500; 
        this.lm = lm;
        wg = 2500; 
    }

    void sal_cal() {
        if (hr > lm) {
            sal = (hr - lm) * ic + (lm * wg); 
            icg = (hr - lm) * ic;
            ehr = hr - lm;
        } else {
            sal = hr * wg;
            icg = 0;
            ehr = 0;
        }
    }

    void display(){
        super.display();
        System.out.println("Working hours limit:"+lm);
        System.out.println("Worked hours:"+hr);
        System.out.println("Extra hours worked:"+ehr);
        System.out.println("Incentive given:"+(icg));
        System.out.println("Total Salary:"+sal);
    }
}

class contract extends employee {
    int category = 2;
    int sal, ic, lm, wg, icg, ehr;

    contract(String Cname, String location, int empid, int hr, int category, int lm) {
        super(Cname, location, empid, category, hr);
        ic = 750; 
        this.lm = lm;
        wg = 1500; 
    }

    void sal_cal() {
        if (hr > lm) {
            sal = (hr - lm) * ic + (hr * wg); 
            icg = (hr - lm) * ic;
            ehr = hr - lm;
        } else {
            sal = hr * wg;
            icg = 0;
            ehr = 0;
        }
    }


    void display(){
        super.display();
        System.out.println("Working hours limit:"+lm);
        System.out.println("Worked hours:"+hr);
        System.out.println("Extra hours worked:"+ehr);
        System.out.println("Incentive given:"+(icg));
        System.out.println("Total Salary:"+sal);
    }
}