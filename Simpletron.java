import java.util.Scanner;

public class Simpletron {
    public static void main(String[] args) {
        System.out.print("\nWelcome to Simpletron\n\n");

    
        final int READ = 10;
        final int WRITE = 11;
        final int LOAD = 20;
        final int STORE = 21;
        final int ADD = 30;
        final int SUBTRACT = 31;
        final int DIVIDE = 32;
        final int MULTIPLY = 33;
        final int HALT = 43;

        int opCode = 0;
        int operand = 0;
        int instructionCounter = 0;
        int instructionRegister = 0;
        int accumulator = 0;

        int memory[] = new int[100];
        Scanner input = new Scanner(System.in);

     
        for (int i = 0; i < args.length; i++) {
            memory[i] = Integer.parseInt(args[i]);
        }

        boolean running = true;
        while (running && instructionCounter < args.length) {
            instructionRegister = memory[instructionCounter];
            opCode = instructionRegister / 100;
            operand = instructionRegister % 100;

            switch (opCode) {
                case READ:
                    System.out.print("Enter a number: ");
                    memory[operand] = input.nextInt();
                    break;

                case WRITE:
                    System.out.printf("\nValue entered is %d\n", memory[operand]);
                    break;

                case LOAD:
                    accumulator = memory[operand];
                    break;

                case STORE:
                    memory[operand] = accumulator;
                    break;

                case ADD:
                    accumulator += memory[operand];
                    break;

                case SUBTRACT:
                    accumulator -= memory[operand];
                    break;

                case MULTIPLY:
                    accumulator *= memory[operand];
                    break;

                case DIVIDE:
                    accumulator /= memory[operand];
                    break;

                case HALT:
                    running = false; // stop execution
                    break;

                default:
                    System.out.printf("\nInvalid input\n");
                    running = false;
                    break;
            }

            instructionCounter++;
        }

     
        System.out.printf(
            "\nREGISTERS:\naccumulator %d\ninstructionCounter %d\ninstructionRegister %d\noperationCode %d\noperand %d\n\nMEMORY:",
            accumulator, instructionCounter - 1, instructionRegister, opCode, operand);

    
        System.out.println();
        for (int j = 0; j < 10; j++) {
            System.out.printf("\t%d", j);
        }

        for (int k = 0; k < memory.length; k++) {
            if (k % 10 == 0) {
                System.out.printf("\n%d", k);
            }
            if (memory[k] == 0) {
                System.out.printf("\t0000");
            } else {
                System.out.printf("\t%d", memory[k]);
            }
        }

        System.out.printf("\n\nSimpletron execution is completed\n");
    }
}
