import java.util.Scanner;
public class store {
    public static void main(String[] args){
        Scanner S=new Scanner(System.in);
        int sn,dn,total=0,gtotal=0;
        String sold[][],category[]={"Electronics","Groceries","Stationary"};
        String Details[][],cbased[][][];
        //details
        System.out.print("Enter number of items in the store before sales:");
        dn=S.nextInt();
        Details=new String[dn][3];
        for (int i=0;i<dn;i++){
            System.out.print("Enter the category of product"+ i+1 +":");
            Details[i][0]=S.nextLine();
            System.out.print("Enter produt name:");
            Details[i][1]=S.nextLine();
            System.out.print("Enter product price:");
            Details[i][2]=S.nextLine();
        }
        //sold items
        System.out.print("Enter total number of sales:");
        sn=S.nextInt();
        sold=new String[sn][3];
        cbased=new String[3][dn][sn];
        for (int i=0;i<sn;i++){
            System.out.print("Enter the category of product"+ i+1 +":");
            sold[i][0]=S.nextLine();
            System.out.print("Enter produt name:");
            sold[i][1]=S.nextLine();
            System.out.print("Enter total quantity sold:");
            sold[i][2]=S.nextLine();
        }
        //grandtotal
        for (int i=0;i<sn;i++){
            for (int j=0;j<dn;j++){
                if (sold[i][1]==Details[j][1]){
                    gtotal+=((Integer.parseInt(Details[j][2])*Integer.parseInt(sold[i][2])));
                }
            }
        }
        //cbased
        for (int i=0;i<sn;i++){

        }
        S.close();
    }
}
