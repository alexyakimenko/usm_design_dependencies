package me.alyekx.writers;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import me.alyekx.model.Player;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class JsonSourceWriter implements SourceWriter<Player> {
    private final Path output;
    private final ObjectMapper mapper;

    public JsonSourceWriter(Path output) {
        this.output = output;
        this.mapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);
    }

    @Override
    public void write(List<Player> data) {
        // Player[] -> json
        try {
            mapper.writeValue(output.toFile(), data);
        }  catch (IOException e) {
            throw new RuntimeException("Failed to write JSON to file: " + output, e);
        }
    }
}
