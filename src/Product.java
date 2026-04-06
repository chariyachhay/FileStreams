import java.io.IOException;
import java.io.RandomAccessFile;

public class Product {

    private String name;
    private String description;
    private String ID; // removed final so we can read from file
    private double cost;


    public static final int NAME_LENGTH = 35;
    public static final int DESC_LENGTH = 75;
    public static final int ID_LENGTH = 6;

    public Product(String name, String description, String ID, double cost) {
        this.name = name;
        this.description = description;
        this.ID = ID;
        this.cost = cost;
    }


    public Product() {
        this("", "", "", 0.0);
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getID() { return ID; }
    public double getCost() { return cost; }

    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setCost(double cost) { this.cost = cost; }


    private String pad(String str, int length) {
        StringBuilder sb = new StringBuilder(str);
        while (sb.length() < length) {
            sb.append(" ");
        }
        return sb.toString();
    }


    public void writeToFile(RandomAccessFile file) throws IOException {
        file.writeChars(pad(name, NAME_LENGTH));
        file.writeChars(pad(description, DESC_LENGTH));
        file.writeChars(pad(ID, ID_LENGTH));
        file.writeDouble(cost);
    }


    public void readFromFile(RandomAccessFile file) throws IOException {
        char[] nameArr = new char[NAME_LENGTH];
        char[] descArr = new char[DESC_LENGTH];
        char[] idArr = new char[ID_LENGTH];

        for (int i = 0; i < NAME_LENGTH; i++) nameArr[i] = file.readChar();
        for (int i = 0; i < DESC_LENGTH; i++) descArr[i] = file.readChar();
        for (int i = 0; i < ID_LENGTH; i++) idArr[i] = file.readChar();

        name = new String(nameArr).trim();
        description = new String(descArr).trim();
        ID = new String(idArr).trim();
        cost = file.readDouble();
    }

    public String toString() {
        return name + ", " + description + ", ID: " + ID + ", Cost: " + cost;
    }
}