package abstractfactory;

public class GoogleCloudStorage  implements Storage {
    public GoogleCloudStorage(int capacitymib) {
        System.out.println("S3 Storage"+capacitymib);

    }
    @Override
    public String getId() {
        return "gcps1";
    }

    @Override
    public String toString() {
        return "googleCloudStorage";
    }
}
