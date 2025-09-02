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

      
        String[] memory = new String[100];

        Scanner input = new Scanner(System.in);

        
        for (int i = 0; i < args.length; i++) {
            memory[i] = args[i];  // keep as String
        }

        boolean running = true;
        while (running && instructionCounter < args.length) {
           
            instructionRegister = Integer.parseInt(memory[instructionCounter]);
            opCode = instructionRegister / 100;
            operand = instructionRegister % 100;

            switch (opCode) {
                case READ: {
                    System.out.print("Enter a number: ");
                    int n = input.nextInt();
                    memory[operand] = String.valueOf(n);
                    break;
                }
                case WRITE: {
                    System.out.printf("\nValue entered is %s\n", memory[operand]);
                    break;
                }
                case LOAD: {
                    accumulator = Integer.parseInt(memory[operand]);
                    break;
                }
                case STORE: {
                    memory[operand] = String.valueOf(accumulator);
                    break;
                }
                case ADD: {
                    accumulator += Integer.parseInt(memory[operand]);
                    break;
                }
                case SUBTRACT: {
                    accumulator -= Integer.parseInt(memory[operand]);
                    break;
                }
                case MULTIPLY: {
                    accumulator *= Integer.parseInt(memory[operand]);
                    break;
                }
                case DIVIDE: {
                    accumulator /= Integer.parseInt(memory[operand]);
                    break;
                }
                case HALT: {
                    running = false;
                    break;
                }
                default: {
                    System.out.println("\nInvalid opcode encountered.");
                    running = false;
                    break;
                }
            }

            instructionCounter++;
        }

      
        System.out.printf(
            "\nREGISTERS:\naccumulator %d\ninstructionCounter %d\ninstructionRegister %d\noperationCode %d\noperand %d\n\nMEMORY:",
            accumulator, instructionCounter, instructionRegister, opCode, operand);

        System.out.println();

      
        for (int j = 0; j < 10; j++) {
            System.out.printf("\t%d", j);
        }

      
        for (int k = 0; k < memory.length; k++) {
            if (k % 10 == 0) {
                System.out.printf("\n%d", k);
            }
            if (memory[k] == null) {
                System.out.printf("\t0000");
            } else {
                System.out.printf("\t%s", memory[k]);
            }
        }

        System.out.println("\n\nSimpletron execution is completed");
    }
}
/*
The Anatomy of the Simpletron

It usually consists of:

* Memory

Typically an array of 100 integers (each storing one instruction or one data value).

Each cell can store a 4-digit signed integer (e.g., +1234 or -5678).


* Registers

Accumulator (ACC) → Stores results of calculations.

Instruction Counter (IC) → Keeps track of which memory cell is being executed.

Instruction Register (IR) → Holds the current instruction.

Operation Code (opcode) → First two digits of the instruction (what to do).

Operand → Last two digits (where in memory to apply the operation).


* Instruction Set (An instruction set is the collection of all the basic commands that a computer (or the Simpletron) can execute.)
Some common opcodes are:

10: READ → Input from user into memory.

11: WRITE → Output from memory.

20: LOAD → Load a value into accumulator.

21: STORE → Store accumulator into memory.

30: ADD → Add memory value to accumulator.

31: SUBTRACT.

32: DIVIDE.

33: MULTIPLY.

40: BRANCH → Jump to instruction.

41: BRANCHNEG → Jump if accumulator < 0.

42: BRANCHZERO → Jump if accumulator == 0.

43: HALT → Stop execution.

*/
