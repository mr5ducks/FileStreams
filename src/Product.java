import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Objects;
public class Product
{
    private String name;
    private String description;
    private String ID;
    private double cost;
    public static final int NAME_LENGTH = 35;
    public static final int DESC_LENGTH = 75;
    public static final int ID_LENGTH = 6;
    public static final int RECORD_SIZE = (NAME_LENGTH + DESC_LENGTH + ID_LENGTH) * 2 + 8;
    public Product(String name, String description, String ID, double cost)
    {
    this.name = name;
    this.description = description;
    this.ID = ID;
    this.cost = cost;
    }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getID() { return ID; }
    public double getCost() { return cost; }
    public static String padString(String s, int length)
    {
    StringBuilder sb = new StringBuilder(s);
    while (sb.length() < length)
    {
    sb.append(" ");
    }
    return sb.toString();
    }
    public void writeToFile(RandomAccessFile file) throws IOException
    {
    file.writeChars(padString(name, NAME_LENGTH));
    file.writeChars(padString(description, DESC_LENGTH));
    file.writeChars(padString(ID, ID_LENGTH));
    file.writeDouble(cost);
    }
    public static Product readFromFile(RandomAccessFile file) throws IOException
    {
    String name = readString(file, NAME_LENGTH).trim();
    String desc = readString(file, DESC_LENGTH).trim();
    String id = readString(file, ID_LENGTH).trim();
    double cost = file.readDouble();
    return new Product(name, desc, id, cost);
    }
    public static String readString(RandomAccessFile file, int length) throws IOException
    {
    char[] chars = new char[length];
    for (int i = 0; i < length; i++)
    {
    chars[i] = file.readChar();
    }
    return new String(chars);
    }
    @Override
    public String toString()
    {
    return name + " (" + ID + ") - $" + cost + " : " + description;
    }
    @Override
    public boolean equals(Object o)
    {
    if (this == o) return true;
    if (!(o instanceof Product)) return false;
    Product product = (Product) o;
    return ID.equals(product.ID);
    }
    @Override
    public int hashCode()
    {
    return Objects.hash(ID);
    }
}
