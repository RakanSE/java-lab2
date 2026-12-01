import java.util.Scanner;
import java.util.Random;
import java.util.Arrays;
public class Main {
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

// Q1
        String word [] = {"Cat", "dog", "red", "is", "am"};

        int maxLen = word[0].length();

        for (int i = 1; i < word.length; i++){
            if (word[i].length()> maxLen){
                maxLen = word[i].length();
            }
        }

        System.out.println("The longest word: ");
        for (int i = 0; i < word.length; i++){
            if (word[i].length()==maxLen){
                System.out.println(word[i] + " ");
            }
        }
        System.out.println("======================================");



// Q2

        System.out.print("Enter the number: ");
        int num = in.nextInt();

        int arr1 [] = {1, 1, 1, 3, 3, 5};

        int tim = 0;

        for (int i = 0; i <= arr1.length-1; i++){
            if (arr1[i]== num){
                tim++;
            }
        }
        System.out.println(num + " Occurs " + tim + " Times");

         System.out.println("======================================");



// Q3

        int arr3 [] = {1, 4, 17, 7, 25, 3, 100};

        System.out.println("Original Array: " + Arrays.toString(arr3));

        System.out.print("Enter k: ");
        int k = in.nextInt();
        Arrays.sort(arr3);

        System.out.println(k + " largest elements of the said array are:");

        for (int i = arr3.length - 1; i >= arr3.length - k; i--){
            System.out.print(arr3[i] + " ");
        }
        System.out.println();

        System.out.println("======================================");


// Q4

        int arr4 [] = {5, 4, 3, 2, 1};

        System.out.println("Original Array: " + Arrays.toString(arr4));

        reverse(arr4);

        System.out.println("Reversed Array: " + Arrays.toString(arr4));

        System.out.println("======================================");

// Q5

        System.out.print("Enter the size of the array: ");
        int size = in.nextInt();

        int arr [] = new int[size];

        while (true){
            System.out.println("1. Accept elements of an array");
            System.out.println("2. Display elements of an array");
            System.out.println("3. Search the element within array");
            System.out.println("4. Sort the array");
            System.out.println("5. To Stop");
            System.out.print("Enter your choice: ");
            int choice = in.nextInt();

            if (choice == 5) {
                System.out.println("Bye!");
                break;
            }

            switch (choice) {
                case 1:
                    for (int i = 0; i < arr.length; i++) {
                        System.out.print("Enter element " + (i + 1) + ": ");
                        arr[i] = in.nextInt();
                    }
                    break;
                case 2:
                    System.out.println("Array: " + Arrays.toString(arr));
                    break;
                case 3:
                    System.out.print("Enter the element to search: ");
                    int search = in.nextInt();

                    boolean found = false;

                    for (int i = 0; i < arr.length; i++) {
                        if (arr[i] == search) {
                            System.out.println("Found at index " + i);
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("Element not found");
                    }
                    break;
                case 4:
                    Arrays.sort(arr);
                    System.out.println("Sorted Array: " + Arrays.toString(arr));
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }

        System.out.println("======================================");

// Q6


        System.out.print("Enter the minimum value of the range: ");
        int min = in.nextInt();

        System.out.print("Enter the maximum value of the range: ");
        int max = in.nextInt();

        System.out.print("Enter the number of random numbers to generate: ");
        int count = in.nextInt();

        System.out.println("Random numbers within the specified range:");

        for (int i = 0; i < count; i++) {
            System.out.print(randomNumber(min, max));
            if (i < count - 1) {
                System.out.print(" - ");
            }
        }
        System.out.println();

        System.out.println("======================================");

// Q7

        in.nextLine();
        System.out.print("Enter a password: ");
        String password = in.nextLine();

        int totalScore = checkLength(password) + checkSpecialCharacters(password) + checkUpperCaseLowerCase(password);

        if (totalScore >= 8) {
            System.out.println("Password is strong.");
        }
        else if (totalScore >= 5) {
            System.out.println("Password is moderately strong.");
        }
        else {
            System.out.println("Password is weak.");
        }

        System.out.println("======================================");

// Q8


        System.out.print("Enter the number of Fibonacci terms to generate: ");
        int n = in.nextInt();

        System.out.println("Fibonacci sequence with " + n + " terms:");
        fibonacci(n);

        System.out.println("======================================");
    }

    public static void reverse(int[] arr) {
        for (int i = 0; i < arr.length / 2; i++) {
            int temp = arr[i];

            arr[i] = arr[arr.length - 1 - i];

            arr[arr.length - 1 - i] = temp;
        }
    }

    public static int randomNumber(int min, int max) {

        Random rand = new Random();
        return rand.nextInt(max - min + 1) + min;
    }

    public static int checkLength(String password) {
        if (password.length() >= 8) {
            return 3;
        }
        else if (password.length() >= 6) {
            return 2;
        }
        else {
            return 0;
        }
    }

    public static int checkSpecialCharacters(String password) {
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);

            if (!Character.isLetter(c) && !Character.isDigit(c)) {
                return 2;
            }
        }
        return 0;
    }

    public static int checkUpperCaseLowerCase(String password) {

        boolean upper = false;
        boolean lower = false;

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);

            if (Character.isUpperCase(c)) {
                upper = true;
            }
            if (Character.isLowerCase(c)) {
                lower = true;
            }
        }
        if (upper && lower) {
            return 3;
        }
        return 0;
    }

    public static void fibonacci(int n) {

        int a = 0;
        int b = 1;

        for (int i = 0; i < n; i++) {

            System.out.print(a + " ");

            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
    }
}