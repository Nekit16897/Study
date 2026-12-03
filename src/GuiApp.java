import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.FileNotFoundException;

public class GuiApp {
    private JPanel mainPanel;
    private JTable table;
    DefaultTableModel model = new DefaultTableModel(4, 3);
    private JButton загрузитьButton;
    private JButton сохранитьButton;
    private JButton выполнитьButton;
    private JButton строкаButton;
    private JButton столбецButton1;
    private JButton строкаButton1;
    private JButton столбецButton;
    int[][] tabel;


    public GuiApp() {

        выполнитьButton.addActionListener(e->{

            if (isGood()){
                tabel = readTable();
                tabel = task8.solution(tabel);
                writeTable(tabel);
            }


        });
        сохранитьButton.addActionListener(e->{
            try {
                if(isGood())
                    task8.writeArrayToFile("output.txt",tabel);
            } catch (FileNotFoundException ex) {
                throw new RuntimeException(ex);
            }


        });
        загрузитьButton.addActionListener(e->{
            try {
                int[][] tablo = task8.readArrayFromFile("input.txt");
                writeTable(tablo);
            } catch (FileNotFoundException ex) {
                throw new RuntimeException(ex);
            }



        });

        table.setModel(model);
        строкаButton.addActionListener(e -> {
            model.setRowCount(model.getRowCount() + 1);
        });

        строкаButton1.addActionListener(e -> {
            if (model.getRowCount() > 1) {
                model.setRowCount(model.getRowCount() - 1);
            }
        });

        столбецButton.addActionListener(e -> {
            model.setColumnCount(model.getColumnCount() + 1);
        });

        столбецButton1.addActionListener(e -> {
            if (model.getColumnCount() > 1) {
                model.setColumnCount(model.getColumnCount() - 1);
            }
        });

    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Супер хайповая программа");
        frame.setContentPane(new GuiApp().mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setVisible(true);
    }

    private int[][] readTable() {
        int rows = model.getRowCount();
        int cols = model.getColumnCount();
        int[][] arr = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                Object value = model.getValueAt(i, j);
                arr[i][j] = Integer.parseInt(value.toString());
            }
        }
        return arr;
    }

    private void writeTable(int[][] arr) {
        model.setRowCount(arr.length);
        model.setColumnCount(arr[0].length);

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                model.setValueAt(arr[i][j], i, j);
            }
        }
    }
    public boolean isGood(){
        boolean good=true;
        for(int i=0;i<model.getRowCount();i++){
            for(int j=0;j<model.getColumnCount();j++){
                if (model.getValueAt(i,j)==null) good=false;
            }

        }
        return good;
    }
}
