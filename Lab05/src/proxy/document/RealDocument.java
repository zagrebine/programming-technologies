package proxy.document;

public class RealDocument implements Document {
    private final String filename;

    public RealDocument(String filename) {
        this.filename = filename;
    }

    @Override
    public void display() {
        System.out.println("Открыт документ: " + filename);
    }
}