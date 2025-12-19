
public class w1
{
public static void main(String[] args){
int a[]={12,545,78,21,56,32,87,12,45,68,2,4,77,8};
int b=0;
for(int i=0;i<a.length;i++){
    b=b+a[i];
}
b=b/a.length;
System.out.println("The average is: "+b);
}
}