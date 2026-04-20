package notifications;

import enums.NotificationType;
import model.User;

public class EmailNotification extends Notification {
    private final String destinationEmail;
    private final String subject;
    private final String sender;

    public EmailNotification(String code, User recipient, String message, NotificationType type,
                             String destinationEmail, String subject, String sender) {
        super(code, recipient, message, type);
        this.destinationEmail = destinationEmail;
        this.subject = subject;
        this.sender = sender;
    }

    @Override
    public void send() {
        System.out.println("Enviando correo electronico...");
        System.out.println("De: " + sender);
        System.out.println("Para: " + destinationEmail);
        System.out.println("Asunto: " + subject);
        System.out.println("Contenido: " + getMessage());
        markAsSent();
    }

    @Override
    protected String getChannelName() {
        return "Correo electronico";
    }

    @Override
    protected void showSpecificDetails() {
        System.out.println("Correo destino: " + destinationEmail);
        System.out.println("Asunto: " + subject);
        System.out.println("Remitente: " + sender);
    }

    @Override
    public String toString() {
        return "EmailNotification{code='" + getCode() + "', destinationEmail='" + destinationEmail + "'}";
    }
}
