import java.util.Scanner;
public class w2
{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
int a[]=new int[6];
System.out.println("Input 1d array");
for(int j=0;j<6;j++){
    System.out.print("Element [" +j+ "]");
    a[j]=sc.nextInt();
}
System.out.println("This is the 1D array: ");
for(int i=0;i<a.length;i++)
{
   System.out.println(a[i]); 
}
int b[][]=new int[2][4];
System.out.println("Enter the value of array");
    for(int n=0;n<2;n++){
        for(int m=0;m<4;m++){
        System.out.print("Element [" + n + "][" + m + "]: ");
        b[n][m] = sc.nextInt();
        
        }
    }
System.out.println("The output:");
     for (int k=0;k<2;k++) {
            for (int l=0;l<4;l++) {
                System.out.print(b[k][l] + " ");
            }
}
}
}