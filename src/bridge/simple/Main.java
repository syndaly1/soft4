package bridge.simple;

import bridge.simple.abstraction.AlertNotification;
import bridge.simple.abstraction.Notification;
import bridge.simple.abstraction.PromoNotification;
import bridge.simple.implementor.EmailSender;
import bridge.simple.implementor.Sender;
import bridge.simple.implementor.SmsSender;

public class Main {
    public static void main(String[] args) {
        Sender email = new EmailSender();
        Sender sms   = new SmsSender();

        Notification alertEmail = new AlertNotification(email);
        Notification alertSms   = new AlertNotification(sms);
        Notification promoEmail = new PromoNotification(email);

        alertEmail.notify("Server down", "Check logs");
        alertSms.notify("Balance low", "Top up account");
        promoEmail.notify("Sale 50%", "Today only");
    }
}
