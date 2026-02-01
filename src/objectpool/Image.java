package objectpool;

public interface Image extends Poolable {
    void draw();

    String getLocation();

    void setLocation(String location);

}
