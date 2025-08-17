import java.util.*;
public class MaxofArray {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter the value of N");
int n = sc.nextInt();
int arr [] = new int[n];
int max=arr[0];
for(int i =0 ; i<arr.length;i++){
    arr[i]=sc.nextInt();
}    
for(int i=0;i<arr.length;i++ ){
if(max<arr[i]){
max=arr[i];

}
System.out.println(max);


}








}











}
