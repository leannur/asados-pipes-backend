package asados_pipes_backend.controller;

import asados_pipes_backend.entity.Menu;
import asados_pipes_backend.service.MenuService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/menus")
@CrossOrigin
public class MenuController {

    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @GetMapping
    public List<Menu> obtenerMenus() {
        return menuService.obtenerMenus();
    }

    @PostMapping
    public Menu guardarMenu(@RequestBody Menu menu) {
        return menuService.guardarMenu(menu);
    }

    @PutMapping("/{id}")
    public Menu actualizarMenu(@PathVariable Long id, @RequestBody Menu menu) {
        return menuService.actualizarMenu(id, menu);
    }
    @DeleteMapping("/{id}")
    public void eliminarMenu(@PathVariable Long id) {
        menuService.eliminarMenu(id);
    }
}