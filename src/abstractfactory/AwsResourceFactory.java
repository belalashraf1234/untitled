package abstractfactory;

public class AwsResourceFactory implements ResourceFactory
{


    @Override
    public Instance CreateInstance(Instance.Capacity capacity) {
        return new Ec2Instance(capacity);
    }

    @Override
    public Storage CreateStorage(int capMib) {
        return new S3Storage(capMib);
    }
}
