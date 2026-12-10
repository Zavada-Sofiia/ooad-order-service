package ua.edu.ucu.apps.orders.mail;

public class GiftMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String gift = client.getAge() < 18 ? "a box of chocolates" : "a bottle of wine";
        String body = MailTemplate.greeting(client) + "\n\nWe have a gift for you: " + gift + " with your next order.";
        return new Mail(client.getEmail(), "A gift for you", body);
    }
}
