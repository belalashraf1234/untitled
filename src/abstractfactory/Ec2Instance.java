package abstractfactory;

public class Ec2Instance extends Instance {
    public Ec2Instance(Capacity capacity) {
        System.out.println("Created Ec2Instance");

    }
    @Override
    public void start() {
        System.out.println("Starting Ec2Instance");
    }

    @Override
    public void attachShortage(Storage storage) {
        System.out.println("Attaching"+storage+"to Ec2Instance");
    }

    @Override
    public void stop() {
        System.out.println("Stopping Ec2Instance");
    }

    @Override
    public String toString() {
        return "Ec2Instance";
    }
}
