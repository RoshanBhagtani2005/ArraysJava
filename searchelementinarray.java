import java.util.*;
public class searchelementinarray {
public static void print(int [] arr){

for(int i=0;i<arr.length;i++){
    System.out.print(" "+arr[i]);
}
} 
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int [] arr = {2,4,6,8,10,12,14,16,18,20,22};
print(arr);
System.out.println("   "+arr.length);
System.out.println("Enter the number that you want to search  in array");
int target =sc.nextInt();
boolean flag = false;
for(int i=0;i<arr.length;i++){
    if(arr[i]==target){
       flag=true;
       System.out.println("Index is  "+i);
    }
else{
    flag=false;
}
}
if(flag==true){
    System.out.println("Target found");
}
else if(flag==false){
    System.out.println("Target not found");
}







































}































}
