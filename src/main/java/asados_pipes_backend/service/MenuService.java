package asados_pipes_backend.service;

import asados_pipes_backend.entity.Menu;
import asados_pipes_backend.entity.MenuProducto;
import asados_pipes_backend.entity.Producto;
import asados_pipes_backend.repository.MenuRepository;
import asados_pipes_backend.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class MenuService {

    private final MenuRepository menuRepository;
    private final ProductoRepository productoRepository;

    public MenuService(MenuRepository menuRepository, ProductoRepository productoRepository) {
        this.menuRepository = menuRepository;
        this.productoRepository = productoRepository;
    }

    public List<Menu> obtenerMenus() {
        return menuRepository.findAll();
    }

    public Menu guardarMenu(Menu menu) {

        Set<Long> productosIds = new HashSet<>();

        for (MenuProducto mp : menu.getMenuProductos()) {

            Long idProducto = mp.getProducto().getId();

            if (productosIds.contains(idProducto)) {
                throw new RuntimeException("Producto duplicado en el menú");
            }

            productosIds.add(idProducto);

            Producto producto = productoRepository.findById(idProducto)
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

            mp.setProducto(producto);
            mp.setMenu(menu);
        }

        return menuRepository.save(menu);
    }

    // 🔥 ESTE ES EL MÉTODO QUE TE FALTABA
    public Menu actualizarMenu(Long id, Menu menuActualizado) {

        Menu menuExistente = menuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Menu no encontrado"));

        menuExistente.setNombre(menuActualizado.getNombre());
        menuExistente.setDescripcion(menuActualizado.getDescripcion());
        menuExistente.setPrecio(menuActualizado.getPrecio());
        menuExistente.setEstado(menuActualizado.getEstado());

        // limpiar lista actual
        menuExistente.getMenuProductos().clear();

        Set<Long> productosIds = new HashSet<>();

        for (MenuProducto mp : menuActualizado.getMenuProductos()) {

            Long idProducto = mp.getProducto().getId();

            if (productosIds.contains(idProducto)) {
                throw new RuntimeException("Producto duplicado en el menú");
            }

            productosIds.add(idProducto);

            Producto producto = productoRepository.findById(idProducto)
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

            MenuProducto nuevo = new MenuProducto();
            nuevo.setProducto(producto);
            nuevo.setCantidad(mp.getCantidad());
            nuevo.setMenu(menuExistente);

            menuExistente.getMenuProductos().add(nuevo);
        }

        return menuRepository.save(menuExistente);
    }
    public void eliminarMenu(Long id) {
        Menu menu = menuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Menu no encontrado"));

        menuRepository.delete(menu);
    }
}