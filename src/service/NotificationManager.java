package service;

import enums.NotificationType;
import model.User;
import notifications.Notification;

public class NotificationManager {

    public String generateMessage(NotificationType type, User user) {
        return switch (type) {
            case GRADE_PUBLICATION ->
                    "Hola " + user.getName() + ", tus calificaciones ya fueron publicadas en el sistema academico.";
            case TUITION_PAYMENT_REMINDER ->
                    "Hola " + user.getName() + ", recuerda realizar el pago de tu matricula antes de la fecha limite.";
            case CLASS_CANCELLATION ->
                    "Hola " + user.getName() + ", te informamos que una de tus clases fue cancelada. Revisa el calendario academico.";
            case ACADEMIC_EVENT_REGISTRATION_CONFIRMATION ->
                    "Hola " + user.getName() + ", tu inscripcion al evento academico fue confirmada correctamente.";
        };
    }

    public void processDelivery(Notification notification) {
        System.out.println("Resumen antes del envio");
        notification.showSummary();

        System.out.println();
        notification.send();

        System.out.println();
        System.out.println("Resumen despues del envio");
        notification.showSummary();
    }
}
