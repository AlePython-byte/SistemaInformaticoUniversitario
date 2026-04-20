package factory;

import enums.NotificationChannel;
import enums.NotificationType;
import model.User;
import notifications.EmailNotification;
import notifications.MobileAppNotification;
import notifications.Notification;
import notifications.SmsNotification;

public class NotificationFactory {
    private static final String INSTITUTIONAL_SENDER = "notificaciones@universidad.edu";
    private static final String SMS_CARRIER = "Operador Universitario";
    private static final int SMS_LIMIT = 160;

    // Factory Method: centralizes creation according to the selected channel.
    public Notification createNotification(NotificationChannel channel, String code, User user,
                                           String message, NotificationType type) {
        return switch (channel) {
            case EMAIL -> new EmailNotification(
                    code,
                    user,
                    message,
                    type,
                    user.getEmail(),
                    getSubject(type),
                    INSTITUTIONAL_SENDER
            );
            case SMS -> new SmsNotification(
                    code,
                    user,
                    message,
                    type,
                    user.getPhone(),
                    SMS_CARRIER,
                    SMS_LIMIT
            );
            case MOBILE_APP -> new MobileAppNotification(
                    code,
                    user,
                    message,
                    type,
                    user.getAppToken(),
                    getTitle(type),
                    getPriority(type)
            );
        };
    }

    private String getSubject(NotificationType type) {
        return switch (type) {
            case GRADE_PUBLICATION -> "Publicacion de calificaciones";
            case TUITION_PAYMENT_REMINDER -> "Recordatorio de pago de matricula";
            case CLASS_CANCELLATION -> "Aviso de cancelacion de clase";
            case ACADEMIC_EVENT_REGISTRATION_CONFIRMATION -> "Confirmacion de inscripcion a evento";
        };
    }

    private String getTitle(NotificationType type) {
        return switch (type) {
            case GRADE_PUBLICATION -> "Calificaciones disponibles";
            case TUITION_PAYMENT_REMINDER -> "Pago de matricula pendiente";
            case CLASS_CANCELLATION -> "Clase cancelada";
            case ACADEMIC_EVENT_REGISTRATION_CONFIRMATION -> "Inscripcion confirmada";
        };
    }

    private String getPriority(NotificationType type) {
        return switch (type) {
            case TUITION_PAYMENT_REMINDER, CLASS_CANCELLATION -> "ALTA";
            case GRADE_PUBLICATION, ACADEMIC_EVENT_REGISTRATION_CONFIRMATION -> "MEDIA";
        };
    }
}
