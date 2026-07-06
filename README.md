# Motorola 6809 Simulator

A desktop simulator for the **Motorola 6809** 8-bit microprocessor, written in Java (Swing). It lets you write 6809 assembly in a small built-in text editor, assemble it into a simulated ROM image, and single-step or run it while watching every register, flag, and memory cell update live.

This isn't a wrapper around an existing emulator core — the CPU model, the "assembler" that turns text into opcode bytes, and the fetch/execute logic are all implemented from scratch for this project.

---

## Features

- Full 6809 register file: `A`, `B` (and combined `D`), `X`, `Y`, `S`, `U`, `PC`, `DP`, and all 8 condition-code flags (`E F H I N Z V C`) individually visible.
- All five addressing modes: **Inherent**, **Immediate**, **Direct** (page), **Extended**, and **Indexed** (with constant/accumulator offsets, auto increment/decrement, and PC-relative), plus **Extended Indirect**.
- A live **RAM viewer/editor** (`$0000`–`$ABFF`) and **ROM viewer** (`$AC00`–`$FFFF`) — RAM cells are directly editable by hand, ROM is populated by assembling your program.
- **Step** execution (one instruction at a time) and **Execute** (auto-runs at a fixed pace, optionally stopping at a chosen line via the breakpoint dropdown).
- **Save / Load** programs as plain `.txt` files.
- **Reset** to clear CPU, RAM, and ROM back to power-on state.
- A themed GUI: an animated boot background that settles into a static control-panel image once the program editor is ready.

---

## Getting Started

### Run the prebuilt executable

Grab `MOTO6809.exe` from the [Releases](../../releases) page and launch it — no build step required.

### Build & run from source

The package is `MOTO6809`, and the source files already sit inside a folder of that name, so compile from the **parent** directory:

```bash
cd ..                       # one level above the MOTO6809 folder
javac MOTO6809/*.java
java -cp . MOTO6809.Main
```

