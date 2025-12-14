/* PROGRAMMER:  Brynne Mittleider
 * CLASS: AP Computer Science
 * ASSIGNMENT: Instruction Cycle
 * 
 * CERTIFICATION: I certify that this work is my own and that
 *                none of it is the work of any other person.
 */

package mittleiderb.instructioncycle;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ProgramTester {
    public static void main(String[] args) throws FileNotFoundException {
        System.out.println("Initial Register Values\n" +
                            "=======================");
        
        
        File register = new File("registerInit.txt");
        Scanner reader = new Scanner(register);
        
        String freg = ""; //freg is first line of registers, a.k.a. register total (excluding PC)
        if (reader.hasNextLine()) {
            freg = reader.nextLine();
        }
        int total = Integer.valueOf(freg);
        Registers set = new Registers(total + 1);
        
        
        int lineCount = 0; //next loop sets each register to the each following line
        while (reader.hasNextLine()) {
            int reg = Integer.valueOf(reader.nextLine());
            set.setReg(lineCount, reg);
            lineCount++;
        }
        set.setReg(Integer.valueOf(freg), 0); //program counter is last register, set PC to 0
        set.printRegisters();
        
        System.out.println("\nPROGRAM START\n");
        
        File test = new File("testProgram.txt");
        Scanner input = new Scanner(test);
        
        Program code = new Program(set);
        
        while (input.hasNextLine()) {
            String idea = input.nextLine();
            code.addProgram(idea);
        }
        
        code.execute();
        
        System.out.println("PROGRAM END\n");
        System.out.println("Modified Register Values\n=======================");
        set.printRegisters();
        
        
       
    }
}
