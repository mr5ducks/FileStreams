import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.RandomAccessFile;
public class RandProductMaker extends JFrame
{
JTextField nameField = new JTextField(20);
JTextField descField = new JTextField(20);
JTextField idField = new JTextField(10);
JTextField costField = new JTextField(10);
JTextField countField = new JTextField(5);
int recordCount = 0;
public RandProductMaker()
{
setTitle("Product Entry");
setSize(400, 300);
setLayout(new GridLayout(6,2));
add(new JLabel("Name:")); add(nameField);
add(new JLabel("Description:")); add(descField);
add(new JLabel("ID:")); add(idField);
add(new JLabel("Cost:")); add(costField);
add(new JLabel("Record Count:")); add(countField);
JButton addBtn = new JButton("Add");
JButton quitBtn = new JButton("Quit");
add(addBtn);
add(quitBtn);
countField.setEditable(false);
addBtn.addActionListener(e -> addRecord());
quitBtn.addActionListener(e -> System.exit(0));
setVisible(true);
}
private void addRecord()
{
try
{
if(nameField.getText().isEmpty() ||
descField.getText().isEmpty() ||
idField.getText().isEmpty() ||
costField.getText().isEmpty())
{
JOptionPane.showMessageDialog(this, "All fields required!");
return;
}

            double cost = Double.parseDouble(costField.getText());

            RandomAccessFile file = new RandomAccessFile("products.dat", "rw");

            file.seek(file.length());

            Product p = new Product(
                    nameField.getText(),
                    descField.getText(),
                    idField.getText(),
                    cost
            );

            p.writeToFile(file);

            recordCount++;
            countField.setText("" + recordCount);

            nameField.setText("");
            descField.setText("");
            idField.setText("");
            costField.setText("");

            file.close();
        }
        catch(Exception ex)
        {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args)
    {
        new RandProductMaker();
    }
}
