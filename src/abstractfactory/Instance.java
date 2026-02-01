package abstractfactory;

public interface Instance {
    enum Capacity {micro,small,large}
    void start();
    void attachShortage(Storage storage);
    void stop();
}
