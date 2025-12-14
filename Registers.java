/* PROGRAMMER:  Brynne Mittleider
 * CLASS: AP Computer Science
 * ASSIGNMENT: Instruction Cycle
 * 
 * CERTIFICATION: I certify that this work is my own and that
 *                none of it is the work of any other person.
 */

package mittleiderb.instructioncycle;

public class Registers {
    //This class represents a set of CPU registers, or temporary storage devices
    
    public void ProgramCounter() {
        //this should keep track of the next instruction to be run
    }
    
    private int[] reg;
    private int PC; //register number (NOT VALUE)
    
    public void Registers() {
        reg = new int[32];
        for (int i = 0; i < 32; i++) {
            reg[i] = 0;
        }
        PC = 0;
    }
    
    public Registers(int num) {
        reg = new int[num];
        for (int i = 0; i < num; i++) {
            reg[i] = 0;
        }
        PC = reg.length - 1;
    }
    
    public int getReg(int num) {
        if (num < 11) {
            return reg[num];
        } else {
            return 0;
        }
    }
    
    public int getPC() {
        return reg[PC];
    }
    
    public void setPC(int value) {
        reg[PC] = value;
    }
    
    public void setReg(int num, int value) {
        reg[num] = value;
    }
    
    public void printRegisters() {
        for (int i = 0; i < reg.length - 1; i++) {
            System.out.println("R" + i + " = " + reg[i]);
        }
    }
    
}