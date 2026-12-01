public class firstlastindex {
    public static void main(String[] args) {

        int arr[] = {4, 7, 2, 7, 9, 7, 1};

        int target = 7;

        int first = -1;
        int last = -1;

        for(int i = 0; i < arr.length; i++) {

            if(arr[i] == target) {

                if(first == -1) {
                    first = i;
                }

                last = i;
            }
        }

        System.out.println("First index = " + first);
        System.out.println("Last index = " + last);
    }
}
    

