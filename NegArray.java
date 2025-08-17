import java.util.*;
public class NegArray {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter the number of array to be created ");   
int n = sc.nextInt();
int [] arr = new int[n];
for(int i=0;i<arr.length;i++){
    arr[i]=sc.nextInt();
}
for(int i=0;i<arr.length;i++){
    arr[i]=-1*arr[i];
    System.out.println("Inserted values are "+arr[i]);
}









}









}
