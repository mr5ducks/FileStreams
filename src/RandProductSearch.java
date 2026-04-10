import javax.swing.*;
import java.awt.*;
import java.io.RandomAccessFile;
public class RandProductSearch extends JFrame
{
JTextField searchField = new JTextField(20);
JTextArea outputArea = new JTextArea(10,30);
public RandProductSearch()
{
setTitle("Product Search");
setSize(400,300);
setLayout(new FlowLayout());
JButton searchBtn = new JButton("Search");
add(new JLabel("Search Name:"));
add(searchField);
add(searchBtn);
add(new JScrollPane(outputArea));
searchBtn.addActionListener(e -> search());
setVisible(true);
}
private void search()
{
outputArea.setText("");
try
{
RandomAccessFile file = new RandomAccessFile("products.dat", "r");
long numRecords = file.length() / Product.RECORD_SIZE;
for(int i = 0; i < numRecords; i++)
{
file.seek(i * Product.RECORD_SIZE);
Product p = Product.readFromFile(file);
if(p.getName().toLowerCase().contains(searchField.getText().toLowerCase()))
{
outputArea.append(p.toString() + "\n");
}
}
file.close();
}
catch(Exception ex)
{
outputArea.setText("Error: " + ex.getMessage());
}
}
public static void main(String[] args)
{
new RandProductSearch();
}
}