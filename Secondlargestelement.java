public class Secondlargestelement {
public static void print(int arr []){
    for(int i=0;i<arr.length;i++){
        System.out.println(arr[i]);
    }
}    
public static void main(String[] args) {
int arr [ ] = {5,4,3,2,10,8,10};
int max = arr[0];
int smax = arr[0];
for(int i=0;i<arr.length;i++){
    if(arr[i]>max){
        max=arr[i];
    }
}
for(int i=0;i<arr.length;i++){
if(arr[i]>smax && max!=arr[i]){
    smax=arr[i];
}


}
System.out.println(smax);









































}



























































}
