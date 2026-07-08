package Factory_Design_Pattern;
public class FactoryPatternDemo {

    public static void main(String[] args) {

        Notification notification1 =
                NotificationFactory.createNotification("EMAIL");

        notification1.send("Welcome to our application!");

        Notification notification2 =
                NotificationFactory.createNotification("SMS");

        notification2.send("Your OTP is 123456");
    }
}