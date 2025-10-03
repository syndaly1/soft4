package bridge.simple.implementor;

public class SmsSender implements Sender {
    @Override
    public void send(String title, String body) {
        System.out.println("SMS   => " + title + " | " + body);
    }
}
