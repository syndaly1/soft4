package bridge.simple.abstraction;

import bridge.simple.implementor.Sender;

public class AlertNotification extends Notification {
    public AlertNotification(Sender sender) {
        super(sender);
    }

    @Override
    public void notify(String title, String body) {
        sender.send("ALERT: " + title, body);
    }
}
