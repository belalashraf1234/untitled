package solids.DependencyInversionPrinciple;

public class SmSService implements NotificationService {
    @Override
    public void sendNotification(String message){
        System.out.println("Sending SMS: " + message);
    }
}
