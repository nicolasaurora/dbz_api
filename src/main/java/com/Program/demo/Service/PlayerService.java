package com.Program.demo.Service;


import com.Program.demo.Entities.Player;
import com.Program.demo.Entities.Raza;

import java.util.List;

public interface PlayerService {

    Player create(Player player);
    void deleteById(Long id);
    Player updateById(Long id, Player player);
    Player getById(Long id);
    List<Player> getAll();
    List<Player> getAllByRaza(String raza);
}
