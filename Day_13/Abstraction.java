interface MessageSender {
  void send(String message);
}

class EmailSender implements MessageSender {
  public void send(String message) {
    System.out.println("Email sent: " + message);
  }
}

class SMSSender implements MessageSender {
  public void send(String message) {
    System.out.println("SMS sent: " + message);
  }
}

class NotificationService {
  private final MessageSender sender;

  NotificationService(MessageSender sender) {
    this.sender = sender;
  }

  public void notifyUser(String message) {
    sender.send(message);
  }
}

public class Abstraction {
  public static void main(String[] args) {
    MessageSender email = new EmailSender();
    NotificationService emailService = new NotificationService(email);
    emailService.notifyUser("Welcome to Java!");
    MessageSender sms = new SMSSender();
    NotificationService smsService = new NotificationService(sms);
    smsService.notifyUser("Your OTP is 1234");
  }
}
