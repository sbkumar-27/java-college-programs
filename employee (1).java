import java.util.Scanner;
public class employee {
    public static void main(String[] args){
        int n,entry[],exit[],missed[][],en=0,ex=0,ms=0;
        Scanner S=new Scanner(System.in);
        System.out.print("Enter number of employees working:");
        n=S.nextInt();
        entry=new int[n];
        exit=new int[n];
        missed=new int[n][2];
        int i=0;
        System.out.println("Entry!!");
        while (i<n){
            int flag;
            System.out.print("Enter your id number:");
            flag=S.nextInt();
            if (flag==0) break;
            entry[i++]=flag;
            en++;
        }
        i=0;
        System.out.println("Exit!!");
        while (i<n){
            int flag;
            System.out.print("Enter your id number:");
            flag=S.nextInt();
            if (flag==0) break;
            exit[i++]=flag;
            ex++;
        }
        for (i=0;i<en;i++){
            int flag=1;
            for (int j=0;j<ex;j++){
                
                if (entry[i]==exit[j]){
                    //System.out.println(entry[i] + exit[j]);
                    flag=0;
                    break;
                }
            }
            if (flag!=0){
                //System.out.println(entry[i]+i);
                missed[ms][0]=entry[i];
                missed[ms][1]=1;
                ms+=1;
            }
        }
        for (i=0;i<ex;i++){
            int flag=1;
            for (int j=0;j<en;j++){
                //int flag=1;
                if (exit[i]==entry[j]){
                    //System.out.println(entry[i] + exit[j]);
                    flag=0;
                    break;
                }
            }
            if (flag!=0){
                //System.out.println(entry[i]+i);
                missed[ms][0]=entry[i];
                missed[ms][1]=0;
                ms+=1;
            }
        }
        for (i=0;i<ms;i++){
            String ent[]={"Entry","Exit"};
            System.out.println("Number:"+missed[i][0]);
            System.out.println("Missed at:"+ent[missed[i][1]]);
        }
        S.close();
    }
}
