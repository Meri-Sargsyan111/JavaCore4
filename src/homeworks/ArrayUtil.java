package homeworks;

public class ArrayUtil {
    //Задача1
        public static void main(String[] args) {  //Задача1
            int[] numbers = {1, 6, 3, 9, 15, 52, -3, 5, 8};

            for (int i = 0; i < numbers.length; i++) {
                System.out.print(numbers[i] + "  ");
            }
            System.out.println();

//Задача2
            System.out.println(numbers[0]);

//Задача3
            System.out.println(numbers[numbers.length - 1]);

//Задача4
            System.out.println(numbers.length);

//Задача5
            int min = numbers[0];

            for (int i = 1; i < numbers.length; i++) {
                if (numbers[i] < min) {
                    min = numbers[i];
                }
            }

            System.out.println(min);


//Задача6
            if (numbers.length <= 2) {
                System.out.println("can't print middle values");
            } else if (numbers.length % 2 != 0) {
                int midIndex = numbers.length / 2;
                System.out.println(numbers[midIndex]);
            } else {
                int mid1 = numbers.length / 2 - 1;
                int mid2 = numbers.length / 2;
                System.out.println(numbers[mid1] + " " + numbers[mid2]);

//Задача7
            }
            int countEven = 0;
            for (int n : numbers) {
                if (n % 2 == 0) {
                    countEven += 1;
                }
            }
            System.out.println("Count of even elements: " + countEven);

//Задача8
            int[] number = {1, 6, 3, 9, 15, 52, -3, 5, 8}; // Քո մասիվը
            int oddCount = 0; // Կենտերի քանակը

            for (int i = 0; i < numbers.length; i++) {
                if (numbers[i] % 2 != 0) { // Եթե թիվը կենտ է
                    oddCount++;
                }
            }

            System.out.println("The number of odd elements in the array is: " + oddCount);

//Задача9

            int[] newnumbers = {1, 6, 3, 9, 15, 52, -3, 5, 8};
            int sum = 0;
            for (int i = 0; i < numbers.length; i++) {
                sum += numbers[i];
            }

            System.out.println("The sum of the elements in the array is: " + sum);

            //Задача10
//        int[] newnumbers = {1, 6, 3, 9, 15, 52, -3, 5, 8};
//        int sum2 = 0;
//        for (int i = 0; i < newnumbers.length; i++) {
//            sum += newnumbers[i];
//        }

            System.out.println("The sum of the elements in the array is: " + sum);

            double average = (double) sum / newnumbers.length;
            System.out.println("The average of the elements in the array is: " + average);
        }
    }







