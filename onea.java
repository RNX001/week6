import java.util.Scanner;
public class onea
{
public static void main(String[] args){
    String a[]={"Arun","kkrishant","aruna","hari","shyam"};
    System.out.println("The five teachers are: ");
    for(int i=0;i<5;i++){
        System.out.println(a[i]);
    }
    System.out.println("The second index value is: "+ a[1]);
    Scanner sc = new Scanner(System.in);
    System.out.println("Type to replace");
    String b = sc.nextLine();
    a[3]=b;
    System.out.println("the final result is: ");
     for(int j=0;j<5;j++){
        System.out.println(a[j]);
        }
}
}