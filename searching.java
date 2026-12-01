public class searching {
    public static void main(String args[]){
        int arr [] = {1,2,3,4,5};
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == 3){
                System.out.println("Element found at index: " + i);
                return;
            }
        }
        System.out.println("Element not found");
    }
}
