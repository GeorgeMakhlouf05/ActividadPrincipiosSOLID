public class NotificationFactory {

    public Channel createChannel(String type) {

        if (type.equalsIgnoreCase("email")) {
            return new EmailChannel("smtp.gmail.com");
        }

        if (type.equalsIgnoreCase("sms")) {
            return new SMSChannel("Twilio");
        }

        if (type.equalsIgnoreCase("push")) {
            return new PushNotiChannel("MyApp");
        }

        throw new IllegalArgumentException("Invalid channel type");
    }
}//SRP AND OCP