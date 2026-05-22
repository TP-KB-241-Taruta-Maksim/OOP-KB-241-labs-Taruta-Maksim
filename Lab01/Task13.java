import java.util.Arrays;

public class Task13 {

    public static int[] removeLocalMaxima(int[] array) {

        int count = 0;

        for (int i = 0; i < array.length; i++) {

            boolean isLocalMax = false;

            if (i == 0) {

                isLocalMax = array[i] > array[i + 1];

            } else if (i == array.length - 1) {

                isLocalMax = array[i] > array[i - 1];

            } else {

                isLocalMax = array[i] > array[i - 1]
                        && array[i] > array[i + 1];

            }

            if (!isLocalMax) {

                count++;

            }

        }

        int[] result = new int[count];

        int index = 0;

        for (int i = 0; i < array.length; i++) {

            boolean isLocalMax = false;

            if (i == 0) {

                isLocalMax = array[i] > array[i + 1];

            } else if (i == array.length - 1) {

                isLocalMax = array[i] > array[i - 1];

            } else {

                isLocalMax = array[i] > array[i - 1]
                        && array[i] > array[i + 1];

            }

            if (!isLocalMax) {

                result[index] = array[i];

                index++;

            }

        }

        return result;

    }

    public static void main(String[] args) {

        int[] numbers = {18, 1, 3, 6, 7, -5};

        int[] result = removeLocalMaxima(numbers);

        System.out.println(Arrays.toString(result));

    }

}