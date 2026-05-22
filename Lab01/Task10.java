public class Task10 {

    public static int max(int[] array) {

        int max = array[0];

        for (int i = 1; i < array.length; i++) {

            if (array[i] > max) {

                max = array[i];

            }

        }

        return max;

    }

    public static void main(String[] args) {

        int[] numbers = {3, 7, 2, 9, 5};

        System.out.println(max(numbers));

    }

}