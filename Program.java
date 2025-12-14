/* PROGRAMMER:  Brynne Mittleider
 * CLASS: AP Computer Science
 * ASSIGNMENT: Instruction Cycle
 * 
 * CERTIFICATION: I certify that this work is my own and that
 *                none of it is the work of any other person.
 */

package mittleiderb.instructioncycle;


public class Program {
    private Registers regs;
    private String[] codes;
    private String[] oldCodes;
    private int programTotal;
    
    public void Program() {
        oldCodes = new String[0];
        regs = new Registers(0);
    }
    
    public Program(Registers list) {
        oldCodes = new String[0];
        regs = list;
    }
    
    public void addProgram(String code) {
        codes = new String[regs.getPC() + 1];
        if (oldCodes.length != 0) {
            for (int i = 0; i < oldCodes.length; i++) {
                codes[i] = oldCodes[i];
            }
        }
        codes[codes.length - 1] = code;
        oldCodes = new String[codes.length];
        oldCodes = codes;
        regs.setPC(regs.getPC() + 1);
    }
    
    public void execute() {
        programTotal = regs.getPC();
        regs.setPC(0);
        for (int i = 0; i < programTotal; i++) {
            boolean check = true;
            for (int n = 0; n < codes[i].length(); n++) {
                if (codes[i].substring(n, n + 1).equals("1")) {
                    check = false;
                }
            }
            if (!check) {
                System.out.println("Instruction " + i + ": " + codes[i]);
                Instruction blah = new Instruction(codes[i]);
                System.out.println(blah.runInstruction(regs) + "\n");
                regs = blah.getNewRegisters();
            }
            regs.setPC(i + 1);
        }
    }
}
