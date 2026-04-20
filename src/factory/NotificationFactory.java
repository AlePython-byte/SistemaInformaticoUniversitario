package factory;

import enums.NotificationChannel;
import enums.NotificationType;
import model.User;
import notifications.EmailNotification;
import notifications.MobileAppNotification;
import notifications.Notification;
import notifications.SmsNotification;

import java.util.EnumMap;
import java.util.Map;

public class NotificationFactory {
    private static final String INSTITUTIONAL_SENDER = "notificaciones@universidad.edu";
    private static final String SMS_CARRIER = "Operador Universitario";
    private static final int SMS_LIMIT = 160;

    private final Map<NotificationChannel, NotificationCreator> creators;

    public NotificationFactory() {
        this.creators = new EnumMap<>(NotificationChannel.class);
        creators.put(NotificationChannel.EMAIL, this::createEmailNotification);
        creators.put(NotificationChannel.SMS, this::createSmsNotification);
        creators.put(NotificationChannel.MOBILE_APP, this::createMobileAppNotification);
    }

    // Factory Method: clients ask the factory for a notification without knowing the concrete class.
    public Notification createNotification(NotificationChannel channel, String code, User user,
                                           String message, NotificationType type) {
        NotificationCreator creator = creators.get(channel);

        if (creator == null) {
            throw new IllegalArgumentException("Canal de notificacion no soportado: " + channel);
        }

        return creator.create(code, user, message, type);
    }

    private Notification createEmailNotification(String code, User user, String message, NotificationType type) {
        return new EmailNotification(
                code,
                user,
                message,
                type,
                user.getEmail(),
                getSubject(type),
                INSTITUTIONAL_SENDER
        );
    }

    private Notification createSmsNotification(String code, User user, String message, NotificationType type) {
        return new SmsNotification(
                code,
                user,
                message,
                type,
                user.getPhone(),
                SMS_CARRIER,
                SMS_LIMIT
        );
    }

    private Notification createMobileAppNotification(String code, User user, String message, NotificationType type) {
        return new MobileAppNotification(
                code,
                user,
                message,
                type,
                user.getAppToken(),
                getTitle(type),
                getPriority(type)
        );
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

    @FunctionalInterface
    private interface NotificationCreator {
        Notification create(String code, User user, String message, NotificationType type);
    }
}
