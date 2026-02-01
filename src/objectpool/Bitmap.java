package objectpool;

public class Bitmap implements Image {
    private String fileName;

    public Bitmap(String fileName) {
        this.fileName = fileName;
        loadFromDisk(fileName);
    }

    private void loadFromDisk(String fileName) {
        System.out.println("Loading " + fileName);
    }

    @Override
    public void draw() {
        System.out.println("Drawing " + fileName);
    }

    @Override
    public String getLocation() {
        return fileName;
    }

    @Override
    public void setLocation(String location) {
        this.fileName = location;
    }

    @Override
    public void reset() {
        this.fileName="unksown";
        
    }

   
}
