package notifications;

import enums.NotificationType;
import model.User;

public class MobileAppNotification extends Notification {
    private final String deviceToken;
    private final String title;
    private final String priority;

    public MobileAppNotification(String code, User recipient, String message, NotificationType type,
                                 String deviceToken, String title, String priority) {
        super(code, recipient, message, type);
        this.deviceToken = deviceToken;
        this.title = title;
        this.priority = priority;
    }

    @Override
    public void send() {
        System.out.println("Enviando notificacion a la aplicacion movil...");
        System.out.println("Token dispositivo: " + deviceToken);
        System.out.println("Titulo: " + title);
        System.out.println("Prioridad: " + priority);
        System.out.println("Mensaje push: " + getMessage());
        markAsSent();
    }

    @Override
    protected String getChannelName() {
        return "Aplicacion movil";
    }

    @Override
    protected void showSpecificDetails() {
        System.out.println("Token dispositivo: " + deviceToken);
        System.out.println("Titulo: " + title);
        System.out.println("Prioridad: " + priority);
    }

    @Override
    public String toString() {
        return "MobileAppNotification{code='" + getCode() + "', title='" + title + "'}";
    }
}
