package abstractfactory;

public class GoogleResourceFactory implements ResourceFactory {


    @Override
    public Instance CreateInstance(Instance.Capacity capacity) {
        return new GoogleCloudComputingEngine(capacity);
    }

    @Override
    public Storage CreateStorage(int capMib) {
        return new GoogleCloudStorage(capMib);
    }
}
