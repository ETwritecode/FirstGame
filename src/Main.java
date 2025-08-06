
public class Main {
    public static void main(String[] args) {

        {

            System.out.println("How old are you?");

            String line = System.console().readLine();
            int age = Integer.parseInt(line);

            if (age < 11) {
                // if younger than 11 print you're a baby
                System.out.println("You're a baby!");
            } else if (age > 20) {
                // if older than 20 print you're old
                System.out.println("You're old.");
            } else if (age <= 13) {
                // if you are between 11 - 13 print you're cool
                // >= 11 OR <= 20
                System.out.println("You're cool.");
            } else {
                // if inbetween 14 - 20 print you're all right
                System.out.println("You're all right.");
            }
        }
    }
}