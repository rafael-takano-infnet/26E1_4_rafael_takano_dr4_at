package br.infnet.refatoracao.q5;

public class NotificationService {

    public void notifyUser(NotificationChannel channel, String message) {
        channel.send(message);
    }
}
