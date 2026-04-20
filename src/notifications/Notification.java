package notifications;

import enums.NotificationStatus;
import enums.NotificationType;
import model.User;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Notification {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final String code;
    private final User recipient;
    private final String message;
    private LocalDateTime sentAt;
    private NotificationStatus status;
    private final NotificationType type;

    protected Notification(String code, User recipient, String message, NotificationType type) {
        this.code = code;
        this.recipient = recipient;
        this.message = message;
        this.type = type;
        this.status = NotificationStatus.PENDING;
    }

    public abstract void send();

    protected abstract String getChannelName();

    protected abstract void showSpecificDetails();

    public void showSummary() {
        System.out.println("Codigo: " + code);
        System.out.println("Tipo: " + getSpanishType());
        System.out.println("Destinatario: " + recipient);
        System.out.println("Mensaje: " + message);
        System.out.println("Fecha de envio: " + getFormattedSentAt());
        System.out.println("Estado: " + getStatusLabel());
        System.out.println("Medio: " + getChannelName());
        showSpecificDetails();
    }

    protected void markAsSent() {
        this.sentAt = LocalDateTime.now();
        this.status = NotificationStatus.SENT;
    }

    protected void markAsFailed() {
        this.sentAt = LocalDateTime.now();
        this.status = NotificationStatus.FAILED;
    }

    private String getFormattedSentAt() {
        return sentAt == null ? "Pendiente de envio" : sentAt.format(DATE_FORMATTER);
    }

    public String getStatusLabel() {
        return switch (status) {
            case PENDING -> "PENDIENTE";
            case SENT -> "ENVIADA";
            case FAILED -> "FALLIDA";
        };
    }

    private String getSpanishType() {
        return switch (type) {
            case GRADE_PUBLICATION -> "PUBLICACION_CALIFICACIONES";
            case TUITION_PAYMENT_REMINDER -> "RECORDATORIO_PAGO_MATRICULA";
            case CLASS_CANCELLATION -> "CANCELACION_CLASE";
            case ACADEMIC_EVENT_REGISTRATION_CONFIRMATION -> "CONFIRMACION_INSCRIPCION_EVENTO";
        };
    }

    public String getCode() {
        return code;
    }

    public User getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public NotificationStatus getStatus() {
        return status;
    }

    public NotificationType getType() {
        return type;
    }
}
