package Service;

import Interface.NotificationInterface;

public class SendByMobileNumber implements NotificationInterface {
    @Override
    public void sendNotification() {
        System.out.println("Transfer successful");
        System.out.println("Sending mobile number...");
    }

    @Override
    public void receiveNotification() {
        System.out.println("Transfer successful");
        System.out.println("Receiving mobile number...");
    }
}
