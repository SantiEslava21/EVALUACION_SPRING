package com.example.evaluacion.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.evaluacion.model.Servicio;
import com.example.evaluacion.service.ServicioService;

import java.util.List;


@RestController
@RequestMapping("/api/servicios")
public class ServicioRestController {

    @Autowired
    private ServicioService servicioService;

    // 🔹 Listar todos los servicios
    @GetMapping
    public List<Servicio> listarServicios() {
        return servicioService.listarTodos();
    }

    @GetMapping("/{id}")
    public Servicio obtenerServicio(@PathVariable Integer id) {
        return servicioService.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado con id: " + id));
    }

    @PostMapping
    public ResponseEntity<String> crearServicio(@RequestBody Servicio servicio) {
        servicioService.guardar(servicio);
        return ResponseEntity.ok("Servicio creado correctamente");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> actualizarServicio(@PathVariable Integer id, @RequestBody Servicio servicioActualizado) {
        Servicio servicio = servicioService.buscarPorId(id).orElseThrow(() ->
                new RuntimeException("Servicio no encontrado con id: " + id));

        servicio.setNombre(servicioActualizado.getNombre());
        servicio.setDescripcion(servicioActualizado.getDescripcion());
        servicio.setPrecio(servicioActualizado.getPrecio());
        servicio.setDuracion(servicioActualizado.getDuracion());
      
        servicioService.guardar(servicio);
        return ResponseEntity.ok("Servicio actualizado correctamente");
    }


    // 🔹 Eliminar un servicio
    @DeleteMapping("/{id}")
    public void eliminarServicio(@PathVariable Integer id) {
        servicioService.eliminar(id);
    }
}
