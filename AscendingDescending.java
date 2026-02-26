import java.util.Scanner;

public class AscendingDescending {

    /**
     * TODO 4: Create a method that sorts 3 integers in ascending order.
     * Return an int[] of length 3 in ascending order.
     */
    public static int[] sort3Ascending(int a, int b, int c) {
        // simple swap-based sorting (clean for only 3 numbers)
    
        if (a > b) {
            int temp = a; a = b; b = temp;
        }
        if (a > c) {
            int temp = a; a = c; c = temp;
        }
        if (b > c) {
            int temp = b; b = c; c = temp;
        }
        return new int[] {a, b, c};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // TODO 1: Prompt user to enter three integers
        System.out.print("Enter three integers separated by spaces: ");

        // TODO 2: Read three integers
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        // TODO 3: Call sort3Ascending(a,b,c)
        int[] sorted = sort3Ascending(a, b, c);

        // TODO 5: Display ascending order
        System.out.println("Ascending: " + sorted[0] + " " + sorted[1] + " " + sorted[2]);

        // TODO 6: Display descending order
        System.out.println("Descending: " + sorted[2] + " " + sorted[1] + " " + sorted[0]);

        sc.close();
    }
}