package MOTO6809;

import java.util.ArrayList;

public class InstrArray {

    static Memory ram = GUI.ram;
    static String base = "";

    static Instr[] instructions = {
            
            new Instr("ADCA", 0x89, 2, 2, (cpuInstance, operand) -> {
                int result = cpuInstance.A + operand + cpuInstance.C;
                cpuInstance.A = result & 0xFF;
                cpuInstance.H = (((cpuInstance.A & 0x0F) + (operand & 0x0F) + cpuInstance.C) & 0x10) != 0 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.A ^ operand) & (cpuInstance.A ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result > 0xFF) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("ADCB", 0xC9, 2, 2, (cpuInstance, operand) -> {
                int result = cpuInstance.B + operand + cpuInstance.C;
                cpuInstance.B = result & 0xFF;
                cpuInstance.H = (((cpuInstance.B & 0x0F) + (operand & 0x0F) + cpuInstance.C) & 0x10) != 0 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.B ^ operand) & (cpuInstance.B ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result > 0xFF) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("ADDA", 0x8B, 2, 2, (cpuInstance, operand) -> {
                int result = cpuInstance.A + operand;
                cpuInstance.A = result & 0xFF;
                cpuInstance.H = (((cpuInstance.A & 0x0F) + (operand & 0x0F)) & 0x10) == 0x10 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.A ^ operand) & (cpuInstance.A ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result > 0xFF) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("ADDB", 0xCB, 2, 2, (cpuInstance, operand) -> {
                int result = cpuInstance.B + operand;
                cpuInstance.B = result & 0xFF;
                cpuInstance.H = (((cpuInstance.B & 0x0F) + (operand & 0x0F)) & 0x10) == 0x10 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.B ^ operand) & (cpuInstance.B ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result > 0xFF) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("ADDD", 0xC3, 3, 4, (cpuInstance, operand) -> {
                int dValue = (cpuInstance.A << 8) | cpuInstance.B;
                int result = dValue + operand;
                cpuInstance.setD(result);
                cpuInstance.C = (result > 0xFFFF) ? 1 : 0; 
                cpuInstance.V = ((dValue ^ operand) & (dValue ^ result) & 0x8000) != 0 ? 1 : 0; 
                cpuInstance.updateFlags(result, 16); 
            }),

            
            new Instr("ANDA", 0x84, 2, 2, (cpuInstance, operand) -> {
                cpuInstance.A &= operand;
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.A, 8);
            }),

            
            new Instr("ANDB", 0xC4, 2, 2, (cpuInstance, operand) -> {
                cpuInstance.B &= operand;
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.B, 8);
            }),

            
            new Instr("ANDCC", 0x1C, 2, 3, (cpuInstance, operand) -> {
                cpuInstance.H &= (operand >> 0) & 1;
                cpuInstance.N &= (operand >> 1) & 1;
                cpuInstance.Z &= (operand >> 2) & 1;
                cpuInstance.V &= (operand >> 3) & 1;
                cpuInstance.C &= (operand >> 4) & 1;
            }),
            
            new Instr("BITA", 0x85, 2, 2, (cpuInstance, operand) -> {
                int result = cpuInstance.A & operand;
                cpuInstance.V = 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("BITB", 0xC5, 2, 2, (cpuInstance, operand) -> {
                int result = cpuInstance.B & operand;
                cpuInstance.V = 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("CMPA", 0x81, 2, 2, (cpuInstance, operand) -> {
                int result = (cpuInstance.A - operand) & 0xFFFF;
                cpuInstance.updateFlags(result, 8);
                cpuInstance.C = (cpuInstance.A < operand) ? 1 : 0;
                cpuInstance.V = (((cpuInstance.A ^ operand) & 0x80) != 0 && ((cpuInstance.A ^ result) & 0x80) != 0) ? 1 : 0;
            }),

            
            new Instr("CMPB", 0x81, 2, 2, (cpuInstance, operand) -> {
                int result = (cpuInstance.B - operand) & 0xFFFF;
                cpuInstance.updateFlags(result, 8);
                cpuInstance.C = (cpuInstance.B < operand) ? 1 : 0;
                cpuInstance.V = (((cpuInstance.B ^ operand) & 0x80) != 0 && ((cpuInstance.B ^ result) & 0x80) != 0) ? 1 : 0;
            }),

            
            new Instr("CMPD", 0x1083, 4, 5, (cpuInstance, operand) -> {
                int result = (cpuInstance.getD() - operand) & 0xFFFF; 
                cpuInstance.updateFlags(result, 16); 
                cpuInstance.C = (cpuInstance.getD() < operand) ? 1 : 0; 
                cpuInstance.V = (((cpuInstance.getD() ^ operand) & 0x8000) != 0 && ((cpuInstance.getD() ^ result) & 0x8000) != 0) ? 1 : 0; 
            }),

            new Instr("CMPS", 0x118C, 4, 5, (cpuInstance, operand) -> {
                int result = (cpuInstance.S - operand) & 0xFFFF;
                cpuInstance.updateFlags(result, 16);
                cpuInstance.C = (cpuInstance.S < operand) ? 1 : 0;
                cpuInstance.V = (((cpuInstance.S ^ operand) & 0x8000) != 0 && ((cpuInstance.S ^ result) & 0x8000) != 0) ? 1 : 0;
            }),

            new Instr("CMPU", 0x1183, 4, 5, (cpuInstance, operand) -> {
                int result = (cpuInstance.U - operand) & 0xFFFF;
                cpuInstance.updateFlags(result, 16);
                cpuInstance.C = (Integer.compareUnsigned(cpuInstance.U, operand) < 0) ? 1 : 0; 
                cpuInstance.V = 0; 
            }),

            new Instr("CMPX", 0x8C, 3, 4, (cpuInstance, operand) -> {
                int result = (cpuInstance.X - operand) & 0xFFFF;
                cpuInstance.updateFlags(result, 16);
                cpuInstance.C = (cpuInstance.X < operand) ? 1 : 0;
                cpuInstance.V = (((cpuInstance.X ^ operand) & 0x8000) != 0 && ((cpuInstance.X ^ result) & 0x8000) != 0) ? 1 : 0;
            }),

            new Instr("CMPY", 0x108C, 4, 5, (cpuInstance, operand) -> {
                int result = (cpuInstance.Y - operand) & 0xFFFF;
                cpuInstance.updateFlags(result, 16);
                cpuInstance.C = (cpuInstance.Y < operand) ? 1 : 0;
                cpuInstance.V = (((cpuInstance.Y ^ operand) & 0x8000) != 0 && ((cpuInstance.Y ^ result) & 0x8000) != 0) ? 1 : 0;
            }),

            
            new Instr("CWAI", 0x3C, 2, 4, (cpuInstance, operand) -> {
                System.out.println("CPU halted (CWAI).");
            }),
            
            new Instr("EORA", 0x88, 2, 2, (cpuInstance, operand) -> {
                cpuInstance.A ^= operand;
                cpuInstance.updateFlags(cpuInstance.A, 8);
                cpuInstance.V = 0;
            }),

            new Instr("EORB", 0xC8, 2, 2, (cpuInstance, operand) -> {
                cpuInstance.B ^= operand;
                cpuInstance.updateFlags(cpuInstance.B, 8);
                cpuInstance.V = 0;
            }),
            
            new Instr("LDA", 0x86, 2, 2, (cpuInstance, operand) -> {
                cpuInstance.A = operand & 0xFF; 
                cpuInstance.updateFlags(cpuInstance.A, 8);
                cpuInstance.V = 0;
            }),

            new Instr("LDB", 0xC6, 2, 2, (cpuInstance, operand) -> {
                cpuInstance.B = operand & 0xFF; 
                cpuInstance.updateFlags(cpuInstance.B, 8);
                cpuInstance.V = 0;
            }),

            new Instr("LDD", 0xCC, 3, 3, (cpuInstance, operand) -> {
                cpuInstance.setD(operand & 0xFFFF); 
                cpuInstance.updateFlags(cpuInstance.getD(), 16);
                cpuInstance.V = 0;
            }),

            new Instr("LDS", 0x10CE, 4, 4, (cpuInstance, operand) -> {
                cpuInstance.S = operand & 0xFFFF; 
                cpuInstance.updateFlags(cpuInstance.S, 16);
                cpuInstance.V = 0;
            }),

            new Instr("LDU", 0xCE, 3, 3, (cpuInstance, operand) -> {
                cpuInstance.U = operand & 0xFFFF; 
                cpuInstance.updateFlags(cpuInstance.U, 16);
                cpuInstance.V = 0;
            }),

            new Instr("LDX", 0x8E, 3, 3, (cpuInstance, operand) -> {
                cpuInstance.X = operand & 0xFFFF; 
                cpuInstance.updateFlags(cpuInstance.X, 16);
                cpuInstance.V = 0;
            }),

            new Instr("LDY", 0x108E, 4, 4, (cpuInstance, operand) -> {
                cpuInstance.Y = operand & 0xFFFF; 
                cpuInstance.updateFlags(cpuInstance.Y, 16);
                cpuInstance.V = 0;
            }),

            new Instr("ORA", 0x8A, 2, 2, (cpuInstance, operand) -> {
                cpuInstance.A |= operand;
                cpuInstance.updateFlags(cpuInstance.A, 8);
                cpuInstance.V = 0;
            }),

            new Instr("ORB", 0xCA, 2, 2, (cpuInstance, operand) -> {
                cpuInstance.B |= operand;
                cpuInstance.updateFlags(cpuInstance.B, 8);
                cpuInstance.V = 0;
            }),

            new Instr("ORCC", 0x1A, 2, 3, (cpuInstance, operand) -> {
                cpuInstance.C |= (operand >> 4) & 1;
                cpuInstance.V |= (operand >> 3) & 1;
                cpuInstance.N |= (operand >> 2) & 1;
                cpuInstance.Z |= (operand >> 1) & 1;
                cpuInstance.H |= (operand >> 0) & 1;
            }),
            
            new Instr("PSHS", 0x34, 2, 5, (cpuInstance, operand) -> {
                if ((operand & 0x80) != 0) { 
                    cpuInstance.S--;
                    ram.updateMemory(cpuInstance.S, Integer.toHexString(cpuInstance.PC & 0xFF)); 
                    cpuInstance.S--;
                    ram.updateMemory(cpuInstance.S, Integer.toHexString((cpuInstance.PC >> 8) & 0xFF)); 
                }
                if ((operand & 0x40) != 0) { 
                    cpuInstance.S--;
                    ram.updateMemory(cpuInstance.S, Integer.toHexString(cpuInstance.U & 0xFF)); 
                    cpuInstance.S--;
                    ram.updateMemory(cpuInstance.S, Integer.toHexString((cpuInstance.U >> 8) & 0xFF)); 
                }
                if ((operand & 0x20) != 0) { 
                    cpuInstance.S--;
                    ram.updateMemory(cpuInstance.S, Integer.toHexString(cpuInstance.Y & 0xFF)); 
                    cpuInstance.S--;
                    ram.updateMemory(cpuInstance.S, Integer.toHexString((cpuInstance.Y >> 8) & 0xFF)); 
                }
                if ((operand & 0x10) != 0) { 
                    cpuInstance.S--;
                    ram.updateMemory(cpuInstance.S, Integer.toHexString(cpuInstance.X & 0xFF)); 
                    cpuInstance.S--;
                    ram.updateMemory(cpuInstance.S, Integer.toHexString((cpuInstance.X >> 8) & 0xFF)); 
                }
                if ((operand & 0x08) != 0) { 
                    cpuInstance.S--;
                    ram.updateMemory(cpuInstance.S, Integer.toHexString(cpuInstance.DP & 0xFF)); 
                }
                if ((operand & 0x04) != 0) { 
                    cpuInstance.S--;
                    ram.updateMemory(cpuInstance.S, Integer.toHexString(cpuInstance.B & 0xFF)); 
                }
                if ((operand & 0x02) != 0) { 
                    cpuInstance.S--;
                    ram.updateMemory(cpuInstance.S, Integer.toHexString(cpuInstance.A & 0xFF)); 
                }
                if ((operand & 0x01) != 0) { 
                    cpuInstance.S--;
                    ram.updateMemory(cpuInstance.S, Integer.toHexString(cpuInstance.getCCR() & 0xFF)); 
                }
            }),

            new Instr("PSHU", 0x36, 2, 5, (cpuInstance, operand) -> {
                if ((operand & 0x80) != 0) { 
                    cpuInstance.U--;
                    ram.updateMemory(cpuInstance.U, Integer.toHexString(cpuInstance.PC & 0xFF)); 
                    cpuInstance.U--;
                    ram.updateMemory(cpuInstance.U, Integer.toHexString((cpuInstance.PC >> 8) & 0xFF)); 
                }
                if ((operand & 0x40) != 0) { 
                    cpuInstance.U--;
                    ram.updateMemory(cpuInstance.U, Integer.toHexString(cpuInstance.S & 0xFF)); 
                    cpuInstance.U--;
                    ram.updateMemory(cpuInstance.U, Integer.toHexString((cpuInstance.S >> 8) & 0xFF)); 
                }
                if ((operand & 0x20) != 0) { 
                    cpuInstance.U--;
                    ram.updateMemory(cpuInstance.U, Integer.toHexString(cpuInstance.Y & 0xFF)); 
                    cpuInstance.U--;
                    ram.updateMemory(cpuInstance.U, Integer.toHexString((cpuInstance.Y >> 8) & 0xFF)); 
                }
                if ((operand & 0x10) != 0) { 
                    cpuInstance.U--;
                    ram.updateMemory(cpuInstance.U, Integer.toHexString(cpuInstance.X & 0xFF)); 
                    cpuInstance.U--;
                    ram.updateMemory(cpuInstance.U, Integer.toHexString((cpuInstance.X >> 8) & 0xFF)); 
                }
                if ((operand & 0x08) != 0) { 
                    cpuInstance.U--;
                    ram.updateMemory(cpuInstance.U, Integer.toHexString(cpuInstance.DP & 0xFF)); 
                }
                if ((operand & 0x04) != 0) { 
                    cpuInstance.U--;
                    ram.updateMemory(cpuInstance.U, Integer.toHexString(cpuInstance.B & 0xFF)); 
                }
                if ((operand & 0x02) != 0) { 
                    cpuInstance.U--;
                    ram.updateMemory(cpuInstance.U, Integer.toHexString(cpuInstance.A & 0xFF)); 
                }
                if ((operand & 0x01) != 0) { 
                    cpuInstance.U--;
                    ram.updateMemory(cpuInstance.U, Integer.toHexString(cpuInstance.getCCR() & 0xFF)); 
                }
            }),

            new Instr("PULS", 0x3C, 2, 5, (cpuInstance, operand) -> {
                if ((operand & 0x01) != 0) { 
                    cpuInstance.setCCR(Integer.parseInt(ram.getValueFromMemory(cpuInstance.S), 16)); 
                    cpuInstance.S++; 
                }
                if ((operand & 0x02) != 0) { 
                    cpuInstance.A = Integer.parseInt(ram.getValueFromMemory(cpuInstance.S), 16); 
                    cpuInstance.S++; 
                }
                if ((operand & 0x04) != 0) { 
                    cpuInstance.B = Integer.parseInt(ram.getValueFromMemory(cpuInstance.S), 16); 
                    cpuInstance.S++; 
                }
                if ((operand & 0x08) != 0) { 
                    cpuInstance.DP = Integer.parseInt(ram.getValueFromMemory(cpuInstance.S), 16); 
                    cpuInstance.S++; 
                }
                if ((operand & 0x10) != 0) { 
                    cpuInstance.X = Integer.parseInt(ram.getValueFromMemory(cpuInstance.S), 16); 
                    cpuInstance.S++;
                    cpuInstance.X |= (Integer.parseInt(ram.getValueFromMemory(cpuInstance.S), 16) << 8); 
                    cpuInstance.S++;
                }
                if ((operand & 0x20) != 0) { 
                    cpuInstance.Y = Integer.parseInt(ram.getValueFromMemory(cpuInstance.S), 16); 
                    cpuInstance.S++;
                    cpuInstance.Y |= (Integer.parseInt(ram.getValueFromMemory(cpuInstance.S), 16) << 8); 
                    cpuInstance.S++;
                }
                if ((operand & 0x40) != 0) { 
                    cpuInstance.S = Integer.parseInt(ram.getValueFromMemory(cpuInstance.S), 16); 
                    cpuInstance.S++;
                    cpuInstance.S |= (Integer.parseInt(ram.getValueFromMemory(cpuInstance.S), 16) << 8); 
                    cpuInstance.S++;
                }
                if ((operand & 0x80) != 0) { 
                    cpuInstance.PC = Integer.parseInt(ram.getValueFromMemory(cpuInstance.S), 16); 
                    cpuInstance.S++;
                    cpuInstance.PC |= (Integer.parseInt(ram.getValueFromMemory(cpuInstance.S), 16) << 8); 
                    cpuInstance.S++;
                }
            }),

            new Instr("PULU", 0x3D, 2, 5, (cpuInstance, operand) -> {
                if ((operand & 0x01) != 0) { 
                    cpuInstance.setCCR(Integer.parseInt(ram.getValueFromMemory(cpuInstance.U), 16)); 
                    cpuInstance.U++; 
                }
                if ((operand & 0x02) != 0) { 
                    cpuInstance.A = Integer.parseInt(ram.getValueFromMemory(cpuInstance.U), 16); 
                    cpuInstance.U++; 
                }
                if ((operand & 0x04) != 0) { 
                    cpuInstance.B = Integer.parseInt(ram.getValueFromMemory(cpuInstance.U), 16); 
                    cpuInstance.U++; 
                }
                if ((operand & 0x08) != 0) { 
                    cpuInstance.DP = Integer.parseInt(ram.getValueFromMemory(cpuInstance.U), 16); 
                    cpuInstance.U++; 
                }
                if ((operand & 0x10) != 0) { 
                    cpuInstance.X = Integer.parseInt(ram.getValueFromMemory(cpuInstance.U), 16); 
                    cpuInstance.U++;
                    cpuInstance.X |= (Integer.parseInt(ram.getValueFromMemory(cpuInstance.U), 16) << 8); 
                    cpuInstance.U++;
                }
                if ((operand & 0x20) != 0) { 
                    cpuInstance.Y = Integer.parseInt(ram.getValueFromMemory(cpuInstance.U), 16); 
                    cpuInstance.U++;
                    cpuInstance.Y |= (Integer.parseInt(ram.getValueFromMemory(cpuInstance.U), 16) << 8); 
                    cpuInstance.U++;
                }
                if ((operand & 0x40) != 0) { 
                    cpuInstance.S = Integer.parseInt(ram.getValueFromMemory(cpuInstance.U), 16); 
                    cpuInstance.U++;
                    cpuInstance.S |= (Integer.parseInt(ram.getValueFromMemory(cpuInstance.U), 16) << 8); 
                    cpuInstance.U++;
                }
                if ((operand & 0x80) != 0) { 
                    cpuInstance.PC = Integer.parseInt(ram.getValueFromMemory(cpuInstance.U), 16); 
                    cpuInstance.U++;
                    cpuInstance.PC |= (Integer.parseInt(ram.getValueFromMemory(cpuInstance.U), 16) << 8); 
                    cpuInstance.U++;
                }
            }),

            
            new Instr("SBCA", 0x82, 2, 2, (cpuInstance, operand) -> {
                int result = cpuInstance.A - operand - cpuInstance.C;
                cpuInstance.A = result & 0xFF;
                cpuInstance.H = (((cpuInstance.A & 0x0F) - (operand & 0x0F) - cpuInstance.C) & 0x10) != 0 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.A ^ operand) & (cpuInstance.A ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result < 0) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            new Instr("SBCB", 0xC2, 2, 2, (cpuInstance, operand) -> {
                int result = cpuInstance.B - operand - cpuInstance.C;
                cpuInstance.B = result & 0xFF;
                cpuInstance.H = (((cpuInstance.B & 0x0F) - (operand & 0x0F) - cpuInstance.C) & 0x10) != 0 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.B ^ operand) & (cpuInstance.B ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result < 0) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            new Instr("SUBA", 0x80, 2, 2, (cpuInstance, operand) -> {
                int result = cpuInstance.A - operand;
                cpuInstance.A = result & 0xFF;
                cpuInstance.H = (((cpuInstance.A & 0x0F) - (operand & 0x0F)) & 0x10) != 0 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.A ^ operand) & (cpuInstance.A ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result < 0) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            new Instr("SUBB", 0xC0, 2, 2, (cpuInstance, operand) -> {
                int result = cpuInstance.B - operand;
                cpuInstance.B = result & 0xFF;
                cpuInstance.H = (((cpuInstance.B & 0x0F) - (operand & 0x0F)) & 0x10) != 0 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.B ^ operand) & (cpuInstance.B ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result < 0) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            new Instr("SUBD", 0x83, 3, 4, (cpuInstance, operand) -> {
                int result = cpuInstance.getD() - operand;
                cpuInstance.setD(result & 0xFFFF);
                cpuInstance.V = ((cpuInstance.getD() ^ operand) & (cpuInstance.getD() ^ result) & 0x8000) != 0 ? 1 : 0;
                cpuInstance.C = (result < 0) ? 1 : 0;
                cpuInstance.updateFlags(result, 16);
            }),
            new Instr("TFR", 0x1F, 2, 6, (cpuInstance, operand) -> {
                int sourceReg = (operand >> 4) & 0x0F; 
                int destReg = operand & 0x0F;         

                int sourceValue = cpuInstance.getRegisterValue(sourceReg);
                cpuInstance.setRegisterValue(destReg, sourceValue);
            }),

            new Instr("EXG", 0x1E, 2, 8, (cpuInstance, operand) -> {
                int sourceReg = (operand >> 4) & 0x0F; 
                int destReg = operand & 0x0F;         

                int sourceValue = cpuInstance.getRegisterValue(sourceReg);
                int destValue = cpuInstance.getRegisterValue(destReg);

                cpuInstance.setRegisterValue(sourceReg, destValue);
                cpuInstance.setRegisterValue(destReg, sourceValue);
            }),
    };

    static Instr[] inherent = {

            
            new Instr("ABX", 0x3A, 1, 3, (cpuInstance, operand) -> {
                int result = cpuInstance.X + cpuInstance.B;
                cpuInstance.X = result & 0xFFFF; 
            }),
            
            new Instr("ASLA", 0x48, 1, 2, (cpuInstance, operand) -> {
            	int originalA = cpuInstance.A;
                cpuInstance.C = (cpuInstance.A >> 7) & 1;
                cpuInstance.A = (cpuInstance.A << 1) & 0xFF;
                cpuInstance.V = ((originalA ^ cpuInstance.A) >> 7) & 1;
                cpuInstance.H = 0;
                cpuInstance.updateFlags(cpuInstance.A, 8);
            }),

            
            new Instr("ASLB", 0x58, 1, 2, (cpuInstance, operand) -> {
            	int originalB = cpuInstance.B;
                cpuInstance.C = (cpuInstance.B >> 7) & 1;
                cpuInstance.B = (cpuInstance.B << 1) & 0xFF;
                cpuInstance.V = ((originalB ^ cpuInstance.A) >> 7) & 1;
                cpuInstance.H = 0; 
                cpuInstance.updateFlags(cpuInstance.B, 8);
            }),

            
            new Instr("ASRA", 0x47, 1, 2, (cpuInstance, operand) -> {
                int ptFort = (cpuInstance.A & 0x80); 
                int result = (cpuInstance.A >> 1) | ptFort;
                cpuInstance.C = (cpuInstance.A & 0x01); 
                cpuInstance.A = result & 0xFF;
                cpuInstance.H = 0; 
                cpuInstance.updateFlags(cpuInstance.A, 8);
            }),

            
            new Instr("ASRB", 0x57, 1, 2, (cpuInstance, operand) -> {
                int ptFort = (cpuInstance.B & 0x80); 
                int result = (cpuInstance.B >> 1) | ptFort;
                cpuInstance.C = (cpuInstance.B & 0x01); 
                cpuInstance.B = result & 0xFF;
                cpuInstance.H = 0; 
                cpuInstance.updateFlags(cpuInstance.B, 8);
            }),

            
            new Instr("CLRA", 0x4F, 1, 2, (cpuInstance, operand) -> {
                cpuInstance.A = 0;
                cpuInstance.C = 0;
                cpuInstance.H = 0;
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.A, 8);
            }),

            
            new Instr("CLRB", 0x5F, 1, 2, (cpuInstance, operand) -> {
                cpuInstance.B = 0;
                cpuInstance.C = 0;
                cpuInstance.H = 0;
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.B, 8);
            }),

            
            new Instr("COMA", 0x43, 1, 2, (cpuInstance, operand) -> {
                cpuInstance.A = ~cpuInstance.A & 0xFF;
                cpuInstance.C = 1;
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.A, 8);
            }),

            
            new Instr("COMB", 0x52, 1, 2, (cpuInstance, operand) -> {
                cpuInstance.B = ~cpuInstance.B & 0xFF;
                cpuInstance.C = 1;
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.B, 8);
            }),

            
            /*new Instr("DAA", 0x19, 1, 2, (cpuInstance, operand) -> {
                
                if ((cpuInstance.A & 0x0F) > 9 || cpuInstance.C == 1) {
                    cpuInstance.A += 0x06;
                }
                if ((cpuInstance.A & 0xF0) > 0x90) {
                    cpuInstance.A += 0x60;
                }
                cpuInstance.updateFlags(cpuInstance.A, 8);
            }),*/

            
            new Instr("DECA", 0x4A, 1, 2, (cpuInstance, operand) -> {
            	int originalA = cpuInstance.A;
            	int result = cpuInstance.A;
                cpuInstance.A = (cpuInstance.A - 1) & 0xFF;
                cpuInstance.V = ((originalA ^ 0x00) & (originalA ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.updateFlags(cpuInstance.A, 8);
            }),

            
            new Instr("DECB", 0x5A, 1, 2, (cpuInstance, operand) -> {
            	int originalB = cpuInstance.B;
            	int result = cpuInstance.B;
                cpuInstance.B = (cpuInstance.B - 1) & 0xFF;
                cpuInstance.V = ((originalB ^ 0x00) & (originalB ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.updateFlags(cpuInstance.A, 8);
            }),

            
            new Instr("INCA", 0x4C, 1, 2, (cpuInstance, operand) -> {
            	int originalA = cpuInstance.A;
                cpuInstance.A = (cpuInstance.A + 1) & 0xFF;
                int result = cpuInstance.A;
                cpuInstance.updateFlags(result, 8);
                cpuInstance.V = ((originalA ^ 0x00) & (originalA ^ result) & 0x80) != 0 ? 1 : 0;
            }),

            
            new Instr("INCB", 0x5C, 1, 2, (cpuInstance, operand) -> {
            	int originalB = cpuInstance.B;
                cpuInstance.B = (cpuInstance.B + 1) & 0xFF;
                int result = cpuInstance.B;
                cpuInstance.updateFlags(result, 8);
                cpuInstance.V = ((originalB ^ 0x00) & (originalB ^ result) & 0x80) != 0 ? 1 : 0;
            }),

            
            new Instr("LSLA", 0x48, 1, 2, (cpuInstance, operand) -> {
                cpuInstance.C = (cpuInstance.A >> 7) & 1; 
                cpuInstance.A = (cpuInstance.A << 1) & 0xFF; 
                cpuInstance.updateFlags(cpuInstance.A, 8); 
                cpuInstance.V = 0;
            }),

            new Instr("LSLB", 0x58, 1, 2, (cpuInstance, operand) -> {
                cpuInstance.C = (cpuInstance.B >> 7) & 1; 
                cpuInstance.B = (cpuInstance.B << 1) & 0xFF; 
                cpuInstance.updateFlags(cpuInstance.B, 8); 
                cpuInstance.V = 0;
            }),

            new Instr("LSRA", 0x44, 1, 2, (cpuInstance, operand) -> {
                int originalA = cpuInstance.A; 
                int result = originalA >> 1; 
                cpuInstance.A = result & 0xFF; 
                cpuInstance.C = (originalA & 0x01) != 0 ? 1 : 0; 
                cpuInstance.V = ((originalA ^ result) & 0x80) != 0 ? 1 : 0; 
                cpuInstance.updateFlags(result, 8); 
            }),

            new Instr("LSRB", 0x54, 1, 2, (cpuInstance, operand) -> {
                int originalB = cpuInstance.B; 
                int result = originalB >> 1; 
                cpuInstance.B = result & 0xFF; 
                cpuInstance.C = (originalB & 0x01) != 0 ? 1 : 0; 
                cpuInstance.V = ((originalB ^ result) & 0x80) != 0 ? 1 : 0; 
                cpuInstance.updateFlags(result, 8); 
            }),
            
            new Instr("NEGA", 0x40, 1, 2, (cpuInstance, operand) -> {
                int originalA = cpuInstance.A; 
                int result = (~originalA + 1) & 0xFF; 
                cpuInstance.A = result; 
                cpuInstance.C = (result == 0) ? 0 : 1; 
                cpuInstance.V = (originalA == 0x80) ? 1 : 0; 
                cpuInstance.updateFlags(cpuInstance.A, 8); 
            }),

            new Instr("NEGB", 0x50, 1, 2, (cpuInstance, operand) -> {
                int originalB = cpuInstance.B; 
                int result = (~originalB + 1) & 0xFF; 
                cpuInstance.B = result; 
                cpuInstance.C = (result == 0) ? 0 : 1; 
                cpuInstance.V = (originalB == 0x80) ? 1 : 0; 
                cpuInstance.updateFlags(cpuInstance.B, 8); 
            }),
            
            new Instr("ROLA", 0x49, 1, 2, (cpuInstance, operand) -> {
                int originalA = cpuInstance.A; 
                int result = (originalA << 1) | (cpuInstance.C & 0x01); 
                cpuInstance.A = result & 0xFF; 
                cpuInstance.C = (result & 0x80) != 0 ? 1 : 0; 
                cpuInstance.V = ((originalA & 0x80) != 0 && (result & 0x80) == 0) ? 1 : 0; 
                cpuInstance.updateFlags(cpuInstance.A, 8); 
            }),

            new Instr("ROLB", 0x59, 1, 2, (cpuInstance, operand) -> {
                int originalB = cpuInstance.B; 
                int result = (originalB << 1) | (cpuInstance.C & 0x01); 
                cpuInstance.B = result & 0xFF; 
                cpuInstance.C = (result & 0x80) != 0 ? 1 : 0; 
                cpuInstance.V = ((originalB & 0x80) != 0 && (result & 0x80) == 0) ? 1 : 0; 
                cpuInstance.updateFlags(cpuInstance.B, 8); 
            }),
            
            new Instr("RORA", 0x46, 1, 2, (cpuInstance, operand) -> {
                int result = (cpuInstance.A >> 1) | ((cpuInstance.C & 0x01) << 7);
                cpuInstance.A = result & 0xFF;
                cpuInstance.C = (cpuInstance.A & 0x01) != 0 ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("RORB", 0x56, 1, 2, (cpuInstance, operand) -> {
                int result = (cpuInstance.B >> 1) | ((cpuInstance.C & 0x01) << 7);
                cpuInstance.B = result & 0xFF;
                cpuInstance.C = (cpuInstance.B & 0x01) != 0 ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            new Instr("END", 0xD3, 1, 1, (cpuInstance, operand) -> {
                return;
            }),
            
            new Instr("SWI", 0xD3, 1, 1, (cpuInstance, operand) -> {
                return;
            }),
    };

    static Instr[] direct = {

            
            new Instr("ADCA", 0x99, 2, 4, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.A + operand + cpuInstance.C;
                cpuInstance.A = result & 0xFF;
                cpuInstance.H = (((cpuInstance.A & 0x0F) + (operand & 0x0F) + cpuInstance.C) & 0x10) != 0 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.A ^ operand) & (cpuInstance.A ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result > 0xFF) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("ADCB", 0xD9, 2, 4, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.B + operand + cpuInstance.C;
                cpuInstance.B = result & 0xFF;
                cpuInstance.H = (((cpuInstance.B & 0x0F) + (operand & 0x0F) + cpuInstance.C) & 0x10) != 0 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.B ^ operand) & (cpuInstance.B ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result > 0xFF) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("ADDA", 0x9B, 2, 4, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.A + operand;
                cpuInstance.A = result & 0xFF;
                cpuInstance.H = (((cpuInstance.A & 0x0F) + (operand & 0x0F)) & 0x10) == 0x10 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.A ^ operand) & (cpuInstance.A ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result > 0xFF) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("ADDB", 0xDB, 2, 4, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.B + operand;
                cpuInstance.B = result & 0xFF;
                cpuInstance.H = (((cpuInstance.B & 0x0F) + (operand & 0x0F)) & 0x10) == 0x10 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.B ^ operand) & (cpuInstance.B ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result > 0xFF) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("ADDD", 0xD3, 3, 6, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                int operand = (Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) << 8)
                        | Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16);
                int dValue = (cpuInstance.A << 8) | cpuInstance.B;
                int result = dValue + operand;
                cpuInstance.setD(result);
                cpuInstance.C = (result > 0xFFFF) ? 1 : 0; 
                cpuInstance.V = ((dValue ^ operand) & (dValue ^ result) & 0x8000) != 0 ? 1 : 0; 
                cpuInstance.updateFlags(result, 16); 
            }),

            
            new Instr("ANDA", 0x94, 2, 4, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                cpuInstance.A &= Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16);
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.A, 8);
            }),

            
            new Instr("ANDB", 0xD4, 2, 4, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                cpuInstance.B &= Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16);
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.B, 8);
            }),

            new Instr("ASL", 0x08, 2, 6, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                int value = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF; 
                int result = (value << 1) & 0xFF; 
                ram.updateMemory(effectiveAddress, Integer.toHexString(result)); 
                cpuInstance.C = (value & 0x80) != 0 ? 1 : 0; 
                cpuInstance.V = ((value & 0x80) != 0 && (result & 0x80) == 0) ? 1 : 0; 
                cpuInstance.updateFlags(result, 8); 
            }),
            
            new Instr("BITA", 0x95, 2, 4, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                int result = cpuInstance.A & Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16);
                cpuInstance.updateFlags(result, 8);
                cpuInstance.V = 0;
            }),

            
            new Instr("BITB", 0xD5, 2, 4, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                int result = cpuInstance.B & Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16);
                cpuInstance.updateFlags(result, 8);
                cpuInstance.V = 0;
            }),

            
            new Instr("CMPA", 0x91, 2, 4, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF; 
                int result = (cpuInstance.A - operand) & 0xFF; 
                cpuInstance.updateFlags(result, 8); 
                cpuInstance.C = (cpuInstance.A >= operand) ? 0 : 1; 
                cpuInstance.V = (((cpuInstance.A ^ operand) & 0x80) != 0 && ((cpuInstance.A ^ result) & 0x80) != 0) ? 1 : 0; 
            }),

