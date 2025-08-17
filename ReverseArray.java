import java.util.*;
public class ReverseArray {
public static void print(int arr []){
    for(int i=0;i<arr.length;i++){
        System.out.println(arr[i]);
    }
}    
public static void swap(int a, int b,int temp){
    a=b;
    b=temp;
    temp=a;

}
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter the value of N for size of array");    
int arr []= {5,4,3,2,1};
int n =arr.length;
int i=0;
int j =n-1;
while(i<j){
    int temp;
    temp = arr[i];
    arr[i] = arr[j];
    arr[j]=temp;
    i++;
    j--;
}
System.out.println("Reversed array is " );
print(arr);








}



































}
