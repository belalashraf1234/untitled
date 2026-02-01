package abstractfactory;

public class S3Storage implements Storage {
    public S3Storage(int capacitymib) {
        System.out.println("S3 Storage"+capacitymib);

    }
    @Override
    public String getId() {
        return "S31";
    }

    @Override
    public String toString() {
        return "S3Storage";
    }

}
