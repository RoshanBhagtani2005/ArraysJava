import java.util.*;
public class ProductOfArray {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter the value of N");
int n = sc.nextInt();
int prod=1;
int arr[] = new int[n];
for(int i=0;i<arr.length;i++){
    arr[i]=sc.nextInt();
}
for(int i=0;i<arr.length;i++){
prod = prod*arr[i];


}
System.out.println(prod);
























}    









}
