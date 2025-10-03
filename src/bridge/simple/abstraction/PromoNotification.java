package bridge.simple.abstraction;

import bridge.simple.implementor.Sender;

public class PromoNotification extends Notification {
    public PromoNotification(Sender sender) {
        super(sender);
    }

    @Override
    public void notify(String title, String body) {
        sender.send("PROMO: " + title, body);
    }
}
