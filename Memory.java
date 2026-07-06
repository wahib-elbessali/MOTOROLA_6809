package MOTO6809;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Memory {

    private JFrame memoryFrame;
    private JTable memoryTable;
    private DefaultTableModel tableModel;
    private String[] memory;
    private int startAddress;
    private boolean updatingValue = false;
    private boolean isRAM;

    
    public Memory(String title, int startAddress, int size) {
        this.startAddress = startAddress;
        this.isRAM = title.equals("RAM");

        memory = new String[size];
        for (int i = 0; i < memory.length; i++) {
            memory[i] = "";
        }


        memoryFrame = new JFrame(title);
        memoryFrame.setSize(250, 400);
        memoryFrame.setUndecorated(false);
        memoryFrame.setResizable(false);
        memoryFrame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        memoryFrame.setLayout(new BorderLayout());
        memoryFrame.getContentPane().setBackground(new Color(163, 180, 168));

        tableModel = new DefaultTableModel(0, 2) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return isRAM && column == 1;
            }
        };

        tableModel.addTableModelListener(e -> {
            if (updatingValue) return;

            int row = e.getFirstRow();
            int column = e.getColumn();

            if (column == 1 && isRAM) {
                String newValue = (String) tableModel.getValueAt(row, column);
                int address = startAddress + row;

                if (newValue.isEmpty()) {
                    return;
                }

                if (isValidHex(newValue)) {

                    memory[row] = newValue.toUpperCase();
                } else {

                    JOptionPane.showMessageDialog(memoryFrame, "Invalid hex value", "Error", JOptionPane.ERROR_MESSAGE);
                    updatingValue = true; 
                    tableModel.setValueAt(memory[row], row, column);
                    updatingValue = false;
                }
            }
        });


        memoryTable = new JTable(tableModel);
        memoryTable.getTableHeader().setVisible(false);

        DefaultTableCellRenderer customRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel cell = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                cell.setHorizontalAlignment(JLabel.CENTER);
                cell.setBackground(new Color(163, 180, 168));
                cell.setForeground(new Color(61, 91, 70));
                cell.setFont(cell.getFont().deriveFont(Font.BOLD));
                return cell;
            }
        };

        memoryTable.setDefaultRenderer(Object.class, customRenderer);
        memoryTable.setShowGrid(true);
        memoryTable.setGridColor(new Color(61, 91, 70));
        memoryTable.setRowHeight(30);
        memoryTable.getColumnModel().getColumn(0).setPreferredWidth(15);
        memoryTable.getColumnModel().getColumn(1).setPreferredWidth(15);
        refreshTable();

        JScrollPane scrollPane = new JScrollPane(memoryTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        memoryFrame.getContentPane().add(scrollPane, BorderLayout.CENTER);
        memoryFrame.setVisible(false);
    }

    public void updateMemory(int address, String content) {
        if (address >= startAddress && address < startAddress + memory.length) {
            memory[address - startAddress] = String.format("%02X", Integer.parseInt(content, 16)).toUpperCase();
            refreshTable();
        } else {
            System.err.println("Invalid address: " + address);
        }
    }

    public String getValueFromMemory(int address) {
        if (address >= startAddress && address < startAddress + memory.length) {
            return memory[address - startAddress];
        } else {
            System.err.println("Invalid address: " + address);
            return null;
        }
    }

    public void clearMemory() {
        for (int i = 0; i < memory.length; i++) {
            memory[i] = "00";
        }
        refreshTable();
    }

    void refreshTable() {
        tableModel.setRowCount(0);
        for (int i = 0; i < memory.length; i++) {
            tableModel.addRow(new Object[]{String.format("%04X", startAddress + i), memory[i]});
        }
    }

    public void showhide() {
        memoryFrame.setVisible(!memoryFrame.isVisible());
    }

    private boolean isValidHex(String value) {
        return value.matches("^[0-9A-Fa-f]{2}$");
    }

    public static Memory createRAM() {
        return new Memory("RAM", 0x00, 0xAC00);
    }

    public static Memory createROM() {
        return new Memory("ROM", 0xAC00, 0xFFFF - 0xAC00 + 1);
    }
}
