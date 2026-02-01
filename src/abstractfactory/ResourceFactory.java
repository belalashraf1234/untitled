package abstractfactory;

public interface ResourceFactory {
    Instance CreateInstance(Instance.Capacity capacity);
    Storage CreateStorage(int capMib);

}
