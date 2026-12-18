package org.example.CREATIONALPATTERNS;


//Requirements
//
//Create a Notification interface with a send(String msg) method.
//Create three implementations: EmailNotification, SmsNotification and PushNotification. Each prints its own message.
//Create a NotificationFactory that returns the right Notification for a given type. Use an enum (NotificationType) for the type, not a string.
//NotificationService must depend only on the Notification interface and the factory. It must not contain new EmailNotification() or any other concrete class name.
//        In main, send one message by Email and one by SMS using the same NotificationService.


interface Notification{
    void send(String message);
}

class EmailNotification implements Notification {

    @Override
    public void send(String message) {
        System.out.println("Sending email notification .... " + message);
    }
}

class SmsNotification implements Notification {

    @Override
    public void send(String message) {
        System.out.println("Sending sms notification .... " + message);
    }
}

class PushNotification implements Notification {

    @Override
    public void send(String message ) {
        System.out.println("Sending push notification .... " + message);
    }
}

class WhatsAppNotification implements Notification {

    @Override
    public void send(String message ) {
        System.out.println("Sending whatsapp notification .... " + message);
    }
}

class NotificationFactory{

    public Notification create(String mode){
        if(mode.equals("email")){
            return new EmailNotification();
        }else if(mode.equals("sms")){
            return new SmsNotification();
        }
        else if(mode.equals("whatsapp")){
            return new WhatsAppNotification();
        }
        return new PushNotification();
    }

}

class NotificationService{
    NotificationFactory notificationFactory;

    public NotificationService(NotificationFactory notificationFactory) {
        this.notificationFactory = new NotificationFactory();
    }

    public void sendNotification(String mode , String message){
        Notification notification = notificationFactory.create(mode);
        notification.send(message);
    }
}

public class FactoryPattern {

    static void main(){
        NotificationService notificationService = new NotificationService(new NotificationFactory());
        notificationService.sendNotification("sms" , "dummy message");
    }
}
