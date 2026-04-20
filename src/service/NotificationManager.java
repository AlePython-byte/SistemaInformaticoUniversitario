package service;

import enums.NotificationType;
import model.User;
import notifications.Notification;

public class NotificationManager {
    private static final String LINE = "--------------------------------------------------";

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
        printSection("1. RESUMEN ANTES DEL ENVIO");
        notification.showSummary();

        printSection("2. EJECUCION DEL ENVIO");
        notification.send();

        printSection("3. RESUMEN DESPUES DEL ENVIO");
        notification.showSummary();
        System.out.println("Resultado final: " + notification.getStatusLabel());
    }

    private void printSection(String title) {
        System.out.println(LINE);
        System.out.println(title);
        System.out.println(LINE);
    }
}
