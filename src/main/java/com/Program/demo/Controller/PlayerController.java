package com.Program.demo.Controller;

import com.Program.demo.Entities.Player;
import com.Program.demo.Service.PlayerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/players")
public class PlayerController {
    private final PlayerService playerService;

    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    @GetMapping
    public ResponseEntity<List<Player>> listarTodos() {
        return ResponseEntity.ok(playerService.getAll());
    }

    @GetMapping("/raza/{stringRaza}")
    public ResponseEntity<List<Player>> listarPorRaza(@PathVariable String stringRaza) {
        List<Player> players = playerService.getAllByRaza(stringRaza);
        return ResponseEntity.ok(players);
    }

    @GetMapping("id/{id}")
    public ResponseEntity<Player> obtenerPorId(@PathVariable Long id) {
        Player player = playerService.getById(id);

        return ResponseEntity.ok(player);
    }

    @PostMapping
    public ResponseEntity<Player> crear (@Valid @RequestBody Player player){
        Player nuevoPlayer = playerService.create(player);

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoPlayer);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) {
        playerService.deleteById(id);

        return ResponseEntity.ok("Guerrero con id: " + id + " Eliminado correctamente");
    }

    @PutMapping("/{id}")
    public ResponseEntity<Player> actualizar(@PathVariable Long id, @RequestBody Player player){
        Player playerActualizado = playerService.updateById(id, player);

        return ResponseEntity.ok(playerActualizado);
    }
}