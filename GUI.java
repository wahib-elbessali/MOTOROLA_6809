package MOTO6809;

import javax.swing.*;
import javax.swing.border.Border;


import java.awt.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class GUI extends JPanel {

    private JLabel label;
    private JLabel registreA, registreB, registreS, registreU, registreX, registreY, registrePC, registreDP, instLabel;
    private JLabel flagH, flagN, flagZ, flagV, flagC, flagE, flagF, flagI;
    private JTextArea txt;
    String[][] instructions;
    JScrollPane scrollPane;
    int ii=0;
    String savedImg ;
    boolean saved = false;
    private boolean isOriginalImage = true;
    static Memory ram = Memory.createRAM();
    Memory rom = Memory.createROM();
    Cpu cpu = new Cpu();
    DefaultComboBoxModel<String> comboBoxModel;
    JComboBox<String> comboBox;

    public GUI() {
        setLayout(null);
       
        label = new JLabel(new ImageIcon(getClass().getResource("gifBg.gif")));
        label.setBounds(0, 0, 780, 700);
        add(label);
        
        ///////////////////////////////////////////////////////////////////////////////////////////
        registreA = new JLabel("");
        registreA.setFont(new Font("Arial", Font.BOLD, 20));
        registreA.setForeground(Color.WHITE);
        registreA.setBounds(65, 120, 400, 50);
        label.add(registreA);

        registreB = new JLabel("");
        registreB.setFont(new Font("Arial", Font.BOLD, 20));
        registreB.setForeground(Color.WHITE);
        registreB.setBounds(265, 120, 400, 50);
        label.add(registreB);
        
        registreS = new JLabel("");
        registreS.setFont(new Font("Arial", Font.BOLD, 20));
        registreS.setForeground(Color.WHITE);
        registreS.setBounds(65, 462, 400, 50);
        label.add(registreS);
        
        registreU = new JLabel("");
        registreU.setFont(new Font("Arial", Font.BOLD, 20));
        registreU.setForeground(Color.WHITE);
        registreU.setBounds(265, 462, 400, 50);
        label.add(registreU);
        
        registreX = new JLabel("");
        registreX.setFont(new Font("Arial", Font.BOLD, 20));
        registreX.setForeground(Color.WHITE);
        registreX.setBounds(65, 524, 400, 50);
        label.add(registreX);
        
        registreY = new JLabel("");
        registreY.setFont(new Font("Arial", Font.BOLD, 20));
        registreY.setForeground(Color.WHITE);
        registreY.setBounds(265, 524, 400, 50);
        label.add(registreY);
        
        registreDP = new JLabel("");
        registreDP.setFont(new Font("Arial", Font.BOLD, 20));
        registreDP.setForeground(Color.WHITE);
        registreDP.setBounds(65, 587, 400, 50);
        label.add(registreDP);
        
        registrePC = new JLabel("");
        registrePC.setFont(new Font("Arial", Font.BOLD, 20));
        registrePC.setForeground(Color.WHITE);
        registrePC.setBounds(265, 587, 400, 50);
        label.add(registrePC);
        
        flagE = new JLabel("");
        flagE.setFont(new Font("Arial", Font.BOLD, 20));
        flagE.setForeground(Color.WHITE);
        flagE.setBounds(99, 327, 400, 50);
        label.add(flagE);
        
        flagF = new JLabel("");
        flagF.setFont(new Font("Arial", Font.BOLD, 20));
        flagF.setForeground(Color.WHITE);
        flagF.setBounds(125, 327, 400, 50);
        label.add(flagF);
        
        flagH = new JLabel("");
        flagH.setFont(new Font("Arial", Font.BOLD, 20));
        flagH.setForeground(Color.WHITE);
        flagH.setBounds(150, 327, 400, 50);
        label.add(flagH);
        
        flagI = new JLabel("");
        flagI.setFont(new Font("Arial", Font.BOLD, 20));
        flagI.setForeground(Color.WHITE);
        flagI.setBounds(174, 327, 400, 50);
        label.add(flagI);
        
        flagN = new JLabel("");
        flagN.setFont(new Font("Arial", Font.BOLD, 20));
        flagN.setForeground(Color.WHITE);
        flagN.setBounds(200, 327, 400, 50);
        label.add(flagN);
        
        flagZ = new JLabel("");
        flagZ.setFont(new Font("Arial", Font.BOLD, 20));
        flagZ.setForeground(Color.WHITE);
        flagZ.setBounds(226, 327, 400, 50);
        label.add(flagZ);
        
        flagV = new JLabel("");
        flagV.setFont(new Font("Arial", Font.BOLD, 20));
        flagV.setForeground(Color.WHITE);
        flagV.setBounds(250, 327, 400, 50);
        label.add(flagV);
        
        flagC = new JLabel("");
        flagC.setFont(new Font("Arial", Font.BOLD, 20));
        flagC.setForeground(Color.WHITE);
        flagC.setBounds(275, 327, 400, 50);
        label.add(flagC);
        
        instLabel = new JLabel("");
        instLabel.setFont(new Font("Arial", Font.BOLD, 20));
        instLabel.setForeground(Color.WHITE);
        instLabel.setBounds(140, 50, 400, 50);
        label.add(instLabel);
        
        ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        JButton executeButton = new JButton("");
        executeButton.setBounds(452, 416, 127, 45);
        executeButton.addActionListener(e -> {
            if (instructions != null) {
                SwingWorker<Void, Void> worker = new SwingWorker<>() {
                    @Override
                    protected Void doInBackground() throws Exception {
                        int start = ii;
                        int stop = comboBox.getSelectedIndex() == 0 ? instructions.length : comboBox.getSelectedIndex();
                        for (int i = start; i < stop; i++) {
                            try {
                                Thread.sleep(500);
                            } catch (InterruptedException ex) {
                                Thread.currentThread().interrupt();
                                break;
                            }
                            SwingUtilities.invokeLater(() -> step());
                        }
                        return null;
                    }
                };
                worker.execute();
            }
        });
        makeButtonTransparent(executeButton);
        label.add(executeButton);

        
        JButton stepButton = new JButton("");
        stepButton.setBounds(452 + 127 + 17, 416, 127, 45);
        stepButton.addActionListener(e -> {step();});
        makeButtonTransparent(stepButton);
        label.add(stepButton);
        
     
        JButton saveButton = new JButton("");
        saveButton.setBounds(453, 480, 127, 45);
        saveButton.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Save File");

            int userSelection = fileChooser.showSaveDialog(label);
            if (userSelection == JFileChooser.APPROVE_OPTION) {
                File fileToSave = fileChooser.getSelectedFile();
                String fileName = fileToSave.getAbsolutePath();
                if (!fileName.endsWith(".txt")) {
                    fileName += ".txt";
                }
                fileToSave = new File(fileName);
                saveInstructionsToFile(fileToSave);
            }
        });
        makeButtonTransparent(saveButton);
        label.add(saveButton);
        

        JButton loadButton = new JButton("");
        loadButton.setBounds(451 + 127 + 17, 480, 127, 45);
        loadButton.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Load File");
            
            int userSelection = fileChooser.showOpenDialog(label);
            if (userSelection == JFileChooser.APPROVE_OPTION) {
                File fileToLoad = fileChooser.getSelectedFile();
                try (BufferedReader reader = new BufferedReader(new FileReader(fileToLoad))) {
                    StringBuilder content = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        content.append(line).append(System.lineSeparator());
                    }
                    instLabel.setText("");
                    txt.setText(content.toString());
                    savedImg = content.toString(); 
                    saved = true;                  
                    ii = 0; 
                    rom.clearMemory();
                    ram.clearMemory();
                    cpu.clear();
                    updateAll();
                    devide();                   
                    JOptionPane.showMessageDialog(label, "File loaded successfully!");
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(label, "Error loading the file: " + ex.getMessage());
                }
            }
        });
        makeButtonTransparent(loadButton);
        label.add(loadButton);
        
        
        JButton ramButton = new JButton("");
        ramButton.setBounds(453, 543, 127, 45);
        ramButton.addActionListener(e -> {
        ram.showhide();
        });
        makeButtonTransparent(ramButton);
        label.add(ramButton);
        
        JButton romButton = new JButton("");
        romButton.setBounds(453 + 127 + 17, 543, 127, 45);
        romButton.addActionListener(e -> {
        	rom.showhide();
        });
        makeButtonTransparent(romButton);
        label.add(romButton);
        
        
        JDialog comboBoxDialog = new JDialog((Frame) null, "Select an Option", true);
        comboBoxDialog.setSize(200, 150);
        comboBoxDialog.setLayout(null);
        comboBoxModel = new DefaultComboBoxModel<>(new String[]{"None"});
        comboBox = new JComboBox<>(comboBoxModel);
        comboBox.setBounds(20, 30, 150, 30);
        comboBoxDialog.add(comboBox);

        JButton pointButton = new JButton("");
        pointButton.setBounds(453, 605, 127, 45);
        pointButton.addActionListener(e -> {
            comboBoxDialog.setLocationRelativeTo(label);
            comboBoxDialog.setVisible(true);
        });
        makeButtonTransparent(pointButton);
        label.add(pointButton);
        
        
        JButton resetButton = new JButton("");
        resetButton.setBounds(453 + 127 + 17, 605, 127, 45);
        resetButton.addActionListener(e -> {
        	ii = 0; 
            rom.clearMemory();
            ram.clearMemory();
            cpu.clear();
            updateAll();
            devide();
        });
        makeButtonTransparent(resetButton);
        label.add(resetButton);

        ///////////////////////////////////////////////////////////////////////////////////////////////////////////////
        Border border = BorderFactory.createLineBorder(new  Color(163,180,168), 0);
        txt = new JTextArea("");
        txt.setFont(new Font("Courier New", Font.BOLD, 18));
        txt.setForeground(Color.WHITE);
        txt.setBackground(new Color(163,180,168));
        txt.setBorder(border);
        txt.setBounds(450, 75, 260, 250);
        txt.setVisible(false);
        label.add(txt);
        
        scrollPane = new JScrollPane(txt);
        scrollPane.setBorder(border);
        scrollPane.setBounds(450, 75, 260, 250);
        scrollPane.setBackground(new Color(163,180,168,0));
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVisible(false);
        label.add(scrollPane);
        
        

        ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        Timer timer = new Timer(1300, e -> changeBackground());
        timer.setRepeats(false);
        timer.start();
    }

    private void changeBackground() {
        String newImagePath = isOriginalImage
                ? "staticBg.png"
                : "gifBg.gif";

        label.setIcon(new ImageIcon(getClass().getResource(newImagePath)));
        isOriginalImage = !isOriginalImage;

        txt.setText("");
        txt.setVisible(true);
        scrollPane.setVisible(true);
        updateAll();

        label.revalidate();
        label.repaint();
    }

    private void makeButtonTransparent(JButton button) {
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setForeground(Color.WHITE);
    }
    
    private void updateAll() {
    	registreA.setText(padTo2Characters(Integer.toHexString(cpu.A)));
        registreB.setText(padTo2Characters(Integer.toHexString(cpu.B)));
        registreX.setText(padTo4Characters(Integer.toHexString(cpu.X)));
        registreY.setText(padTo4Characters(Integer.toHexString(cpu.Y)));
        registreU.setText(padTo4Characters(Integer.toHexString(cpu.U)));
        registreS.setText(padTo4Characters(Integer.toHexString(cpu.S)));
        registreDP.setText(padTo2Characters(Integer.toHexString(cpu.DP)));
        registrePC.setText(padTo4Characters(Integer.toHexString(cpu.PC)));
        
    	flagE.setText(""+cpu.E);
    	flagF.setText(""+cpu.F);
    	flagH.setText(""+cpu.H);
    	flagI.setText(""+cpu.I);
    	flagN.setText(""+cpu.N);
    	flagZ.setText(""+cpu.Z);
    	flagV.setText(""+cpu.V);
    	flagC.setText(""+cpu.C);

    }
    
    private String padTo2Characters(String hex) {
        return String.format("%02X", Integer.parseInt(hex, 16)).toUpperCase();
    }

    private String padTo4Characters(String hex) {
        return String.format("%04X", Integer.parseInt(hex, 16)).toUpperCase();
    }
    
    private void devide() {
        String[] lines = txt.getText().split("\n");
        String[][] result = new String[lines.length][];
        
        instLabel.setText(lines[0]);
        comboBoxModel.removeAllElements();
        comboBoxModel.addElement("None");
        for(String line : lines ) {
        	comboBoxModel.addElement(line);
        }
        
        
        for (int i = 0; i < lines.length; i++) {
            result[i] = lines[i].trim().split(" ");
            for (int j = 0; j < result[i].length; j++) {
                result[i][j] = result[i][j].trim();
            }
        }
        instructions = result;
        
        int mmryIndex  = 0xAC00;
        for (String[] line : result) {
        	for (String part : line) {
        		
        		part = part.toUpperCase();
        		
        		if(InstrArray.mnemoInherent.contains(part)) {
        			if(InstrArray.inherent[InstrArray.mnemoInherent.indexOf(part)].opcode > 0xff) {
        				rom.updateMemory(mmryIndex++, ""+Integer.toHexString(InstrArray.inherent[InstrArray.mnemoInherent.indexOf(part)].opcode >> 8));
        				rom.updateMemory(mmryIndex++, ""+Integer.toHexString(InstrArray.inherent[InstrArray.mnemoInherent.indexOf(part)].opcode & 0xff));
        			}
        			else {
        			rom.updateMemory(mmryIndex++, ""+Integer.toHexString(InstrArray.inherent[InstrArray.mnemoInherent.indexOf(part)].opcode));
        			}
        		}
        		else if(InstrArray.mnemoDirect.contains(part) && line[1].contains("<")) {
        			if(InstrArray.direct[InstrArray.mnemoDirect.indexOf(part)].opcode > 0xff) {
        				rom.updateMemory(mmryIndex++, ""+Integer.toHexString(InstrArray.direct[InstrArray.mnemoDirect.indexOf(part)].opcode >> 8));
        				rom.updateMemory(mmryIndex++, ""+Integer.toHexString(InstrArray.direct[InstrArray.mnemoDirect.indexOf(part)].opcode & 0xff));
        			}
        			else {
        			rom.updateMemory(mmryIndex++, ""+Integer.toHexString(InstrArray.direct[InstrArray.mnemoDirect.indexOf(part)].opcode));
        			}
        		}
        		else if(InstrArray.mnemoEtendu.contains(part) && (line[1].contains(">") || line[1].contains("[") )) {
        			if(InstrArray.direct[InstrArray.mnemoDirect.indexOf(part)].opcode > 0xff) {
        				rom.updateMemory(mmryIndex++, ""+Integer.toHexString(InstrArray.etendu[InstrArray.mnemoEtendu.indexOf(part)].opcode >> 8));
        				rom.updateMemory(mmryIndex++, ""+Integer.toHexString(InstrArray.etendu[InstrArray.mnemoEtendu.indexOf(part)].opcode & 0xff));
        			}
        			else {
        			rom.updateMemory(mmryIndex++, ""+Integer.toHexString(InstrArray.etendu[InstrArray.mnemoEtendu.indexOf(part)].opcode));
        			}
        		}
        		else if(InstrArray.mnemoIndexed.contains(part) && line[1].contains(",")) {
        			if(InstrArray.indexed[InstrArray.mnemoIndexed.indexOf(part)].opcode > 0xff) {
        				rom.updateMemory(mmryIndex++, ""+Integer.toHexString(InstrArray.indexed[InstrArray.mnemoIndexed.indexOf(part)].opcode >> 8));
        				rom.updateMemory(mmryIndex++, ""+Integer.toHexString(InstrArray.indexed[InstrArray.mnemoIndexed.indexOf(part)].opcode & 0xff));
        			}
        			else {
        			rom.updateMemory(mmryIndex++, ""+Integer.toHexString(InstrArray.indexed[InstrArray.mnemoIndexed.indexOf(part)].opcode));
        			}
        		}
        		else if(InstrArray.mnemo.contains(part)) {
        			if(InstrArray.instructions[InstrArray.mnemo.indexOf(part)].opcode > 0xff) {
        				rom.updateMemory(mmryIndex++, ""+Integer.toHexString(InstrArray.instructions[InstrArray.mnemo.indexOf(part)].opcode >> 8));
        				rom.updateMemory(mmryIndex++, ""+Integer.toHexString(InstrArray.instructions[InstrArray.mnemo.indexOf(part)].opcode & 0xff));
        			}
        			else {
        			rom.updateMemory(mmryIndex++, ""+Integer.toHexString(InstrArray.instructions[InstrArray.mnemo.indexOf(part)].opcode));
        			}
        		}
        		else {
        			
        			if(part.contains("]")) {part = part.substring(0,part.length()-1);}
        			
        			if(Arrays.asList("PSHS", "PSHU", "PULS", "PULU","TFR", "EXG").contains(line[0])) {
        				if(Arrays.asList("PSHS", "PSHU", "PULS", "PULU").contains(line[0])){
        					String[] emplArray = {"CCR","A","B","DP","X","Y","U","PC"};
                        	ArrayList<String> empl = new ArrayList<String>(Arrays.asList(emplArray));
                        	int operand =0;
                        	for(String reg : part.split(",")) {
                        		if(empl.contains(reg)) {
                        			operand += Math.pow(2, empl.indexOf(reg));
                        		}
                        	}
                        	rom.updateMemory(mmryIndex++, Integer.toHexString(operand));
        				}else if(Arrays.asList("TFR", "EXG").contains(line[0])) {
    						String[] emplArray = { "D", "X", "Y", "U", "S", "PC", "", "", "A", "B", "CCR", "DP" };
    						ArrayList<String> empl = new ArrayList<String>(Arrays.asList(emplArray));
    						int sourceReg = empl.indexOf(part.split(",")[0]);
    		                int destReg = empl.indexOf(part.split(",")[1]);
    						int operand = (sourceReg << 4) | destReg;
    						rom.updateMemory(mmryIndex++, Integer.toHexString(operand));
    					}
        			}else if(part.contains(",")) {
        				String offset = part.split(",")[0];
        				String base = part.split(",")[1];
						int postOctet = 0b10000000;
						
						if(part.contains("--")) {
							postOctet += 0b0011;//PreDec 2
						}else if(part.contains("-")) {
							postOctet += 0b0010;//PreDec 1
						}else if(part.contains("++")) {
							postOctet += 0b0001;//PosInc 2
						}else if(part.contains("+")) {
							postOctet += 0b0000;//PosInc 1
						}else if(offset.equals("")) {
							postOctet += 0b0100;//Dep nul
						}else if(!Arrays.asList("A", "B", "D").contains(offset) && !offset.contains("$")) {
							if(Integer.parseInt(offset,16)<0) {
								postOctet = ((~(-1*Integer.parseInt(offset,16))&0b11111)+1)&0b11111;//Const
							}else {
								postOctet = Integer.parseInt(offset,16)&0b11111;
							}
						}else if(!Arrays.asList("A", "B", "D").contains(offset) && offset.contains("$")){
							if((-128<=Integer.parseInt(offset.substring(1),16))&&(Integer.parseInt(offset.substring(1),16)<=127)) {
								postOctet += 0b1000;//Const 7bit
							}else if((-32768<=Integer.parseInt(offset.substring(1),16))&&(Integer.parseInt(offset.substring(1),16)<=32767)) {
								postOctet += 0b1001;//Const 15bit
							}
						}else if(offset.equals("A")) {
							postOctet += 0b0110;//Acc A
						}else if(offset.equals("B")) {
							postOctet += 0b0101;//Acc B
						}else if(offset.equals("D")) {
							postOctet += 0b1011;//Acc D
						}else if(offset.equals("PC")) {
							if((-128<=cpu.PC)&&(cpu.PC<=127)) {
								postOctet += 0b1000;//PC 7bit
							}else if((-32768<=cpu.PC)&&(cpu.PC<=32767)) {
								postOctet += 0b1001;//PC 15bit
							}
						}
						
						if(base.contains("X")) {
							postOctet += 0b00000000;
						}else if(base.contains("Y")) {
							postOctet += 0b00100000;
						}else if(base.contains("U")) {
							postOctet += 0b01000000;
						}else if(base.contains("S")) {
							postOctet += 0b01100000;
						}
						
						rom.updateMemory(mmryIndex++, Integer.toHexString(postOctet));
						
					}
        			else if(part.substring(2).length()>2) {
        				rom.updateMemory(mmryIndex++, part.substring(2,4));
        				rom.updateMemory(mmryIndex++, part.substring(4));
        			}
        			else {
        				rom.updateMemory(mmryIndex++, part.substring(2));
        			}
        		}
        	}
        }
    }
    

    private void isSaved() {
        if (savedImg == null || !savedImg.trim().equals(txt.getText().trim())) {
            saved = false;
        } else {
            saved = true;
        }
    }

    private void step() {
        isSaved();
        if (saved) {
            if (instructions == null || ii >= instructions.length) {
                JOptionPane.showMessageDialog(label, "No more instructions to execute.");
                return;
            }
            

            try {
                String[] step = instructions[ii++];
                instLabel.setText("");
                if(ii<instructions.length) {
	                for(String s:instructions[ii]) {
	                	instLabel.setText(instLabel.getText()+" "+s);
                }}
                String symbol = "";
                if (step.length >= 2) {
                	symbol = step[1].substring(0,1);
                }
                
                if(symbol.equals("#") && !step[1].contains(",")) {
                	int operand = Integer.parseInt(step[1].substring(2), 16);
                	InstrArray.instructions[InstrArray.mnemo.indexOf(step[0])].execute(cpu, operand);
                }
                else if(symbol.equals("<")) {
                	int operand = Integer.parseInt(step[1].substring(2), 16);
                	InstrArray.direct[InstrArray.mnemoDirect.indexOf(step[0])].execute(cpu, operand);
                }else if(symbol.equals(">")) {
                	int operand = Integer.parseInt(step[1].substring(2), 16);
                	InstrArray.etendu[InstrArray.mnemoEtendu.indexOf(step[0])].execute(cpu, operand);
                }else if(symbol.equals("[")) {
                	int operand = Integer.parseInt(step[1].substring(2,step[1].length()-1), 16);
                	operand = Integer.parseInt(ram.getValueFromMemory(operand), 16) << 8 |  Integer.parseInt(ram.getValueFromMemory(operand+1), 16);
                	InstrArray.etendu[InstrArray.mnemoEtendu.indexOf(step[0])].execute(cpu, operand);
                }
                
                else if(step.length>1) {
	                if(Arrays.asList("PSHS", "PSHU", "PULS", "PULU","TFR", "EXG").contains(step[0])) {
	                	if (Arrays.asList("PSHS", "PSHU", "PULS", "PULU").contains(step[0])) {
							String[] emplArray = { "CCR", "A", "B", "DP", "X", "Y", "U", "PC" };
							ArrayList<String> empl = new ArrayList<String>(Arrays.asList(emplArray));
							int operand = 0;
							for (String reg : step[1].split(",")) {
								if (empl.contains(reg)) {
									operand += Math.pow(2, empl.indexOf(reg));
								}
							}
							InstrArray.instructions[InstrArray.mnemo.indexOf(step[0])].execute(cpu, operand);
						}else if(Arrays.asList("TFR", "EXG").contains(step[0])) {
							String[] emplArray = { "D", "X", "Y", "U", "S", "PC", "", "", "A", "B", "CCR", "DP" };
							ArrayList<String> empl = new ArrayList<String>(Arrays.asList(emplArray));
							int sourceReg = empl.indexOf(step[1].split(",")[0]);
			                int destReg = empl.indexOf(step[1].split(",")[1]);
							int operand = (sourceReg << 4) | destReg;
							InstrArray.instructions[InstrArray.mnemo.indexOf(step[0])].execute(cpu, operand);
						}
	                	
	                }else if(step[1].contains(",")) {
						String baseHolder = step[1].split(",")[1];
						
						//Selecting the Base & decrementing
						if(baseHolder.contains("X")) {
							
							InstrArray.base = "X";
							if(baseHolder.contains("--")) {
								cpu.X = cpu.X-2;
							}else if(baseHolder.contains("-") && baseHolder.length()==2) {
								cpu.X = cpu.X-1;
							}else if(baseHolder.contains("-")) {
								cpu.X = cpu.X-Integer.parseInt(baseHolder.substring(2));
							}
							
						}else if(baseHolder.contains("Y")) {
							
							InstrArray.base = "Y";
							if(baseHolder.contains("--")) {
								cpu.Y = cpu.Y-2;
							}else if(baseHolder.contains("-") && baseHolder.length()==2) {
								cpu.Y = cpu.Y-1;
							}else if(baseHolder.contains("-")) {
								cpu.Y = cpu.Y-Integer.parseInt(baseHolder.substring(2));
							}
							
						}else if(baseHolder.contains("U")) {
							
							InstrArray.base = "U";
							if(baseHolder.contains("--")) {
								cpu.U = cpu.U-2;
							}else if(baseHolder.contains("-") && baseHolder.length()==2) {
								cpu.U = cpu.U-1;
							}else if(baseHolder.contains("-")) {
								cpu.U = cpu.U-Integer.parseInt(baseHolder.substring(2));
							}
							
						}else if(baseHolder.contains("S")) {
							
							InstrArray.base = "S";
							if(baseHolder.contains("--")) {
								cpu.S = cpu.S-2;
							}else if(baseHolder.contains("-") && baseHolder.length()==2) {
								cpu.S = cpu.S-1;
							}else if(baseHolder.contains("-")) {
								cpu.S = cpu.S-Integer.parseInt(baseHolder.substring(2));
							}
						
						}else if(baseHolder.contains("PC")) {
							
							InstrArray.base = "PC";
							if(baseHolder.contains("--")) {
								cpu.PC = cpu.PC-2;
							}else if(baseHolder.contains("-") && baseHolder.length()==2) {
								cpu.PC = cpu.PC-1;
							}else if(baseHolder.contains("-")) {
								cpu.PC = cpu.PC-Integer.parseInt(baseHolder.substring(2));
							}
						}
						
						String offsetHolder = step[1].split(",")[0];
						int offset = 0;
						
						if(offsetHolder.equals("A")) {
							offset = cpu.A;
						}else if(offsetHolder.equals("B")) {
							offset = cpu.B;
						}else if(offsetHolder.equals("D")) {
							offset = cpu.getD();
						}else if(offsetHolder.contains("$")) {
							offset = Integer.parseInt(offsetHolder.substring(1),16);
						}else if(!offsetHolder.equals("")) {
							offset = Integer.parseInt(offsetHolder);
						}
						
						InstrArray.indexed[InstrArray.mnemoIndexed.indexOf(step[0])].execute(cpu, offset);
						
						if(baseHolder.contains("X")) {
							
							if(baseHolder.contains("++")) {
								cpu.X = cpu.X+2;
							}else if(baseHolder.contains("+") && baseHolder.length()==2) {
								cpu.X = cpu.X+1;
							}else if(baseHolder.contains("+")) {
								cpu.X = cpu.X+Integer.parseInt(baseHolder.substring(2));
							}
							
						}else if(baseHolder.contains("Y")) {
							
							InstrArray.base = "Y";
							if(baseHolder.contains("++")) {
								cpu.Y = cpu.Y+2;
							}else if(baseHolder.contains("+") && baseHolder.length()==2) {
								cpu.Y = cpu.Y+1;
							}else if(baseHolder.contains("+")) {
								cpu.Y = cpu.Y+Integer.parseInt(baseHolder.substring(2));
							}
							
						}else if(baseHolder.contains("U")) {
							
							InstrArray.base = "U";
							if(baseHolder.contains("++")) {
								cpu.U = cpu.U+2;
							}else if(baseHolder.contains("+") && baseHolder.length()==2) {
								cpu.U = cpu.U+1;
							}else if(baseHolder.contains("+")) {
								cpu.U = cpu.U+Integer.parseInt(baseHolder.substring(2));
							}
							
						}else if(baseHolder.contains("S")) {
							
							InstrArray.base = "S";
							if(baseHolder.contains("++")) {
								cpu.S = cpu.S+2;
							}else if(baseHolder.contains("+") && baseHolder.length()==2) {
								cpu.S = cpu.S+1;
							}else if(baseHolder.contains("+")) {
								cpu.S = cpu.S+Integer.parseInt(baseHolder.substring(2));
							}
						
						}else if(baseHolder.contains("PC")) {
							
							InstrArray.base = "PC";
							if(baseHolder.contains("++")) {
								cpu.PC = cpu.PC+2;
							}else if(baseHolder.contains("+") && baseHolder.length()==2) {
								cpu.PC = cpu.PC+1;
							}else if(baseHolder.contains("+")) {
								cpu.PC = cpu.PC+Integer.parseInt(baseHolder.substring(2));
							}
						}
					}
                	
						
                	
                }else {
                	InstrArray.inherent[InstrArray.mnemoInherent.indexOf(step[0])].execute(cpu, 0);
                }
                updateAll();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(label, "Error executing instruction at line " + ii + ": " + ex.getMessage());
                System.out.println("Error executing instruction at line " + ii + ": " + ex.getMessage());
            }
        } else {
            JOptionPane.showMessageDialog(label, "Please save the instructions");
        }
    }

    private void saveInstructionsToFile(File fileToSave) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileToSave))) {
            writer.write(txt.getText().replace("\r", "").trim());
            JOptionPane.showMessageDialog(label, "File saved successfully!");
            instLabel.setText("");
            savedImg = txt.getText();
            saved = true;
            ii = 0; 
            rom.clearMemory();
            ram.clearMemory();
            cpu.clear();
            updateAll();
            devide();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(label, "Error saving the file: " + ex.getMessage());
        }
    }



}
