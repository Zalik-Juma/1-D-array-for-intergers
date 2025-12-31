/*
*Name:Zalik Barasa Juma
*Reg No: J77-10594-2024
*Description: Program for 1-D arrays integers
*/
public class Main {
    public static void main(String[] args) {
        // (a) Declare and initialize a 1D array
        int[] arr = {5, 10, 15, 20, 25};
        
        // (b) Using a for loop, print all the elements
        System.out.print("Array elements: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        
        // (c) Calculate and display the sum of all elements
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        System.out.println("Sum of all elements: " + sum);
    }
}