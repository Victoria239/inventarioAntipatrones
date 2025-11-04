package techstore.inventory.application;

// Esta interfaz pertenece a la capa de APLICACIÓN.
// Define el contrato que deben seguir todas las clases
// encargadas de enviar notificaciones a los clientes.
// Gracias a esta abstracción, la aplicación no depende
// de implementaciones concretas (como correo, SMS, etc.),
// sino de un contrato general que puede ser implementado
// de múltiples maneras.
public interface NotificationService {

    // Método que define la acción de enviar una confirmación de pedido.
    // Los parámetros son:
    // - email: dirección de correo electrónico del destinatario.
    // - details: texto con los detalles del pedido (producto, cantidad, fecha, etc.).
    //
    // Cualquier clase que implemente esta interfaz
    // (por ejemplo, EmailNotificationService)
    // deberá proporcionar su propia forma de enviar el mensaje.
    void sendOrderConfirmation(String email, String details);
}


