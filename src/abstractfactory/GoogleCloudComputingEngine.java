package abstractfactory;

public class GoogleCloudComputingEngine implements Instance {
    public GoogleCloudComputingEngine(Capacity capacity) {
        System.out.println("Created google cloud computing engine ");

    }
    @Override
    public void start() {
        System.out.println("Starting google cloud computing engine ");
    }

    @Override
    public void attachShortage(Storage storage) {
        System.out.println("Attaching"+storage+"to google cloud computing engine");
    }

    @Override
    public void stop() {
        System.out.println("Stopping google cloud computing engine");
    }

    @Override
    public String toString() {
        return "GoogleCloudComputingEngine";
    }
}
