import java.util.*;
public class ArraysLibrary {
public static void printarray(int arr[]){
for(int i=0;i<arr.length;i++){
    System.out.println(arr[i]);
}
}

public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter the size of array");
int n = sc.nextInt();
int [] arr = new int[n];
for(int i=0;i<arr.length;i++){
    arr[i]=sc.nextInt();
}
System.out.println("Values are ");
Arrays.sort(arr);
int [] prr = Arrays.copyOf(arr, n);

printarray(arr);
prr[0]=2000;
Arrays.sort(prr);
System.out.println("Sorted prr values ");
printarray(prr);



















}   








}
