package notifications;

import enums.NotificationType;
import model.User;

public class SmsNotification extends Notification {
    private final String phoneNumber;
    private final String carrier;
    private final int characterLimit;

    public SmsNotification(String code, User recipient, String message, NotificationType type,
                           String phoneNumber, String carrier, int characterLimit) {
        super(code, recipient, message, type);
        this.phoneNumber = phoneNumber;
        this.carrier = carrier;
        this.characterLimit = characterLimit;
    }

    @Override
    public void send() {
        System.out.println("Enviando mensaje de texto...");
        System.out.println("Operador: " + carrier);
        System.out.println("Numero: " + phoneNumber);
        System.out.println("Limite de caracteres: " + characterLimit);

        if (getMessage().length() <= characterLimit) {
            System.out.println("Contenido SMS: " + getMessage());
            markAsSent();
        } else {
            System.out.println("No se pudo enviar: el mensaje supera el limite de caracteres.");
            markAsFailed();
        }
    }

    @Override
    protected String getChannelName() {
        return "Mensaje de texto";
    }

    @Override
    protected void showSpecificDetails() {
        System.out.println("Numero telefono: " + phoneNumber);
        System.out.println("Operador: " + carrier);
        System.out.println("Limite caracteres: " + characterLimit);
    }

    @Override
    public String toString() {
        return "SmsNotification{code='" + getCode() + "', phoneNumber='" + phoneNumber + "'}";
    }
}
