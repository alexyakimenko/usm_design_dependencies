package me.alyekx.processing;

import me.alyekx.model.Player;

import java.util.List;

public final class DataProcessors {
    public record NameUpdateParams(String prefix, String suffix) {}

    public static List<Player> updateNames(List<Player> data, NameUpdateParams params) {
        return data.stream()
                .map(player -> new Player(
                        player.getId(),
                        params.prefix() + player.getName() + params.suffix(),
                        player.getHealth()

                ))
                .toList();
    }

    public record FilterParams(int minHealth, int maxHealth) {}

    public static List<Player> filterByHealth(List<Player> data, FilterParams params) {
        return data.stream()
                .filter(player -> player.getHealth() >= params.minHealth && player.getHealth() <= params.maxHealth)
                .toList();
    }
}
