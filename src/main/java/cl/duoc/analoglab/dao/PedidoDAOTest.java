
package cl.duoc.analoglab.dao;

import cl.duoc.analoglab.model.*;

public class PedidoDAOTest {

    public static void main(String[] args) {

        MaterialFotograficoDAOInterface materialDAO =
                new MaterialFotograficoDAO();

        PedidoDAO pedidoDAO = new PedidoDAO(materialDAO);

        try {

            System.out.println("=== CLIENTES ===");
            pedidoDAO.listarClientes().forEach(cliente ->
                    System.out.println(cliente.getIdCliente() + " - " + cliente.getNombre())
            );

            System.out.println("\n=== SERVICIOS ===");
            pedidoDAO.listarServicios().forEach(servicio ->
                    System.out.println(servicio.getNombre() + " - $" + servicio.getPrecio())
            );

            System.out.println("\n=== MATERIALES DISPONIBLES ===");
            pedidoDAO.listarMaterialesDisponibles().forEach(material ->
                    System.out.println(material.getIdMaterial() + " - " + material.getMarca())
            );

            System.out.println("\n=== PEDIDOS ===");
            pedidoDAO.listarPedidos().forEach(pedido ->
                    System.out.println(
                            "Pedido #" + pedido.getIdPedido()
                                    + " | Cliente: " + pedido.getCliente().getNombre()
                                    + " | Estado: " + pedido.getEstado()
                    )
            );

        } catch (Exception e) {
            System.out.println("Error al probar PedidoDAO:");
            e.printStackTrace();
        }
    }
}