            new Instr("CMPB", 0xD1, 2, 4, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF; 
                int result = (cpuInstance.B - operand) & 0xFF; 
                cpuInstance.updateFlags(result, 8); 
                cpuInstance.C = (cpuInstance.B >= operand) ? 0 : 1; 
                cpuInstance.V = (((cpuInstance.B ^ operand) & 0x80) != 0 && ((cpuInstance.B ^ result) & 0x80) != 0) ? 1 : 0; 
            }),

            new Instr("CMPD", 0x1093, 3, 7, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                int operand = ((Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF) << 8)
                            | (Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16) & 0xFF); 
                int dValue = ((cpuInstance.A & 0xFF) << 8) | (cpuInstance.B & 0xFF); 
                int result = (dValue - operand) & 0xFFFF; 
                cpuInstance.updateFlags(result, 16); 
                cpuInstance.C = (dValue >= operand) ? 0 : 1; 
                cpuInstance.V = (((dValue ^ operand) & 0x8000) != 0 && ((dValue ^ result) & 0x8000) != 0) ? 1 : 0; 
            }),


            
            new Instr("EORA", 0x98, 2, 4, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                cpuInstance.A ^= Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16);
                cpuInstance.updateFlags(cpuInstance.A, 8);
                cpuInstance.V = 0;
            }),

            
            new Instr("EORB", 0xD8, 2, 4, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                cpuInstance.B ^= Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16);
                cpuInstance.updateFlags(cpuInstance.B, 8);
                cpuInstance.V = 0;
            }),

            
            new Instr("LDA", 0x96, 2, 4, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                cpuInstance.A = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                cpuInstance.updateFlags(cpuInstance.A, 8);
                cpuInstance.V = 0;
            }),

            
            new Instr("LDB", 0xD6, 2, 4, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                cpuInstance.B = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                cpuInstance.updateFlags(cpuInstance.B, 8);
                cpuInstance.V = 0;
            }),

            
            new Instr("ORA", 0x9A, 2, 4, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                cpuInstance.A |= Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16);
                cpuInstance.updateFlags(cpuInstance.A, 8);
                cpuInstance.V = 0;
                
            }),

            
            new Instr("ORB", 0xDA, 2, 4, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                cpuInstance.B |= Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16);
                cpuInstance.updateFlags(cpuInstance.B, 8);
                cpuInstance.V = 0;
            }),

            
            new Instr("STA", 0x97, 2, 4, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                ram.updateMemory(effectiveAddress, Integer.toHexString(cpuInstance.A));
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.A, 8);
            }),

            
            new Instr("STB", 0xD7, 2, 4, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                ram.updateMemory(effectiveAddress, Integer.toHexString(cpuInstance.B));
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.B, 8);
            }),

            
            new Instr("STD", 0xDD, 2, 5, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                ram.updateMemory(effectiveAddress, Integer.toHexString(cpuInstance.A));
                ram.updateMemory(effectiveAddress + 1, Integer.toHexString(cpuInstance.B));
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.getD(), 16);
            }),

            
            new Instr("TST", 0x0D, 2, 6, (cpuInstance, address) -> {
                int dValue = (cpuInstance.A << 8) | cpuInstance.B;
                cpuInstance.updateFlags(dValue, 16);
                cpuInstance.V = 0;
            }),

            new Instr("CMPS", 0x119C, 3, 7, (cpuInstance, address) -> {
                int spValue = cpuInstance.S & 0xFFFF; 
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF); 
                int operand = (Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) << 8) 
                            | Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16); 
                int result = spValue - operand; 
                cpuInstance.updateFlags(result, 16); 
                cpuInstance.C = (spValue >= operand) ? 0 : 1; 
                cpuInstance.V = (((spValue ^ operand) & 0x8000) != 0 && ((spValue ^ result) & 0x8000) != 0) ? 1 : 0; 
            }),

            new Instr("CMPU", 0x1193, 3, 7, (cpuInstance, address) -> {
                int uValue = cpuInstance.U & 0xFFFF; 
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF); 
                int operand = (Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) << 8) 
                            | Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16); 
                int result = uValue - operand; 
                cpuInstance.updateFlags(result, 16); 
                cpuInstance.C = (uValue >= operand) ? 0 : 1; 
                cpuInstance.V = (((uValue ^ operand) & 0x8000) != 0 && ((uValue ^ result) & 0x8000) != 0) ? 1 : 0; 
            }),

            new Instr("CMPX", 0x9C, 2, 6, (cpuInstance, address) -> {
                int xValue = cpuInstance.X & 0xFFFF; 
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF); 
                int operand = (Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) << 8) 
                            | Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16); 
                int result = xValue - operand; 
                cpuInstance.updateFlags(result, 16); 
                cpuInstance.C = (xValue >= operand) ? 0 : 1; 
                cpuInstance.V = (((xValue ^ operand) & 0x8000) != 0 && ((xValue ^ result) & 0x8000) != 0) ? 1 : 0; 
            }),

            new Instr("CMPY", 0x109C, 3, 7, (cpuInstance, address) -> {
                int yValue = cpuInstance.Y & 0xFFFF; 
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF); 
                int operand = (Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) << 8) 
                            | Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16); 
                int result = yValue - operand; 
                cpuInstance.updateFlags(result, 16); 
                cpuInstance.C = (yValue >= operand) ? 0 : 1; 
                cpuInstance.V = (((yValue ^ operand) & 0x8000) != 0 && ((yValue ^ result) & 0x8000) != 0) ? 1 : 0; 
            }),

            
            new Instr("LDD", 0xDC, 2, 5, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                int high = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16);
                int low = Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16);
                cpuInstance.setD((high << 8) | low);
                cpuInstance.updateFlags(cpuInstance.getD(), 16);
                cpuInstance.V = 0;
            }),

            
            new Instr("LDS", 0x10DE, 3, 6, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                int high = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16);
                int low = Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16);
                cpuInstance.S = (high << 8) | low;
                cpuInstance.updateFlags(cpuInstance.S, 16);
                cpuInstance.V = 0;
            }),

            
            new Instr("LDU", 0xDE, 2, 5, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                int high = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16);
                int low = Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16);
                cpuInstance.U = (high << 8) | low;
                cpuInstance.updateFlags(cpuInstance.U, 16);
                cpuInstance.V = 0;
            }),

            
            new Instr("LDX", 0x9E, 2, 5, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                int high = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16);
                int low = Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16);
                cpuInstance.X = (high << 8) | low;
                cpuInstance.updateFlags(cpuInstance.X, 16);
                cpuInstance.V = 0;
            }),

            
            new Instr("LDY", 0x10E, 3, 6, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                int high = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16);
                int low = Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16);
                cpuInstance.Y = (high << 8) | low;
                cpuInstance.updateFlags(cpuInstance.Y, 16);
                cpuInstance.V = 0;
                
            }),

            
            new Instr("LSL", 0x08, 2, 6, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF); 
                int value = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF; 
                cpuInstance.C = (value & 0x80) != 0 ? 1 : 0; 
                int result = (value << 1) & 0xFF; 
                cpuInstance.V = ((value & 0x80) != 0 && (result & 0x80) == 0) ? 1 : 0; 
                ram.updateMemory(effectiveAddress, Integer.toHexString(result)); 
                cpuInstance.updateFlags(result, 8); 
            }),

            
            new Instr("ROL", 0x09, 2, 6, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                int value = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int carry = cpuInstance.C;
                int result = ((value << 1) | carry) & 0xFF;
                cpuInstance.C = (value & 0x80) != 0 ? 1 : 0;
                cpuInstance.V = ((value ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
                ram.updateMemory(effectiveAddress, String.format("%02X", result));
            }),

            
            new Instr("ROR", 0x06, 2, 6, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                int value = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16);
                int carry = cpuInstance.C;
                int result = ((value >> 1) | (carry << 7)) & 0xFF;
                ram.updateMemory(effectiveAddress, Integer.toHexString(result));
                cpuInstance.C = (value & 0x01) != 0 ? 1 : 0; 
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("SBCA", 0x92, 2, 4, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.A - operand - cpuInstance.C;
                cpuInstance.A = result & 0xFF;
                cpuInstance.H = (((cpuInstance.A & 0x0F) - (operand & 0x0F) - cpuInstance.C) & 0x10) != 0 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.A ^ operand) & (cpuInstance.A ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result < 0) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("SBCB", 0xD2, 2, 4, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.B - operand - cpuInstance.C;
                cpuInstance.B = result & 0xFF;
                cpuInstance.H = (((cpuInstance.B & 0x0F) - (operand & 0x0F) - cpuInstance.C) & 0x10) != 0 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.B ^ operand) & (cpuInstance.B ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result < 0) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("SUBA", 0x90, 2, 4, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.A - operand;
                cpuInstance.A = result & 0xFF;
                cpuInstance.H = (((cpuInstance.A & 0x0F) - (operand & 0x0F)) & 0x10) != 0 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.A ^ operand) & (cpuInstance.A ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result < 0) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("SUBB", 0xD0, 2, 4, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.B - operand;
                cpuInstance.B = result & 0xFF;
                cpuInstance.H = (((cpuInstance.B & 0x0F) - (operand & 0x0F)) & 0x10) != 0 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.B ^ operand) & (cpuInstance.B ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result < 0) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("SUBD", 0x93, 2, 6, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                int high = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16);
                int low = Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16);
                int dValue = cpuInstance.getD();
                int result = dValue - ((high << 8) | low);
                cpuInstance.setD(result & 0xFFFF);
                cpuInstance.updateFlags(result, 16);
            }),

            
            new Instr("NEG", 0x00, 2, 6, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                int value = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF; 
                int result = (-value) & 0xFF; 
                ram.updateMemory(effectiveAddress, Integer.toHexString(result));
                cpuInstance.C = (result == 0) ? 1 : 0; 
                cpuInstance.V = ((value ^ result) & 0x80) != 0 ? 1 : 0; 
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("STS", 0x10DE, 3, 6, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                ram.updateMemory(effectiveAddress, Integer.toHexString((cpuInstance.S >> 8) & 0xFF)); 
                ram.updateMemory(effectiveAddress + 1, Integer.toHexString(cpuInstance.S & 0xFF));
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.S, 16);
            }),

            
            new Instr("STU", 0xDF, 2, 5, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                ram.updateMemory(effectiveAddress, Integer.toHexString((cpuInstance.U >> 8) & 0xFF)); 
                ram.updateMemory(effectiveAddress + 1, Integer.toHexString(cpuInstance.U & 0xFF)); 
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.U, 16);
                
            }),

            
            new Instr("STX", 0x9F, 2, 5, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                ram.updateMemory(effectiveAddress, Integer.toHexString((cpuInstance.X >> 8) & 0xFF)); 
                ram.updateMemory(effectiveAddress + 1, Integer.toHexString(cpuInstance.X & 0xFF)); 
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.X, 16);
            }),

            
            new Instr("STY", 0x109F, 3, 6, (cpuInstance, address) -> {
                int effectiveAddress = (cpuInstance.DP << 8) | (address & 0xFF);
                ram.updateMemory(effectiveAddress, Integer.toHexString((cpuInstance.Y >> 8) & 0xFF)); 
                ram.updateMemory(effectiveAddress + 1, Integer.toHexString(cpuInstance.Y & 0xFF)); 
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.Y, 16);
            }),
    };

    static Instr[] etendu = {
            
            new Instr("ADCA", 0xB9, 3, 5, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.A + operand + cpuInstance.C;
                cpuInstance.A = result & 0xFF;
                cpuInstance.H = (((cpuInstance.A & 0x0F) + (operand & 0x0F) + cpuInstance.C) & 0x10) != 0 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.A ^ operand) & (cpuInstance.A ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result > 0xFF) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("ADCB", 0xF9, 3, 5, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.B + operand + cpuInstance.C;
                cpuInstance.B = result & 0xFF;
                cpuInstance.H = (((cpuInstance.B & 0x0F) + (operand & 0x0F) + cpuInstance.C) & 0x10) != 0 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.B ^ operand) & (cpuInstance.B ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result > 0xFF) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("ADDA", 0xBB, 3, 5, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.A + operand;
                cpuInstance.A = result & 0xFF;
                cpuInstance.H = (((cpuInstance.A & 0x0F) + (operand & 0x0F)) & 0x10) == 0x10 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.A ^ operand) & (cpuInstance.A ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result > 0xFF) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("ADDB", 0xFB, 3, 5, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.B + operand;
                cpuInstance.B = result & 0xFF;
                cpuInstance.H = (((cpuInstance.B & 0x0F) + (operand & 0x0F)) & 0x10) == 0x10 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.B ^ operand) & (cpuInstance.B ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result > 0xFF) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("ADDD", 0xF3, 3, 8, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFFFF;
                int result = (cpuInstance.getD() & 0xFFFF) + operand;
                cpuInstance.setD( result & 0xFFFF);
                cpuInstance.H = (((cpuInstance.getD() & 0x0F) + (operand & 0x0F)) & 0x10) == 0x10 ? 1 : 0;
                cpuInstance.C = (result > 0xFFFF) ? 1 : 0;
                cpuInstance.updateFlags(result, 16);
            }),

            
            new Instr("ANDA", 0xB4, 3, 5, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                cpuInstance.A &= operand;
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.A, 8);
            }),

            
            new Instr("ANDB", 0xF4, 3, 5, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                cpuInstance.B &= operand;
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.B, 8);
            }),

            new Instr("ASL", 0x78, 3, 7, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF);
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF; 
                int result = (operand << 1) & 0xFF; 
                ram.updateMemory(effectiveAddress, Integer.toHexString(result & 0xFF)); 
                cpuInstance.C = (operand & 0x80) != 0 ? 1 : 0; 
                cpuInstance.V = ((operand & 0x80) != 0 && (result & 0x80) == 0) ? 1 : 0; 
                cpuInstance.updateFlags(result, 8); 
            }), 
            
            new Instr("BITA", 0xB5, 3, 5, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                cpuInstance.Z = (cpuInstance.A & operand) == 0 ? 1 : 0; 
                cpuInstance.N = (operand & 0x80) != 0 ? 1 : 0; 
                cpuInstance.V = 0;
            }),

            
            new Instr("BITB", 0xF5, 3, 5, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                cpuInstance.Z = (cpuInstance.B & operand) == 0 ? 1 : 0; 
                cpuInstance.N = (operand & 0x80) != 0 ? 1 : 0; 
                cpuInstance.V = 0;
            }),

            new Instr("CMPA", 0xB1, 3, 5, (cpuInstance, address) -> {
                int effectiveAddress = address & 0xFFFF; 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF; 
                int result = (cpuInstance.A - operand) & 0xFF; 
                cpuInstance.updateFlags(result, 8); 
                cpuInstance.C = (cpuInstance.A >= operand) ? 0 : 1; 
                cpuInstance.V = (((cpuInstance.A ^ operand) & 0x80) != 0 && ((cpuInstance.A ^ result) & 0x80) != 0) ? 1 : 0; 
            }),

            new Instr("CMPB", 0xF1, 3, 5, (cpuInstance, address) -> {
                int effectiveAddress = address & 0xFFFF; 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF; 
                int result = (cpuInstance.B - operand) & 0xFF; 
                cpuInstance.updateFlags(result, 8); 
                cpuInstance.C = (cpuInstance.B >= operand) ? 0 : 1; 
                cpuInstance.V = (((cpuInstance.B ^ operand) & 0x80) != 0 && ((cpuInstance.B ^ result) & 0x80) != 0) ? 1 : 0; 
            }),

            new Instr("CMPD", 0x10B3, 4, 8, (cpuInstance, address) -> {
                int effectiveAddress = address & 0xFFFF; 
                int operand = (Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) << 8)
                            | Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16); 
                int dValue = cpuInstance.getD() & 0xFFFF; 
                int result = (dValue - operand) & 0xFFFF; 
                cpuInstance.updateFlags(result, 16); 
                cpuInstance.C = (dValue >= operand) ? 0 : 1; 
                cpuInstance.V = (((dValue ^ operand) & 0x8000) != 0 && ((dValue ^ result) & 0x8000) != 0) ? 1 : 0; 
            }),

            
            new Instr("EORA", 0xB8, 3, 5, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                cpuInstance.A ^= operand;
                cpuInstance.updateFlags(cpuInstance.A, 8);
                cpuInstance.V = 0;
            }),

            
            new Instr("EORB", 0xF8, 3, 5, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                cpuInstance.B ^= operand;
                cpuInstance.updateFlags(cpuInstance.B, 8);
                cpuInstance.V = 0;
            }),

            
            new Instr("LDA", 0xB6, 3, 5, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                cpuInstance.A = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                cpuInstance.updateFlags(cpuInstance.A, 8);
                cpuInstance.V = 0;
            }),

            
            new Instr("LDB", 0xF6, 3, 5, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                cpuInstance.B = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                cpuInstance.updateFlags(cpuInstance.B, 8);
                cpuInstance.V = 0;
            }),

            
            new Instr("ORA", 0xBA, 3, 5, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                cpuInstance.A |= operand;
                cpuInstance.updateFlags(cpuInstance.A, 8);
                cpuInstance.V = 0;
            }),

            
            new Instr("ORB", 0xFA, 3, 5, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                cpuInstance.B |= operand;
                cpuInstance.updateFlags(cpuInstance.B, 8);
                cpuInstance.V = 0;
            }),

            
            new Instr("STA", 0xB7, 3, 5, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                ram.updateMemory(effectiveAddress, Integer.toHexString(cpuInstance.A));
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.A, 8);
            }),

            
            new Instr("STB", 0xF7, 3, 5, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                ram.updateMemory(effectiveAddress, Integer.toHexString(cpuInstance.B));
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.B, 8);
            }),

            
            new Instr("STD", 0xFD, 3, 6, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int dValue = cpuInstance.getD();           

                int highByte = (dValue >> 8) & 0xFF;       
                int lowByte = dValue & 0xFF;               
                
                ram.updateMemory(effectiveAddress, Integer.toHexString(highByte));
                ram.updateMemory(effectiveAddress + 1, Integer.toHexString(lowByte));
                
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.getD(), 16);
            }),

            
            new Instr("TST", 0x7D, 3, 7, (cpuInstance, address) -> {
                cpuInstance.Z = (cpuInstance.A == 0) ? 1 : 0; 
                cpuInstance.N = (cpuInstance.A < 0) ? 1 : 0; 
            }),

            new Instr("CMPS", 0x11BC, 4, 8, (cpuInstance, address) -> {
                int spValue = cpuInstance.S & 0xFFFF; 
                int effectiveAddress = address & 0xFFFF; 
                int operand = (Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) << 8) 
                            | Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16); 
                int result = spValue - operand; 
                cpuInstance.updateFlags(result, 16); 
                cpuInstance.C = (spValue >= operand) ? 0 : 1; 
                cpuInstance.V = (((spValue ^ operand) & 0x8000) != 0 && ((spValue ^ result) & 0x8000) != 0) ? 1 : 0; 
            }),

            new Instr("CMPU", 0x11B3, 4, 8, (cpuInstance, address) -> {
                int uValue = cpuInstance.U & 0xFFFF; 
                int effectiveAddress = address & 0xFFFF; 
                int operand = (Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) << 8) 
                            | Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16); 
                int result = uValue - operand; 
                cpuInstance.updateFlags(result, 16); 
                cpuInstance.C = (uValue >= operand) ? 0 : 1; 
                cpuInstance.V = (((uValue ^ operand) & 0x8000) != 0 && ((uValue ^ result) & 0x8000) != 0) ? 1 : 0; 
            }),

            new Instr("CMPX", 0xBC, 3, 7, (cpuInstance, address) -> {
                int xValue = cpuInstance.X & 0xFFFF; 
                int effectiveAddress = address & 0xFFFF; 
                int operand = (Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) << 8) 
                            | Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16); 
                int result = xValue - operand; 
                cpuInstance.updateFlags(result, 16); 
                cpuInstance.C = (xValue >= operand) ? 0 : 1; 
                cpuInstance.V = (((xValue ^ operand) & 0x8000) != 0 && ((xValue ^ result) & 0x8000) != 0) ? 1 : 0; 
            }),

            new Instr("CMPY", 0x10BC, 4, 8, (cpuInstance, address) -> {
                int yValue = cpuInstance.Y & 0xFFFF; 
                int effectiveAddress = address & 0xFFFF; 
                int operand = (Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) << 8) 
                            | Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16); 
                int result = yValue - operand; 
                cpuInstance.updateFlags(result, 16); 
                cpuInstance.C = (yValue >= operand) ? 0 : 1; 
                cpuInstance.V = (((yValue ^ operand) & 0x8000) != 0 && ((yValue ^ result) & 0x8000) != 0) ? 1 : 0; 
            }),

            
            new Instr("LDD", 0xFC, 3, 6, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int highByte = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int lowByte = Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16) & 0xFF;
                int value = (highByte << 8) | lowByte;    
                cpuInstance.setD(value);
                cpuInstance.updateFlags(cpuInstance.getD(), 16);
                cpuInstance.V = 0;
            }),

            
            new Instr("LDS", 0x10FE, 4, 7, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int highByte = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int lowByte = Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16) & 0xFF;
                int value = (highByte << 8) | lowByte;    
                cpuInstance.S = value;
                cpuInstance.updateFlags(cpuInstance.S, 16);
                cpuInstance.V = 0;
            }),

            
            new Instr("LDU", 0xFE, 3, 6, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int highByte = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int lowByte = Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16) & 0xFF;
                int value = (highByte << 8) | lowByte;    
                cpuInstance.U = value;
                cpuInstance.updateFlags(cpuInstance.U, 16);
                cpuInstance.V = 0;
            }),

            
            new Instr("LDX", 0xBE, 3, 6, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int highByte = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int lowByte = Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16) & 0xFF;
                int value = (highByte << 8) | lowByte;    
                cpuInstance.X = value;
                cpuInstance.updateFlags(cpuInstance.X, 16);
                cpuInstance.V = 0;
            }),

            
            new Instr("LDY", 0x10BE, 4, 7, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int highByte = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int lowByte = Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16) & 0xFF;
                int value = (highByte << 8) | lowByte;    
                cpuInstance.Y = value;
                cpuInstance.updateFlags(cpuInstance.Y, 16);
                cpuInstance.V = 0;
            }),


            
            new Instr("LSL", 0x78, 3, 7, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF; 
                int result = operand << 1; 
                ram.updateMemory(effectiveAddress, Integer.toHexString(result & 0xFF)); 
                cpuInstance.C = (operand & 0x80) != 0 ? 1 : 0; 
                cpuInstance.V = ((operand & 0x80) != 0 && (result & 0x80) == 0) ? 1 : 0; 
                cpuInstance.updateFlags(result & 0xFF, 8); 
            }),


            
            new Instr("ROL", 0x79, 3, 7, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF);
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = (operand << 1) | (cpuInstance.C & 0x01);
                ram.updateMemory(effectiveAddress, Integer.toHexString(result & 0xFF));
                cpuInstance.C = (operand & 0x80) != 0 ? 1 : 0; 
                cpuInstance.V = ((operand ^ result) & 0x80) != 0 ? 1 : 0; 
                cpuInstance.updateFlags(result, 8);
            }),


            
            new Instr("ROR", 0x76, 3, 7, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = (operand >> 1) | ((cpuInstance.C & 0x01) << 7);
                ram.updateMemory(effectiveAddress, Integer.toHexString(result & 0xFF));
                cpuInstance.C = (operand & 0x01) != 0 ? 1 : 0; 
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("SBCA", 0xB2, 3, 5, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.A - operand - cpuInstance.C;
                cpuInstance.A = result & 0xFF;
                cpuInstance.H = (((cpuInstance.A & 0x0F) - (operand & 0x0F) - cpuInstance.C) & 0x10) != 0 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.A ^ operand) & (cpuInstance.A ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result < 0) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("SBCB", 0xF2, 3, 5, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.B - operand - cpuInstance.C;
                cpuInstance.B = result & 0xFF;
                cpuInstance.H = (((cpuInstance.B & 0x0F) - (operand & 0x0F) - cpuInstance.C) & 0x10) != 0 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.B ^ operand) & (cpuInstance.B ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result < 0) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("SUBA", 0xB0, 3, 5, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.A - operand;
                cpuInstance.A = result & 0xFF;
                cpuInstance.H = (((cpuInstance.A & 0x0F) - (operand & 0x0F)) & 0x10) != 0 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.A ^ operand) & (cpuInstance.A ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result < 0) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("SUBB", 0xF0, 3, 5, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.B - operand;
                cpuInstance.B = result & 0xFF;
                cpuInstance.H = (((cpuInstance.B & 0x0F) - (operand & 0x0F)) & 0x10) != 0 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.B ^ operand) & (cpuInstance.B ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result < 0) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("SUBD", 0xB3, 3, 7, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFFFF;
                int result = (cpuInstance.getD() & 0xFFFF) - operand;
                cpuInstance.setD( result & 0xFFFF);
                cpuInstance.H = (((cpuInstance.getD() & 0x0F) - (operand & 0x0F)) & 0x10) != 0 ? 1 : 0;
                cpuInstance.C = (result < 0) ? 1 : 0;
                cpuInstance.updateFlags(result, 16);
            }),

            
            new Instr("LSL", 0x78, 3, 7, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF; 
                int result = operand << 1; 
                ram.updateMemory(effectiveAddress, Integer.toHexString(result & 0xFF)); 
                cpuInstance.C = (operand & 0x80) != 0 ? 1 : 0; 
                cpuInstance.V = ((operand & 0x80) != 0 && (result & 0x80) == 0) ? 1 : 0; 
                cpuInstance.updateFlags(result & 0xFF, 8); 
            }),
            
            new Instr("LSR", 0x74, 3, 7, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = operand >> 1;
                ram.updateMemory(effectiveAddress, Integer.toHexString(result & 0xFF));
                cpuInstance.C = (operand & 0x01) != 0 ? 1 : 0; 
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("NEG", 0x70, 3, 7, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF; 
                int result = (-operand) & 0xFF; 
                ram.updateMemory(effectiveAddress, Integer.toHexString(result));
                cpuInstance.C = (result == 0) ? 1 : 0;
                cpuInstance.V = ((operand ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),
            
            new Instr("STS", 0x10FF, 4, 7, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int sValue = cpuInstance.S;               

                
                int highByte = (sValue >> 8) & 0xFF;      
                int lowByte = sValue & 0xFF;              

                
                ram.updateMemory(effectiveAddress, Integer.toHexString(highByte));
                ram.updateMemory(effectiveAddress + 1, Integer.toHexString(lowByte));
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.S, 16);
            }),

            
            new Instr("STU", 0xFF, 3, 6, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int uValue = cpuInstance.U;               

                
                int highByte = (uValue >> 8) & 0xFF;      
                int lowByte = uValue & 0xFF;              

                
                ram.updateMemory(effectiveAddress, Integer.toHexString(highByte));
                ram.updateMemory(effectiveAddress + 1, Integer.toHexString(lowByte));
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.U, 16);
            }),

            
            new Instr("STX", 0xBF, 3, 6, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int xValue = cpuInstance.X;               

                
                int highByte = (xValue >> 8) & 0xFF;      
                int lowByte = xValue & 0xFF;              

                
                ram.updateMemory(effectiveAddress, Integer.toHexString(highByte));
                ram.updateMemory(effectiveAddress + 1, Integer.toHexString(lowByte));
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.X, 16);
            }),

            
            new Instr("STY", 0x10BF, 4, 7, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int yValue = cpuInstance.Y;               

                
                int highByte = (yValue >> 8) & 0xFF;      
                int lowByte = yValue & 0xFF;              

                
                ram.updateMemory(effectiveAddress, Integer.toHexString(highByte));
                ram.updateMemory(effectiveAddress + 1, Integer.toHexString(lowByte));
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.Y, 16);
            }),

    };

    static Instr[] indexed = {
            
            new Instr("ADCA", 0xA9, 2, 4, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.A + operand + cpuInstance.C;
                cpuInstance.A = result & 0xFF;
                cpuInstance.H = (((cpuInstance.A & 0x0F) + (operand & 0x0F) + cpuInstance.C) & 0x10) != 0 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.A ^ operand) & (cpuInstance.A ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result > 0xFF) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("ADCB", 0xE9, 2, 4, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.B + operand + cpuInstance.C;
                cpuInstance.B = result & 0xFF;
                cpuInstance.H = (((cpuInstance.B & 0x0F) + (operand & 0x0F) + cpuInstance.C) & 0x10) != 0 ? 1 : 0;
                cpuInstance.V = ((cpuInstance.B ^ operand) & (cpuInstance.B ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.C = (result > 0xFF) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("ADDA", 0xAB, 2, 4, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF;
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.A + operand;
                cpuInstance.H = (((cpuInstance.A & 0x0F) + (operand & 0x0F)) & 0x10) == 0x10 ? 1 : 0;
                cpuInstance.A = result & 0xFF;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("ADDB", 0xEB, 2, 4, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF;
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.B + operand;
                cpuInstance.H = (((cpuInstance.A & 0x0F) + (operand & 0x0F)) & 0x10) == 0x10 ? 1 : 0;
                cpuInstance.B = result & 0xFF;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("ADDD", 0xE3, 2, 6, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF;
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16);
                int result = cpuInstance.getD() + operand;
                cpuInstance.setD(result & 0xFFFF);
                cpuInstance.updateFlags(result, 16);
            }),

            
            new Instr("ANDA", 0xA4, 2, 4, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF;
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                cpuInstance.A &= operand;
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.A, 8);
            }),

            
            new Instr("ANDB", 0xE4, 2, 4, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF;
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                cpuInstance.B &= operand;
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.B, 8);
            }),
            
            new Instr("ASL", 0x68, 2, 6, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int value = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF; 
                cpuInstance.C = (value & 0x80) != 0 ? 1 : 0; 
                int result = (value << 1) & 0xFF; 
                cpuInstance.V = ((value & 0x80) != 0 && (result & 0x80) == 0) ? 1 : 0; 
                ram.updateMemory(effectiveAddress, Integer.toHexString(result)); 
                cpuInstance.updateFlags(result, 8); 
            }),
            
            new Instr("BITA", 0xA5, 2, 4, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF;
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.A & operand;
                cpuInstance.Z = (result == 0) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
                cpuInstance.V = 0;
            }),

            
            new Instr("BITB", 0xE5, 2, 4, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF;
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.B & operand;
                cpuInstance.Z = (result == 0) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
                cpuInstance.V = 0;
            }),

            new Instr("CMPA", 0xA1, 2, 4, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF; 
                int result = (cpuInstance.A - operand) & 0xFF; 
                cpuInstance.updateFlags(result, 8); 
                cpuInstance.C = (cpuInstance.A >= operand) ? 0 : 1; 
                cpuInstance.V = (((cpuInstance.A ^ operand) & 0x80) != 0 && ((cpuInstance.A ^ result) & 0x80) != 0) ? 1 : 0; 
            }),

            new Instr("CMPB", 0xE1, 2, 4, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF; 
                int result = (cpuInstance.B - operand) & 0xFF; 
                cpuInstance.updateFlags(result, 8); 
                cpuInstance.C = (cpuInstance.B >= operand) ? 0 : 1; 
                cpuInstance.V = (((cpuInstance.B ^ operand) & 0x80) != 0 && ((cpuInstance.B ^ result) & 0x80) != 0) ? 1 : 0; 
            }),

            new Instr("CMPD", 0x10A3, 3, 7, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int operand = ((Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF) << 8)
                            | (Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16) & 0xFF); 
                int dValue = cpuInstance.getD() & 0xFFFF; 
                int result = (dValue - operand) & 0xFFFF; 
                cpuInstance.updateFlags(result, 16); 
                cpuInstance.C = (dValue >= operand) ? 0 : 1; 
                cpuInstance.V = (((dValue ^ operand) & 0x8000) != 0 && ((dValue ^ result) & 0x8000) != 0) ? 1 : 0; 
            }),

            
            new Instr("EORA", 0xA8, 2, 4, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF;
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                cpuInstance.A ^= operand;
                cpuInstance.updateFlags(cpuInstance.A, 8);
                cpuInstance.V = 0;
            }),

            
            new Instr("EORB", 0xE8, 2, 4, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF;
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                cpuInstance.B ^= operand;
                cpuInstance.updateFlags(cpuInstance.B, 8);
                cpuInstance.V = 0;
            }),

            
            new Instr("LDA", 0xA6, 2, 4, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF;
                cpuInstance.A = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                cpuInstance.updateFlags(cpuInstance.A, 8); 
                cpuInstance.V = 0;
            }),

            
            new Instr("LDB", 0xE6, 2, 4, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                cpuInstance.B = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                cpuInstance.updateFlags(cpuInstance.B, 8);
                cpuInstance.V = 0;
            }),

            
            new Instr("ORA", 0xAA, 2, 4, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                cpuInstance.A |= operand;
                cpuInstance.updateFlags(cpuInstance.A, 8);
                cpuInstance.V = 0;
            }),

            
            new Instr("ORB", 0xEA, 2, 4, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                cpuInstance.B |= operand;
                cpuInstance.updateFlags(cpuInstance.B, 8);
                cpuInstance.V = 0;
            }),

            
            new Instr("STA", 0xA7, 2, 4, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                ram.updateMemory(effectiveAddress, Integer.toHexString(cpuInstance.A));
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.A, 8);
            }),

            
            new Instr("STB", 0xE7, 2, 4, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                ram.updateMemory(effectiveAddress, Integer.toHexString(cpuInstance.B));
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.B, 8);
            }),

            
            new Instr("STD", 0xED, 2, 5, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int dValue = cpuInstance.getD();
                ram.updateMemory(effectiveAddress, Integer.toHexString((dValue >> 8) & 0xFF)); 
                ram.updateMemory(effectiveAddress + 1, Integer.toHexString(dValue & 0xFF));   
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.getD(), 16);
            }),

            
            new Instr("TST", 0x6D, 2, 6, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int value = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                cpuInstance.Z = (value == 0) ? 1 : 0;
                cpuInstance.N = (value & 0x80) != 0 ? 1 : 0;
                cpuInstance.V = 0; 
            }),

            new Instr("CMPS", 0x11AC, 3, 7, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int operand = (Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) << 8)
                            | Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16); 
                int spValue = cpuInstance.S & 0xFFFF; 
                int result = spValue - operand; 
                cpuInstance.updateFlags(result, 16); 
                cpuInstance.C = (spValue >= operand) ? 0 : 1; 
                cpuInstance.V = (((spValue ^ operand) & 0x8000) != 0 && ((spValue ^ result) & 0x8000) != 0) ? 1 : 0; 
            }),

            new Instr("CMPU", 0x11A3, 3, 7, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int operand = (Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) << 8)
                            | Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16); 
                int uValue = cpuInstance.U & 0xFFFF; 
                int result = uValue - operand; 
                cpuInstance.updateFlags(result, 16); 
                cpuInstance.C = (uValue >= operand) ? 0 : 1; 
                cpuInstance.V = (((uValue ^ operand) & 0x8000) != 0 && ((uValue ^ result) & 0x8000) != 0) ? 1 : 0; 
            }),

            new Instr("CMPX", 0xAC, 2, 6, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int operand = (Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) << 8)
                            | Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16); 
                int xValue = cpuInstance.X & 0xFFFF; 
                int result = xValue - operand; 
                cpuInstance.updateFlags(result, 16); 
                cpuInstance.C = (xValue >= operand) ? 0 : 1; 
                cpuInstance.V = (((xValue ^ operand) & 0x8000) != 0 && ((xValue ^ result) & 0x8000) != 0) ? 1 : 0; 
            }),

            new Instr("CMPY", 0x10AC, 3, 7, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int operand = (Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) << 8)
                            | Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16); 
                int yValue = cpuInstance.Y & 0xFFFF; 
                int result = yValue - operand; 
                cpuInstance.updateFlags(result, 16); 
                cpuInstance.C = (yValue >= operand) ? 0 : 1; 
                cpuInstance.V = (((yValue ^ operand) & 0x8000) != 0 && ((yValue ^ result) & 0x8000) != 0) ? 1 : 0; 
            }),

            
            new Instr("LDD", 0xEC, 2, 5, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int highByte = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int lowByte = Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16) & 0xFF;
                cpuInstance.setD((highByte << 8) | lowByte);
                cpuInstance.updateFlags(cpuInstance.getD(), 16);
                cpuInstance.V = 0;
            }),

            
            new Instr("LDS", 0x10EE, 3, 6, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int highByte = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int lowByte = Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16) & 0xFF;
                cpuInstance.S = (highByte << 8) | lowByte;
                cpuInstance.updateFlags(cpuInstance.S, 16);
                cpuInstance.V = 0;
            }),

            
            new Instr("LDU", 0xEE, 2, 5, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int highByte = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int lowByte = Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16) & 0xFF;
                cpuInstance.U = (highByte << 8) | lowByte; 
                cpuInstance.updateFlags(cpuInstance.U, 16);
                cpuInstance.V = 0;
            }),

            
            new Instr("LDX", 0xAE, 2, 5, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int highByte = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int lowByte = Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16) & 0xFF;
                cpuInstance.X = (highByte << 8) | lowByte; 
                cpuInstance.updateFlags(cpuInstance.X, 16);
                cpuInstance.V = 0;
            }),

            
            new Instr("LDY", 0x10AE, 3, 6, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int highByte = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int lowByte = Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16) & 0xFF;
                cpuInstance.Y = (highByte << 8) | lowByte; 
                cpuInstance.updateFlags(cpuInstance.Y, 16);
                cpuInstance.V = 0;
            }),

            
            new Instr("LSL", 0x68, 2, 6, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int value = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = (value << 1) & 0xFF;
                cpuInstance.C = (value & 0x80) != 0 ? 1 : 0;
                cpuInstance.V = ((value & 0x80) != 0 && (result & 0x80) == 0) ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
                ram.updateMemory(effectiveAddress, String.format("%02X", result));
            }),

            
            new Instr("ROL", 0x69, 2, 6, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int value = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = ((value << 1) | cpuInstance.C) & 0xFF;
                cpuInstance.C = (value & 0x80) != 0 ? 1 : 0; 
                cpuInstance.V = ((value ^ result) & 0x80) != 0 ? 1 : 0; 
                cpuInstance.updateFlags(result, 8);
                ram.updateMemory(effectiveAddress, Integer.toHexString(result));
            }),

            
            new Instr("ROR", 0x66, 2, 6, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int value = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = ((value >> 1) | (cpuInstance.C << 7)) & 0xFF;
                cpuInstance.C = (value & 0x01) != 0 ? 1 : 0; 
                cpuInstance.updateFlags(result, 8);
                ram.updateMemory(effectiveAddress, Integer.toHexString(result));
            }),

            
            new Instr("SBCA", 0xA2, 2, 4, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.A - operand - cpuInstance.C;
                cpuInstance.C = (result < 0) ? 1 : 0;
                cpuInstance.A = result & 0xFF;
                cpuInstance.updateFlags(cpuInstance.A, 8);
            }),

            
            new Instr("SBCB", 0xE2, 2, 4, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.B - operand - cpuInstance.C;
                cpuInstance.C = (result < 0) ? 1 : 0;
                cpuInstance.B = result & 0xFF;
                cpuInstance.updateFlags(cpuInstance.B, 8);
            }),

            
            new Instr("SUBA", 0xA0, 2, 4, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.A - operand;
                cpuInstance.C = (result < 0) ? 1 : 0;
                cpuInstance.A = result & 0xFF;
                cpuInstance.updateFlags(cpuInstance.A, 8);
            }),

            
            new Instr("SUBB", 0xE0, 2, 4, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int result = cpuInstance.B - operand;
                cpuInstance.C = (result < 0) ? 1 : 0;
                cpuInstance.B = result & 0xFF;
                cpuInstance.updateFlags(cpuInstance.B, 8);
            }),

            
            new Instr("SUBD", 0xA3, 2, 6, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int highByte = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                int lowByte = Integer.parseInt(ram.getValueFromMemory(effectiveAddress + 1), 16) & 0xFF;
                int operand = (highByte << 8) | lowByte;
                int result = cpuInstance.getD() - operand;
                cpuInstance.C = (result < 0) ? 1 : 0;
                cpuInstance.setD(result & 0xFFFF);
                cpuInstance.updateFlags(cpuInstance.getD(), 16);
            }),


            
            new Instr("LSR", 0x64, 2, 6, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                int value = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF;
                cpuInstance.C = (value & 0x01) != 0 ? 1 : 0; 
                int result = value >> 1;
                cpuInstance.updateFlags(result, 8);
                ram.updateMemory(effectiveAddress, Integer.toHexString(result));
            }),

            
            new Instr("NEG", 0x70, 3, 7, (cpuInstance, address) -> {
                int effectiveAddress = (address & 0xFFFF); 
                int operand = Integer.parseInt(ram.getValueFromMemory(effectiveAddress), 16) & 0xFF; 
                int result = (-operand) & 0xFF; 
                ram.updateMemory(effectiveAddress, Integer.toHexString(result));
                cpuInstance.C = (result == 0) ? 1 : 0;
                cpuInstance.V = ((operand ^ result) & 0x80) != 0 ? 1 : 0;
                cpuInstance.updateFlags(result, 8);
            }),

            
            new Instr("STS", 0x10EF, 3, 6, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                ram.updateMemory(effectiveAddress, Integer.toHexString((cpuInstance.S >> 8) & 0xFF));
                ram.updateMemory(effectiveAddress + 1, Integer.toHexString(cpuInstance.S & 0xFF));
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.S, 16);
            }),

            
            new Instr("STU", 0xEF, 2, 5, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                ram.updateMemory(effectiveAddress, Integer.toHexString((cpuInstance.U >> 8) & 0xFF));
                ram.updateMemory(effectiveAddress + 1, Integer.toHexString(cpuInstance.U & 0xFF));
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.U, 16);
            }),

            
            new Instr("STX", 0xAF, 2, 5, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                ram.updateMemory(effectiveAddress, Integer.toHexString((cpuInstance.X >> 8) & 0xFF));
                ram.updateMemory(effectiveAddress + 1, Integer.toHexString(cpuInstance.X & 0xFF));
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.X, 16);
            }),

            
            new Instr("STY", 0x10AF, 3, 6, (cpuInstance, offset) -> {
                int effectiveAddress = (cpuInstance.getBase(base) + offset) & 0xFFFF; 
                ram.updateMemory(effectiveAddress, Integer.toHexString((cpuInstance.Y >> 8) & 0xFF));
                ram.updateMemory(effectiveAddress + 1, Integer.toHexString(cpuInstance.Y & 0xFF));
                cpuInstance.V = 0;
                cpuInstance.updateFlags(cpuInstance.Y, 16);
            }),
    };


    static ArrayList<String> mnemo = new ArrayList<>();
    static ArrayList<String> mnemoInherent = new ArrayList<>();
    static ArrayList<String> mnemoDirect = new ArrayList<>();
    static ArrayList<String> mnemoEtendu = new ArrayList<>();
    static ArrayList<String> mnemoIndexed = new ArrayList<>();

    public static void createMnemos() {
        for (int i = 0; i < instructions.length; i++) {
            mnemo.add(instructions[i].getMnemonic());
        }
        for (int i = 0; i < inherent.length; i++) {
            mnemoInherent.add(inherent[i].getMnemonic());
        }
        for (int i = 0; i < direct.length; i++) {
            mnemoDirect.add(direct[i].getMnemonic());
        }
        for (int i = 0; i < etendu.length; i++) {
            mnemoEtendu.add(etendu[i].getMnemonic());
        }
        for (int i = 0; i < indexed.length; i++) {
            mnemoIndexed.add(indexed[i].getMnemonic());
        }

    }


}
