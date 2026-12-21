class Notification
{
    protected void sendNotification(String message)
    {
        System.out.println("General notification: "+message);
    }
}
class EmailNotification extends Notification
{
    @Override
    public void sendNotification(String message)
    {
        System.out.println("Email: "+message);
    }
}
class SMSNotification extends Notification
{
    @Override
    public void sendNotification(String message)
    {
        System.out.println("SMS: "+message);
    }
}
class PushNotification extends Notification
{
    @Override
    public void sendNotification(String message)
    {
        System.out.println("Push: "+message);
    }
}
class EmailOverload extends Notification
{
    public void sendNotification(Object message)
    {
        System.out.println("Email Object overload: "+message);
    }
}

class NotificationSystem
{
    static void send(Notification obj)
    {
        obj.sendNotification("Meeting at 10 AM");
    }

    public static void main(String[]args)
    {
        send(new EmailNotification());
        send(new SMSNotification());
        send(new PushNotification());

        Notification obj= new EmailOverload();
        obj.sendNotification("Hello");

        EmailOverload e= new EmailOverload();
        e.sendNotification((Object)"Hello");
    }
}