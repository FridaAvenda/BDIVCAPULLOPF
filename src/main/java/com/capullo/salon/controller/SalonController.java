package com.capullo.salon.controller;

import com.capullo.salon.model.*;
import com.capullo.salon.service.SalonService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class SalonController {

    private final SalonService service;

    public SalonController(SalonService service) {
        this.service = service;
    }

    // --- INSUMOS ---
    @GetMapping("/")
    public String index(@RequestParam(required = false) String nombre,
                        @RequestParam(required = false) Integer stockMax,
                        @RequestParam(required = false) String editId,
                        Model model) {
        model.addAttribute("insumos", service.listarInsumos(nombre, stockMax));
        model.addAttribute("nuevoInsumo", editId != null ? service.obtenerInsumo(editId) : new Insumo());
        return "index";
    }

    @PostMapping("/insumos/guardar")
    public String guardarInsumo(@ModelAttribute Insumo insumo, RedirectAttributes attr) {
        try {
            service.guardarInsumo(insumo);
            attr.addFlashAttribute("exito", "Insumo guardado correctamente.");
        } catch (Exception e) {
            attr.addFlashAttribute("error", "Error: Verifica que el nombre del insumo no esté duplicado.");
        }
        return "redirect:/";
    }

    @GetMapping("/insumos/eliminar/{id}")
    public String eliminarInsumo(@PathVariable String id, RedirectAttributes attr) {
        service.eliminarInsumo(id);
        attr.addFlashAttribute("exito", "Insumo eliminado.");
        return "redirect:/";
    }

    // --- SERVICIOS ---
    @GetMapping("/servicios")
    public String servicios(@RequestParam(required = false) String categoria,
                            @RequestParam(required = false) String editId,
                            Model model) {
        model.addAttribute("servicios", service.listarServicios(categoria));
        Servicio srv = editId != null ? service.obtenerServicio(editId) : new Servicio();
        String insumosStr = srv.getInsumos().stream().map(InsumoRequerido::getNombre).collect(Collectors.joining(", "));
        model.addAttribute("nuevoServicio", srv);
        model.addAttribute("insumosTexto", insumosStr);
        return "servicios";
    }

    @PostMapping("/servicios/guardar")
    public String guardarServicio(@ModelAttribute Servicio servicio,
                                  @RequestParam String insumosTexto,
                                  RedirectAttributes attr) {
        if (insumosTexto != null && !insumosTexto.isBlank()) {
            List<InsumoRequerido> lista = Arrays.stream(insumosTexto.split(","))
                .map(nombre -> new InsumoRequerido(nombre.trim(), 1))
                .toList();
            servicio.setInsumos(lista);
        }
        service.guardarServicio(servicio);
        attr.addFlashAttribute("exito", "Servicio guardado correctamente.");
        return "redirect:/servicios";
    }

    @GetMapping("/servicios/eliminar/{id}")
    public String eliminarServicio(@PathVariable String id, RedirectAttributes attr) {
        service.eliminarServicio(id);
        attr.addFlashAttribute("exito", "Servicio eliminado.");
        return "redirect:/servicios";
    }

    // --- PERSONAL ---
    @GetMapping("/personal")
    public String personal(@RequestParam(required = false) String turno,
                           @RequestParam(required = false) String editId,
                           Model model) {
        model.addAttribute("listaPersonal", service.listarPersonal(turno));
        model.addAttribute("nuevoPersonal", editId != null ? service.obtenerPersonal(editId) : new Personal());
        return "personal";
    }

    @PostMapping("/personal/guardar")
    public String guardarPersonal(@ModelAttribute Personal personal, RedirectAttributes attr) {
        try {
            service.guardarPersonal(personal);
            attr.addFlashAttribute("exito", "Personal guardado correctamente.");
        } catch (Exception e) {
            attr.addFlashAttribute("error", "Error: El teléfono ya está registrado.");
        }
        return "redirect:/personal";
    }

    @GetMapping("/personal/eliminar/{id}")
    public String eliminarPersonal(@PathVariable String id, RedirectAttributes attr) {
        service.eliminarPersonal(id);
        attr.addFlashAttribute("exito", "Registro eliminado.");
        return "redirect:/personal";
    }

    // --- ESTADÍSTICAS ---
    @GetMapping("/estadisticas")
    public String estadisticas(Model model) {
        model.addAttribute("stats", service.obtenerEstadisticasServicios());
        return "estadisticas";
    }
}
