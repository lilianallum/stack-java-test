import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
        String[] stackArray = new String[3];
        int stackPointer = -1;
        String repeat = "y";
        while (repeat.equals("y")) {
            String choice = null;
            System.out.println("Would you like to Push or Pop?");
            Scanner scan = new Scanner(System.in);
            choice = scan.nextLine();
            if (choice.equalsIgnoreCase("Push")) {
                stackPointer++;
                if (stackPointer <= -1) {
                    stackPointer = 0;
                }
                stackArray = pushStack(stackArray, stackPointer);
            } else if (choice.equalsIgnoreCase("Pop")) {
                popStack(stackArray, stackPointer);
                stackPointer--;
            }
            if (stackPointer >= stackArray.length) {
                stackPointer--;
            }
            System.out.println("Would you like to do another one (y)?");
            repeat = scan.nextLine();
        }

    }

    static String[] pushStack(String[] stackArray, int stackPointer) {
        if (stackPointer < stackArray.length) {
            System.out.println("What would you like to push onto the stack?");
            Scanner scan = new Scanner(System.in);
            stackArray[stackPointer] = scan.nextLine();
        } else {
            System.out.println("Stack is full.");
        }
        return stackArray;
    }

    static void popStack(String[] stackArray, int stackPointer) {
        if (stackPointer >= 0) {
            System.out.println(stackArray[stackPointer]);
        } else {
            System.out.println("Stack is empty");
        }
    }
}

