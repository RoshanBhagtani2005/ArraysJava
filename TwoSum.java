import java.util.*;
public class TwoSum {
public static void print(int arr[]){
for(int i=0;i<arr.length;i++){
    System.out.print(" "+arr[i]);
}
}   
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int arr []={1,4,45,6,10,8};
print(arr);
System.out.println(" ");
System.out.println("Enter the value of SUM");
int sum = sc.nextInt(); 
boolean twosum=false;
for(int i=0;i<arr.length;i++){
    for(int j=0;j<arr.length;j++){
        if(arr[i]+arr[j]==sum){
              twosum=true;
              System.out.println("At indexs are  "+i+" "+j);
        }
        
    }
}
if(twosum==true){
    System.out.println("Sum found");
}
else{
    System.out.println("Not found");
}

































}    














}
