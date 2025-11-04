package techstore.inventory.infrastructure.email;

// Importa la interfaz NotificationService ubicada en la capa de aplicación.
// Esta clase forma parte de la capa de infraestructura y representa
// una implementación concreta del servicio de notificaciones (por correo).
import techstore.inventory.application.NotificationService;

// Se utiliza la librería estándar java.util.logging en lugar de System.out.println.
// Esto permite registrar mensajes con distintos niveles de severidad (INFO, WARNING, ERROR, etc.),
// ofreciendo un control más profesional y configurable del registro de eventos.
import java.util.logging.Level;
import java.util.logging.Logger;

// Clase que implementa el envío de notificaciones por correo electrónico.
// Aplica el principio de Inversión de Dependencias (DIP),
// ya que depende de una abstracción (NotificationService) y no de una clase concreta.
public class EmailNotificationService implements NotificationService {

    // Se crea una instancia de Logger asociada a esta clase.
    // El logger permite registrar mensajes en consola, archivos o sistemas de monitoreo.
    private static final Logger LOGGER = Logger.getLogger(EmailNotificationService.class.getName());

    // Sobrescribe el método definido en la interfaz NotificationService.
    // Su propósito es simular el envío de un correo de confirmación de pedido.
    @Override
    public void sendOrderConfirmation(String email, String details) {

        // Se registran los mensajes utilizando diferentes métodos del Logger.
        // Cada línea representa un paso dentro del flujo de notificación.
        LOGGER.info("---------------------------------------------------");
        LOGGER.info("📧 Enviando confirmación de pedido");

        // Uso de placeholders con java.util.logging.
        // El método log permite insertar parámetros dinámicos dentro del mensaje.
        LOGGER.log(Level.INFO, "Destino: {0}", email);
        LOGGER.log(Level.INFO, "Detalles del pedido: {0}", details);

        LOGGER.info("---------------------------------------------------");
    }
}



