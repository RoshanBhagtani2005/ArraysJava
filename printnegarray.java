import java.util.*;
public class printnegarray {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter the value of N ");
int n = sc.nextInt();
int arr [] = new int[n];
for(int i=0;i<arr.length;i++){
    arr[i]=sc.nextInt();
}
for(int i=0;i<arr.length;i++){
    
        System.out.println("Entered  values are "+arr[i]);
    

}
for(int i=0;i<arr.length;i++){
    if(arr[i]<0){
        System.out.println("Neg values are "+arr[i]);
    }

}




}
}
