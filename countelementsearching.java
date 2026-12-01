public class countelementsearching {
    public static void main(String args[]){
        int arr [] = {1,2,3,4,5,3,3,3,3,3,2,1,2,1,5,4};
        int target = 3;
        int count = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == target){
                count++;
            }
        }
        System.out.println(count);
    }
}