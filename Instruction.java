/* PROGRAMMER:  Brynne Mittleider
 * CLASS: AP Computer Science
 * ASSIGNMENT: Instruction Cycle
 * 
 * CERTIFICATION: I certify that this work is my own and that
 *                none of it is the work of any other person.
 */

package mittleiderb.instructioncycle;

public class Instruction {
    private String code;
    private int[] operation = new int[5];
        private int oper = 0;
        
    private int[] destination = new int[6];
        private int dest = 0;
        
    private int[] src1 = new int[6];
        private int firstR = 0;
        
    private int[] src2 = new int[6];
        private int secondR = 0;
        
    private int[] shiftAmount = new int[9];
        private int shift = 0;
    
    private Registers newRegisters;
    
    
    public void Instruction() {
        code = "00000000000000000000000000000000"; //set code
    }
    
    public Instruction(String cd) {
        boolean real = true;
        if (cd.length() != 32) { //right length
            real = false;
        }
        for (int i = 0; i < cd.length(); i++) { //right binary
            if ( !(cd.substring(i, i + 1).equals("0") || cd.substring(i, i + 1).equals("1")) ) {
                real = false;
            }
        }
        if (real) { //set code
            code = cd;
        } else {
            System.out.println("That is not an appropriate instruction."); //find some way to end this correctly
        }
    }
    
    public String runInstruction(Registers regs) {
        breakDown();
        int destiny;
        
        if (oper == 1) {
            int factor1 = regs.getReg(firstR);
            int factor2 = regs.getReg(secondR);
            destiny = factor1 + factor2;
            regs.setReg(dest, destiny);
            newRegisters = regs;
            return "R" + dest + " = R" + firstR + " + R" + secondR;
        }
        if (oper == 2) {
            int factor1 = regs.getReg(firstR);
            int factor2 = regs.getReg(secondR);
            destiny = factor1 - factor2;
            regs.setReg(dest, destiny);
            newRegisters = regs;
            return "R" + dest + " = R" + firstR + " - R" + secondR;
        }
        if (oper == 3) {
            int factor1 = regs.getReg(firstR);
            int factor2 = regs.getReg(secondR);
            destiny = factor1 * factor2;
            regs.setReg(dest, destiny);
            newRegisters = regs;
            return "R" + dest + " = R" + firstR + " * R" + secondR;
        }
        if (oper == 4) {
            int factor1 = regs.getReg(firstR);
            int factor2 = regs.getReg(secondR);
            destiny = factor1 / factor2;
            regs.setReg(dest, destiny);
            newRegisters = regs;
            return "R" + dest + " = R" + firstR + " / R" + secondR;
        }
        
        
        if (oper == 5) {
            int factor1 = Integer.valueOf(Integer.toBinaryString(regs.getReg(firstR)));
            for (int i = 0; i < shift; i++) {
                factor1 = factor1 * 10;
            }
            destiny = Integer.parseInt(String.valueOf(factor1),2);
            regs.setReg(dest, destiny);
            newRegisters = regs;
            return "R" + dest + " = R" + firstR + " << " + shift;
        }
        if (oper == 6) {
            int factor1 = Integer.valueOf(Integer.toBinaryString(regs.getReg(firstR)));
            for (int i = 0; i < shift; i++) {
                factor1 = factor1 / 10;
            }
            destiny = Integer.parseInt(String.valueOf(factor1),2);
            regs.setReg(dest, destiny);
            newRegisters = regs;
            return "R" + dest + " = R" + firstR + " >> " + shift;
        }
        if (oper == 7) {
            int factor1 = Integer.valueOf(Integer.toBinaryString(regs.getReg(firstR)));
            int factor2 = Integer.valueOf(Integer.toBinaryString(regs.getReg(secondR)));
            int[] arr1 = toArray(factor1);
            int[] arr2 = toArray(factor2);
            int[] arr3 = new int[6];
            for (int i = 0; i < 6; i++) {
                if (arr1[i] == arr2[i]) {
                    arr3[i] = 0;
                } else {
                    arr3[i] = 1;
                }
            }
            destiny = decimal(arr3);
            regs.setReg(dest, destiny);
            newRegisters = regs;
            return "R" + dest + " = R" + firstR + " XOR R" + secondR;
        }
        if (oper == 8) {
            regs.setReg(dest, shift);
            newRegisters = regs;
            return "LD R" + dest + " = " + shift;
        }
        if (oper == 9) {
            int factor1 = regs.getReg(firstR);
            int factor2 = regs.getReg(secondR);
            if (factor1 == factor2) {
                regs.setPC(shift);
            }
            newRegisters = regs;
            return "JMPEQ R" + firstR + " R" + secondR + " " + shift;
        }
        return "";
        
    }
    
    public Registers getNewRegisters() {
        return newRegisters;
    }
    
    
    
    private void breakDown() { //breaks code pieces (each in binary array) into decimal int version
        //set operation (oper)
        for (int i = 0; i < 5; i++) {
            operation[i] = Integer.valueOf(code.substring(i, i + 1));
        }
        oper = decimal(operation);
        //set destination (dest)
        for (int i = 0; i < 6; i++) {
            destination[i] = Integer.valueOf(code.substring(5 + i, 6 + i));
        }
        dest = decimal(destination);
        //set src1 (firstR)
        for (int i = 0; i < 6; i++) {
            src1[i] = Integer.valueOf(code.substring(11 + i, 12 + i));
        }
        firstR = decimal(src1);
        //set src2 (secondR)
        for (int i = 0; i < 6; i++) {
            src2[i] = Integer.valueOf(code.substring(17 + i, 18 + i));
        }
        secondR = decimal(src2);
        //set shiftAmount (shift)
        for (int i = 0; i < 9; i++) {
            shiftAmount[i] = Integer.valueOf(code.substring(23 + i, 24 + i));
        }
        shift = decimal(shiftAmount);
    }
    
    public void printCode() {
        System.out.println(code);
    }
    
    private int[] toArray (int num) { //converts binary int into binary array (only works on six digits)
            String number = String.valueOf(num);
            if (number.length() <  7 && number.length() > -1) {
                int[] arr = new int[6];
                for (int i = 0; i < number.length(); i++) {
                    arr[6 - number.length() + i] = Integer.valueOf(number.substring(i, i + 1));
                }
                for (int i = 0; i < 6 - number.length(); i++) {
                    arr[i] = 0;
                }
                return arr;
            } else {
                int[] arr = {0, 0, 0, 0, 0, 0};
                return arr;
            }
    }
    
    
    private int decimal(int[] arr) { //converts binary array into decimal int
        int num = 0;
        for (int i = arr.length - 1; i > -1; i--) {
            num = num + arr[i] * (int)Math.pow(2, arr.length - 1 - i);
        }
        return num;
    }
    
}
