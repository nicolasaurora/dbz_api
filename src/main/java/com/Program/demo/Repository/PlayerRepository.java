package com.Program.demo.Repository;

import com.Program.demo.Entities.Player;
import com.Program.demo.Entities.Raza;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface PlayerRepository extends JpaRepository<Player, Long> {

    List<Player> findAllByRaza(Raza raza);
}
