package me.alyekx.processing;

import me.alyekx.model.Player;

public class UpperCaseName implements Transformer<Player> {

    @Override
    public Player transform(Player value) {
        return new Player(value.getId(), value.getName().toUpperCase(), value.getHealth());
    }
}
