package abstractfactory;

public class Client {
    private ResourceFactory factory;
    public Client(ResourceFactory factory) {
        this.factory = factory;
    }
    public Instance craeteServer(Instance.Capacity capacity,int storageMib){
        Instance instance=factory.CreateInstance(capacity);
        Storage storage=factory.CreateStorage(storageMib);
        instance.attachShortage(storage);
        return instance;
    }
    public static void main(String[] args) {
        Client aws=new Client(new AwsResourceFactory());
        Instance il= aws.craeteServer(Instance.Capacity.micro,20804);
        il.start();
        il.stop();
    }
}
