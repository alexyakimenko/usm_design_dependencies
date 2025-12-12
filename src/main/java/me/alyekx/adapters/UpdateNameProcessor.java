package me.alyekx.adapters;

import me.alyekx.model.Player;
import me.alyekx.processing.DataProcessors;
import me.alyekx.processing.Transformer;

import java.util.List;

public class UpdateNameProcessor implements Transformer<Player> {

    private final DataProcessors.NameUpdateParams params;

    public UpdateNameProcessor(DataProcessors.NameUpdateParams params) {
        this.params = params;
    }

    @Override
    public Player transform(Player value) {
        List<Player> result = DataProcessors
                .updateNames(List.of(value), params);

        return result.getFirst();
    }
}
