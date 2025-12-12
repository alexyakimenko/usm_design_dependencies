package me.alyekx.adapters;

import me.alyekx.model.Player;
import me.alyekx.processing.BatchProcessor;
import me.alyekx.processing.DataProcessors;

import java.util.List;

public class FilterByIdProcessor implements BatchProcessor<Player> {

    private final DataProcessors.FilterParams params;

    public FilterByIdProcessor(DataProcessors.FilterParams params) {
        this.params = params;
    }

    @Override
    public List<Player> process(List<Player> input) {
        return DataProcessors.filterByHealth(input, params);
    }
}
