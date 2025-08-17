import java.util.*;
public class Multiplyodd {
public static void print(int [] arr){
    for(int i=0;i<arr.length;i++){
        System.out.println(arr[i]);
    }
}
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Eneter the size of the array to be created");
int n = sc.nextInt();
int [] arr = new int [n];
for(int i=0;i<arr.length;i++){
    arr[i]=sc.nextInt();
}
print(arr);
System.out.println("Multipled and added values are");
for(int i =0;i<arr.length;i++){
if(i%2==0){
    arr[i]=10+arr[i];
}
else if(i%2!=0){
    arr[i]=2*arr[i];
}
}
print(arr);






}    














}
