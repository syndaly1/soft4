package bridge.simple.implementor;

public class EmailSender implements Sender {
    @Override
    public void send(String title, String body) {
        System.out.println("Email => " + title + " | " + body);
    }
}
