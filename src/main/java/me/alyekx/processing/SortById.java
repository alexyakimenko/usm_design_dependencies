package me.alyekx.processing;

import me.alyekx.model.Player;

import java.util.Comparator;
import java.util.List;

public class SortById implements Sorter<Player> {
    @Override
    public List<Player> sort(List<Player> data) {
        return data.stream().sorted(Comparator.comparingInt(Player::getId)).toList();
    }
}
