package main;

import enums.NotificationChannel;
import enums.NotificationType;
import factory.NotificationFactory;
import model.User;
import notifications.Notification;
import service.NotificationManager;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        User user1 = new User(
                "U001",
                "Laura Gomez",
                "laura.gomez@universidad.edu",
                "3001234567",
                "token-app-laura-001"
        );

        User user2 = new User(
                "U002",
                "Carlos Perez",
                "carlos.perez@universidad.edu",
                "3107654321",
                "token-app-carlos-002"
        );

        NotificationFactory factory = new NotificationFactory();
        NotificationManager manager = new NotificationManager();

        List<Notification> notifications = new ArrayList<>();

        notifications.add(factory.createNotification(
                NotificationChannel.EMAIL,
                "N-001",
                user1,
                manager.generateMessage(NotificationType.GRADE_PUBLICATION, user1),
                NotificationType.GRADE_PUBLICATION
        ));

        notifications.add(factory.createNotification(
                NotificationChannel.SMS,
                "N-002",
                user2,
                manager.generateMessage(NotificationType.TUITION_PAYMENT_REMINDER, user2),
                NotificationType.TUITION_PAYMENT_REMINDER
        ));

        notifications.add(factory.createNotification(
                NotificationChannel.MOBILE_APP,
                "N-003",
                user1,
                manager.generateMessage(NotificationType.CLASS_CANCELLATION, user1),
                NotificationType.CLASS_CANCELLATION
        ));

        notifications.add(factory.createNotification(
                NotificationChannel.EMAIL,
                "N-004",
                user2,
                manager.generateMessage(NotificationType.ACADEMIC_EVENT_REGISTRATION_CONFIRMATION, user2),
                NotificationType.ACADEMIC_EVENT_REGISTRATION_CONFIRMATION
        ));

        // Polymorphism: each item runs its own send() implementation.
        for (Notification notification : notifications) {
            System.out.println("==================================================");
            manager.processDelivery(notification);
            System.out.println("==================================================");
            System.out.println();
        }
    }
}
