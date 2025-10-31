package Service;

import Interface.NotificationInterface;

public class SendEmail implements NotificationInterface {
    @Override
    public void sendNotification() {
        System.out.println("Transfer successful");
        System.out.println("Sending email...");
    }

    @Override
    public void receiveNotification() {
        System.out.println("Transfer successful");
        System.out.println("Receiving email...");
    }
}
