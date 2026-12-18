import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ArrayList<Integer> notes = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 3; i++) {
            System.out.print("Note " + i + " : ");
            notes.add(sc.nextInt());
        }

        sc.close();

        System.out.println("Notes : " + notes);
    }
}