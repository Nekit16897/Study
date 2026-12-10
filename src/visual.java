import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

public class visual {
    private JPanel mainPanel;
    private JTable table1;
    private JButton добавитьСтолбецButton;
    private JTextField textField1;
    private JButton решитьButton;
    private JButton записатьВФайлButton;
    private JButton вставитьИзФайлаButton;
    private String n;
    DefaultTableModel model = new DefaultTableModel(1,5);

    public visual(){

        table1.setModel(model);
        вставитьИзФайлаButton.addActionListener(e->{
            try {
                List<Integer> temp = task.readFromFile("test.txt");
                writeToTable(temp);
            } catch (FileNotFoundException ex) {
                throw new RuntimeException(ex);
            }
        });
        записатьВФайлButton.addActionListener(e -> {
            List<Integer> temp = readArray();
            try {
                task.writeToFile(temp,"out.txt");
            } catch (FileNotFoundException ex) {
                throw new RuntimeException(ex);
            }

        });
        добавитьСтолбецButton.addActionListener(e->{
            model.setColumnCount(model.getColumnCount()+1);
        });
        textField1.addActionListener(e -> {
            n=textField1.getText();
        });
        решитьButton.addActionListener(e->{
            List<Integer> temp = readArray();
            List<Integer> correct = task.createNewList(temp,Integer.parseInt(n));
            writeToTable(correct);

        });

    }

    public static void main() {
        JFrame frame = new JFrame();
        frame.setContentPane(new visual().mainPanel);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setSize(800,600);
        frame.setVisible(true);
    }
    public List<Integer> readArray(){
        List<Integer> res = new ArrayList<>();
        for(int i=0;i<model.getColumnCount();i++){
            res.add(Integer.parseInt(model.getValueAt(0,i).toString()));
        }
        return res;

    }
    public void writeToTable(List<Integer> arr){
        model.setColumnCount(arr.size());
        for(int i=0;i< arr.size();i++){
            model.setValueAt(arr.get(i),0,i);
        }
    }
}
