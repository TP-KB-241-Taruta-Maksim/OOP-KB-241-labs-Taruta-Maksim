public class Task11 {

    public static int sum(int[] array) {

        if (array == null || array.length == 0) {

            return 0;

        }

        int sum = 0;

        for (int i = 0; i < array.length; i++) {

            if (array[i] % 2 == 0) {

                sum += array[i];

            }

        }

        return sum;

    }

    public static void main(String[] args) {

        int[] numbers = {1, 2, 3, 4, 5, 6};

        System.out.println(sum(numbers));

    }

}