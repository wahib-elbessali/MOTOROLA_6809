package MOTO6809;

public class Instr {
    String mnemonic;
    int opcode;
    int bytes;
    int cycles;
    private InstructionExecutor executor;
    

    @FunctionalInterface
    interface InstructionExecutor {
        void execute(Cpu cpu, int operand);
    }
    

    public Instr(String mnemonic, int opcode, int bytes, int cycles, InstructionExecutor executor) {
        this.mnemonic=mnemonic;
        this.opcode = opcode;
        this.bytes = bytes;
        this.cycles = cycles;
        this.executor = executor;
    }
    

    public void execute(Cpu cpu, int operand) {
        executor.execute(cpu, operand);
        cpu.PC += this.bytes;
        
    }
    
    
    public String getMnemonic() {
        return mnemonic;
    }
}
