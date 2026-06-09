public class tosoo {
     
    public static void main(String[] args) {

        int[] arr = {1, 2, 1, 3, 4, 1, 5, 6, 1, 7};

        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] ==1) {
                count++;
            }
        }

        int[] result = new int[arr.length];
        int index = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 1) {
                result[index] = arr[i];
                index++;
            }
        }
        for (int i = 0; i < count; i++) {
            result[index] = 1;
            index++;
        }
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }

 
    }

