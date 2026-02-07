package com.Program.demo.Service;


import com.Program.demo.Entities.Player;
import com.Program.demo.Entities.Raza;
import com.Program.demo.Repository.PlayerRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerServiceImpl implements PlayerService {

    private final PlayerRepository playerRepository;

    public PlayerServiceImpl(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    @Override
    public Player create(Player player) {
        return playerRepository.save(player);
    }

    @Override
    public void deleteById(Long id) {
        if (!playerRepository.existsById(id)) {
            throw new EntityNotFoundException("El id ingresado: " + id + " no existe.");
        }

        playerRepository.deleteById(id);
    }

    @Override
    public Player updateById(Long id, Player player) {
        return playerRepository.findById(id).map(existingPlayer -> {
            existingPlayer.setNombre(player.getNombre());
            existingPlayer.setRaza(player.getRaza());
            existingPlayer.setEdad(player.getEdad());
            existingPlayer.setPoder(player.getPoder());

            return playerRepository.save(existingPlayer);
        }).orElseThrow(() -> new EntityNotFoundException("Personaje no encontrado con id: " + id));
    }

    @Override
    public Player getById(Long id) {
        return playerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Guerrero no encontrado."));
    }

    @Override
    public List<Player> getAll() {
        List<Player> listarPlayers = playerRepository.findAll();
        if (listarPlayers.isEmpty()) {
            throw new EntityNotFoundException("Aun no hay guerreros agregados");
        }
        return playerRepository.findAll();
    }


    @Override
    public List<Player> getAllByRaza(String razaString) {
        try {
            Raza raza = Raza.valueOf(razaString.toUpperCase());
            return playerRepository.findAllByRaza(raza);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Raza no reconocida: " + razaString);
        }

    }

}
