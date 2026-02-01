package solids.DependencyInversionPrinciple;

public class OrderService {
    private NotificationService notificationService;
    public OrderService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }
    public void placeOrder(String message){
        notificationService.sendNotification(message);
    }
}
