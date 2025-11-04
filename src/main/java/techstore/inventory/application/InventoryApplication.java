package techstore.inventory.application;

// Importaciones de las clases necesarias
// Estas representan los distintos componentes de la arquitectura:
// - Dominio: contiene la lógica de negocio (InventoryService).
// - Infraestructura: implementaciones concretas (EmailNotificationService).
// - Aplicación: orquesta el flujo de ejecución.
import techstore.inventory.domain.repository.InMemoryInventoryRepository;
import techstore.inventory.domain.service.InventoryService;
import techstore.inventory.infrastructure.email.EmailNotificationService;

public class InventoryApplication {

    // Punto de entrada principal del programa.
    // Desde aquí se inicializan los servicios y se ejecuta el flujo completo de la aplicación.
    public static void main(String[] args) {

        // 1️⃣ Se crea una instancia del repositorio en memoria.
        // Este componente se encarga de almacenar los productos del inventario.
        // En una implementación real, este repositorio podría conectarse a una base de datos.
        var inventoryRepository = new InMemoryInventoryRepository();

        // 2️⃣ Se inicializa el servicio de inventario (capa de dominio),
        // el cual usa el repositorio para realizar operaciones sobre los productos.
        var inventoryService = new InventoryService(inventoryRepository);

        // 3️⃣ Se crea la instancia del servicio de notificaciones por correo.
        // Esta clase implementa la interfaz NotificationService
        // y pertenece a la capa de infraestructura.
        var notificationService = new EmailNotificationService();

        // 4️⃣ Se inicializa el servicio de órdenes (capa de aplicación),
        // que coordina la creación de pedidos, validación del stock
        // y envío de confirmaciones al cliente.
        var orderService = new OrderService(inventoryService, notificationService);

        // 5️⃣ Se agregan productos iniciales al inventario.
        // Estos datos simulan el estado inicial del sistema antes de procesar órdenes.
        inventoryService.addProduct("TV", 10);
        inventoryService.addProduct("Laptop", 5);

        // 6️⃣ Se crean dos órdenes de ejemplo.
        // El servicio de órdenes verifica el stock disponible,
        // descuenta las unidades vendidas y envía una notificación al cliente.
        orderService.createOrder("TV", 2, "cliente@techstore.com");
        orderService.createOrder("Laptop", 1, "cliente@techstore.com");

        // 7️⃣ Finalmente, se muestran todas las órdenes registradas en el sistema.
        orderService.displayOrders();
    }
}


