package MOTO6809;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
        	
        	InstrArray.createMnemos();
        	
            JFrame frame = new JFrame("MOTO6809_WMH");
            frame.setSize(793, 737);
            frame.setResizable(false);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            
            
            GUI panel = new GUI();            
            frame.add(panel);

            frame.setLocationRelativeTo(null); 
            frame.setVisible(true);
        });

}}

