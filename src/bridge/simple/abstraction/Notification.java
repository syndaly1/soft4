package bridge.simple.abstraction;

import bridge.simple.implementor.Sender;

public abstract class Notification {
    protected final Sender sender;

    protected Notification(Sender sender) {
        this.sender = sender;
    }

    public abstract void notify(String title, String body);
}
