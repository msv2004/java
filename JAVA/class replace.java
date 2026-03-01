import java.util.Scanner;

public class ReplaceWithSquare {
    public static void main(String[] args) {
        int size, i;
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Size: ");
        size = s.nextInt();

        int data1[] = new int[size];

        for (i = 0; i < size; i++) {
            System.out.print("Enter Element " + i + ": ");
            data1[i] = s.nextInt();
        }

        int data2[] = new int[size * 2];

        for (i = 0; i < size; i++) {
            data2[i * 2] = data1[i];
            data2[i * 2 + 1] = data1[i] * data1[i];
        }

        System.out.print("Updated array: ");
        for (i = 0; i < size * 2; i++) {
            System.out.print("[" + data2[i] + "] ");
        }

        s.close();
    }
}