The `.gif`/`.png` background assets must remain next to the compiled `.class` files (they're loaded via `getClass().getResource(...)`, relative to the package).

---

## Project Structure

| File | Responsibility |
|---|---|
| `Main.java` | Entry point. Builds the mnemonic lookup tables once (`InstrArray.createMnemos()`) and opens the main `JFrame`. |
| `Cpu.java` | The register file: `A/B/D`, `X`, `Y`, `S`, `U`, `PC`, `DP`, and the 8 CCR flags. Packing/unpacking helpers for the CCR byte and generic register-code get/set used by `TFR`/`EXG`/`PSHx`/`PULx`. |
| `Instr.java` | A single instruction descriptor: mnemonic, opcode, byte length, cycle count, and the lambda that implements it. Advances `PC` automatically after running. |
| `InstrArray.java` | The instruction set itself — five tables (one per addressing mode), each an array of `Instr` objects whose lambdas implement real 6809 semantics (flags, arithmetic, loads/stores, shifts/rotates, stack ops, register transfers). |
| `Memory.java` | A reusable memory viewer/editor window (`JTable`-backed). Instantiated once for RAM and once for ROM. |
| `GUI.java` | The main panel: register/flag display, the program text editor, the mini-assembler (`devide()`), the step/execute engine (`step()`), and file save/load. |
| `gifBg.gif` / `staticBg.png` | The two background states of the control panel (animated intro → static skin with the editor revealed). |

---

## Writing a program

Each line of the editor is one instruction: `MNEMONIC` optionally followed by an operand. The **operand's syntax** is what tells the simulator which addressing mode — and therefore which opcode table — to use.

| Mode | Syntax | Example | Notes |
|---|---|---|---|
| Inherent | *(no operand)* | `ABX` | No operand needed. |
| Immediate | `#$XX` / `#$XXXX` | `LDA #$05` | `#` marks immediate; value in hex after `$`. |
| Direct | `<$XX` | `LDA <$40` | Effective address = `(DP << 8) \| $XX`. |
| Extended | `>$XXXX` | `LDA >$2000` | Full 16-bit absolute address. |
| Extended Indirect | `[$XXXX]` | `LDA [$2000]` | The 16-bit pointer is read from **RAM** at `$XXXX`, then that address is used as the effective address. |
| Indexed | `offset,BASE` | `5,X` &nbsp; `,Y` &nbsp; `A,X` &nbsp; `$10,S` &nbsp; `,X++` &nbsp; `,--U` | See below. |

**Indexed operand details:**
- `BASE` is one of `X`, `Y`, `U`, `S`, `PC`.
- `offset` can be empty (zero offset), a register (`A`, `B`, or `D` — accumulator offset), a **decimal** number (`5,X`), or a **hex** number prefixed with `$` (`$10,X`).
- Append `+` / `++` to the base for post-increment by 1 / 2 (`,X+` / `,X++`), or prefix `-` / `--` for pre-decrement by 1 / 2 (`,-X` / `,--X`).

**Register-list and register-pair instructions** use plain comma-separated register names instead of the table above:
- `PSHS` / `PULS` / `PSHU` / `PULU` take any comma-separated subset of `CCR, A, B, DP, X, Y, U, PC` (e.g. `PSHS A,B,X`).
- `TFR` / `EXG` take exactly two registers, source then destination, from `D, X, Y, U, S, PC, A, B, CCR, DP` (e.g. `TFR D,X`).

### Example program

```
LDA #$05
LDB #$0A
ADDA #$01
STA >$2000
LDX #$2000
LDA ,X
PSHS A,B
TFR X,Y
```

Use **Save** to persist this to a `.txt` file and **Load** to bring it back — loading/saving both re-run the assembler and reset the CPU/RAM/ROM.

### Controls

- **Step** — executes the current line, advances to the next.
- **Execute** — steps automatically (paced) either to the end of the program or up to a line chosen from the dropdown (opened via the point/breakpoint button) — pick "None" to run to completion.
- **RAM / ROM** — toggles the memory viewer windows.
- **Reset** — clears CPU registers, RAM, and ROM, and re-assembles the current program from scratch.

---

## Architecture & Design Notes

A few implementation choices are worth calling out, since they're what make ~150 instructions across 5 addressing modes manageable in a single file instead of turning into an unmaintainable mess.

**Instructions are lambdas, not a switch statement or a class per opcode.**
`Instr.java` defines a functional interface, `InstructionExecutor.execute(Cpu cpu, int operand)`, and every opcode is a small closure implementing it, bundled together with its mnemonic/opcode/byte-length/cycle-count in one `Instr` object. This avoids both extremes usually seen in toy CPU emulators — a giant `switch` on opcode, or one subclass per instruction — while keeping each instruction's data and behavior next to each other. It also means `Instr.execute()` can auto-advance `PC` by the instruction's byte length **after** running the lambda, so none of the ~150 instruction bodies has to remember to do that bookkeeping themselves.

**Table-driven dispatch across five addressing modes.**
Rather than one flat instruction list with mode flags, there are five parallel `Instr[]` tables (`instructions` [generic/immediate], `inherent`, `direct`, `etendu` [extended], `indexed`), each paired with an `ArrayList<String>` of mnemonics built once at startup (`createMnemos()`). Dispatch is just "detect the mode from operand syntax → `indexOf` the mnemonic → run." Adding a new instruction/mode combination means appending one array entry, nothing else.

**Flags are computed with the same bit tricks a real ALU uses**, instead of being simulated bit-by-bit:
- *Half-carry:* `((A & 0x0F) + (operand & 0x0F)) & 0x10` isolates the low nibble and checks whether the add spilled into bit 4 — exactly how a hardware carry chain would expose it.
- *Signed overflow (V):* `((A ^ operand) & (A ^ result) & 0x80)` is the standard branchless two's-complement overflow test — "operands agreed in sign, result disagrees."
- *Carry:* since Java's `int` is wider than the emulated 8/16-bit registers, doing the arithmetic unmasked and then checking `result > 0xFF` (or `0xFFFF`) gets you the carry-out for free, instead of manually tracking a 9th/17th bit.
- `Cpu.updateFlags(result, size)` generalizes N/Z across both 8-bit and 16-bit destinations with one parameterized mask/shift.

**The condition-code register is both "eight separate fields" and "one packed byte," on demand.**
Each flag (`E,F,H,I,N,Z,V,C`) is its own field on `Cpu` — convenient for binding directly to GUI labels and for flag logic that only touches one or two flags. `getCCR()`/`setCCR()` pack/unpack that state into a real 8-bit CCR value whenever an instruction needs to treat it as one register (`PSHS`/`PULS` pushing/pulling CCR as a unit, `TFR`/`EXG` moving it via register code `0xA`).

**`TFR`/`EXG`/`PSHx`/`PULx` are generic instead of hardcoded per register pair.**
`getRegisterValue`/`setRegisterValue` map the 6809's real 4-bit register-select codes (`0=D, 1=X, 2=Y, 3=U, 4=S, 5=PC, 8=A, 9=B, A=CCR, B=DP`) onto the right field. `TFR` becomes "split the postbyte into two nibbles, get from source code, set to dest code" — a few lines instead of a combinatorial table of register-pair cases. `EXG` reuses the exact same decode and just swaps both ways. `PSHS`/`PULS`/`PSHU`/`PULU` iterate one bitmask against the real postbyte bit layout (`bit7=PC … bit0=CCR`) so any subset of registers is handled by the same loop — including the one asymmetry in the real spec, that `PSHS` pushes `U` on bit 6 while `PSHU` pushes `S` on the same bit (a register can't push itself).

**Addressing-mode math mirrors the datasheet, not a simplification of it.**
Direct-page effective addresses are computed as `(DP << 8) | operand`, so relocating the direct page actually works. The indexed-mode postbyte encoder in `devide()` reconstructs the real MC6809 postbyte table (5-bit constant offsets, 8/16-bit constant offsets, accumulator offsets, auto increment/decrement by 1 or 2, PC-relative) from the operand's text form, rather than only supporting a simplified subset.

**Front end and instruction semantics are fully separated.**
`GUI.java` only ever does *dispatch*: figure out the addressing mode from the operand's punctuation, look up the matching `Instr` by mnemonic, call `.execute()`. Every actual computation — every flag update, every memory read/write — lives in `InstrArray`. The GUI doesn't know or care how an instruction works, only how to find it.

**One `Memory` class serves both RAM and ROM.**
`Memory(String title, int startAddress, int size)` derives its RAM/ROM-specific behavior (whether cells are editable) from the title it's given, and `createRAM()`/`createROM()` factory methods hardcode the correct address ranges once so that no other code needs to know `$AC00` is where ROM starts.

---

## Scope notes

A few things are intentionally out of scope for this simulator, since it's meant as a teaching/visualization tool rather than a cycle-accurate hardware clone:

- No interrupt handling — `CWAI` is a stub that logs instead of halting.
- `DAA` (BCD adjust) is present in source but disabled — BCD arithmetic isn't exercised by the target programs.
- Execution steps through the *source program* line by line rather than fetching from ROM at `PC`; the ROM view exists to show what a real assembler would emit, but isn't itself what's being executed.
