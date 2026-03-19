package asados_pipes_backend.service;

import asados_pipes_backend.entity.Menu;
import asados_pipes_backend.entity.Pedido;
import asados_pipes_backend.entity.PedidoDetalle;
import asados_pipes_backend.repository.MenuRepository;
import asados_pipes_backend.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final MenuRepository menuRepository;

    public PedidoService(PedidoRepository pedidoRepository, MenuRepository menuRepository) {
        this.pedidoRepository = pedidoRepository;
        this.menuRepository = menuRepository;
    }

    public List<Pedido> obtenerPedidos() {
        return pedidoRepository.findAll();
    }

    // 🔥 MÉTODO NUEVO CORREGIDO
    public Pedido crearPedido(Pedido pedido) {

        double total = 0;

        for (PedidoDetalle detalle : pedido.getDetalles()) {

            Menu menu = menuRepository.findById(detalle.getMenu().getId())
                    .orElseThrow(() -> new RuntimeException("Menu no encontrado"));

            detalle.setMenu(menu);      // asegurar relación correcta
            detalle.setPedido(pedido);  // MUY IMPORTANTE

            total += menu.getPrecio() * detalle.getCantidad();
        }

        pedido.setTotal(total);

        return pedidoRepository.save(pedido);
    }
}