/* Louvado seja o Senhor */

// TODO: depois separar em pacotes

import java.util.List;
import java.util.ArrayList;

class Main
{
	public static void main(String[] args) {
    	EmailNotifier email = new EmailNotifier("Email Channel");
		SmsNotifier sms = new SmsNotifier("SMS Channel");
		PushNotifier push = new PushNotifier("Push Channel");
		
		NotificationService service = new NotificationService();
		
		service.register(email);
		service.register(sms);
		service.register(push);
		
		service.broadcast("alice@example.com", "System maintenance at 22:00");
	}
}

interface INotifier
{
    void send(String recipient, String message);    
}

abstract class BaseNotifier implements INotifier
{
    protected final String channelName;
    
    public BaseNotifier(String channelName)
    {
        this.channelName = channelName;
    }
    
    public String getChannelName()
    {
        return channelName;
    }
    
    abstract void doSend(String recipient, String message);
    
    @Override
    public final void send(String recipient, String message) 
    {
        if(recipient == null || recipient == " "){
            throw new IllegalArgumentException("Recipient cannot be null or empty!");
        }
        
        if(message == null || message == " "){
            throw new IllegalArgumentException("Message cannot be null or empty!");
        }
        
        doSend(recipient, message);
        
        System.out.println("[<" + channelName + ">] Message sent to <" + recipient + ">");
    }
}

class EmailNotifier extends BaseNotifier
{
    public EmailNotifier(String channelName)
    {
        super(channelName);    
    }
    
    @Override
    public void doSend(String recipient, String message)
    {
        System.out.println("Sending EMAIL to " + recipient + ": " + message);
    }
}

class SmsNotifier extends BaseNotifier
{
    public SmsNotifier(String channelName)
    {
        super(channelName);    
    }
    
    @Override
    public void doSend(String recipient, String message)
    {
        System.out.println("Sending SMS to " + recipient + ": " + message);
    }
}

class PushNotifier extends BaseNotifier
{
    public PushNotifier(String channelName)
    {
        super(channelName);    
    }
    
    @Override
    public void doSend(String recipient, String message)
    {
        System.out.println("Sending PUSH to " + recipient + ": " + message);
    }
}

class NotificationService
{
    private List<INotifier> notifierList;
    
    public NotificationService()
    {
        notifierList = new ArrayList<>();
    }
    
    public void register(INotifier n)
    {
        notifierList.add(n);
    }
    
    public void broadcast(String recipient, String message)
    {
        for(INotifier n : notifierList) 
        {
            n.send(recipient, message);
        };
    }
}
