import java.util.Scanner;

public class linearSearch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size: ");
        int n=sc.nextInt();
        int a[]=new int[n];
            
        System.out.println("enter "+n+" number");
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        System.out.println("Enter no. to be searched: ");
        int searchNo=sc.nextInt();
        boolean flag=false;
        int index=0;
        for (int i = 0; i < n; i++) {
            if(a[i]==searchNo){
                flag=true;
                index=i;
                break;
            }
        }
        if(flag){
            System.out.println("no.exist at index: "+index);
        }
        else{
            System.out.println("no. doesn't exist: ");
        }
    }
}
