package ua.edu.ucu.apps.orders.mail;

public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String body = MailTemplate.greeting(client) + "\n\nHappy birthday! Wishing you a wonderful day full of flowers.";
        return new Mail(client.getEmail(), "Happy birthday!", body);
    }
}
