package MOTO6809;


public class Cpu {

    public int A, B;
    public int S, U;
    public int X, Y;
    public int H, N;
    public int Z, V, C;
    public int E, F, I;
    public int PC, DP;
    
    public int getBase(String base) {
        switch (base) {
            case "X":
                return X;
            case "Y":
                return Y;
            case "U":
                return U;
            case "S":
                return S;
            case "PC":
                return PC;
            default:
                throw new IllegalArgumentException("Invalid code: " + base);
        }
    }

    public int getD() {
        return (A << 8) | B;
    }  

    public void setD(int value) {
        A = (value >> 8) & 0xFF;
        B = value & 0xFF;
    }
    
    public int getCCR() {
        return (E << 7) | (F << 6) | (H << 5) | (I << 4) | (N << 3)| (Z << 2) | (V << 1) | (C);
    }
    
    public void setCCR(int value) {
    	value = value & 0xFF;
        C = value & 0x01;
        V = (value >> 1) & 0x01;
        Z = (value >> 2) & 0x01;
        N = (value >> 3) & 0x01;
        I = (value >> 4) & 0x01;
        H = (value >> 5) & 0x01;
        F = (value >> 6) & 0x01;
        E = (value >> 7) & 0x01;
    }
     
    public void updateFlags(int result, int size) {
        int mask = (size == 8) ? 0xFF : 0xFFFF;
        result &= mask;

        N = (result & (1 << (size - 1))) != 0 ? 1 : 0;
        Z = (result == 0) ? 1 : 0;
    }
    
    public Cpu() {
        A = B = 0;
        S = U = 0;
        X = Y = 0;
        H = N = Z = V = C = 0;
        E= F= I=0;
        PC=0xAC00;
    }
    
    public void clear() {
        A = B = DP = 0;
        S = U = 0;
        X = Y = 0;
        H = N = Z = V = C = 0;
        E= F= I=0;
        PC=0xAC00;
    }
        
    public int getRegisterValue(int regCode) {
        switch (regCode) {
            case 0x0: return (A << 8) | B;
            case 0x1: return X;
            case 0x2: return Y;
            case 0x3: return U;
            case 0x4: return S;
            case 0x5: return PC;
            case 0x8: return A;
            case 0x9: return B;
            case 0xA: return (E << 7) | (F << 6) | (H << 5) | (I << 4) | (N << 3)| (Z << 2) | (V << 1) | (C);
            case 0xB: return DP;
            default: throw new IllegalArgumentException("Invalid code: " + regCode);
        }
    }


    public void setRegisterValue(int regCode, int value) {
        switch (regCode) {
            case 0x0: A = (value >> 8) & 0xFF; B = value & 0xFF; break; 
            case 0x1: X = value; break;
            case 0x2: Y = value; break;
            case 0x3: U = value; break;
            case 0x4: S = value; break;
            case 0x5: PC = value; break;
            case 0x8: A = value & 0xFF; break;
            case 0x9: B = value & 0xFF; break;
            case 0xA: C = value & 0x01;
			          V = (value >> 1) & 0x01;
			          Z = (value >> 2) & 0x01;
			          N = (value >> 3) & 0x01;
			          I = (value >> 4) & 0x01;
			          H = (value >> 5) & 0x01;
			          F = (value >> 6) & 0x01;
			          E = (value >> 7) & 0x01; break;
            case 0xB: DP = value & 0xFF; break;
            default: throw new IllegalArgumentException("Invalid code: " + regCode);
        }
    }


}

