package me.alyekx;
import com.google.inject.Guice;
import com.google.inject.Injector;
import me.alyekx.adapters.FilterByIdProcessor;
import me.alyekx.adapters.UpdateNameProcessor;
import me.alyekx.di.AppModule;
import me.alyekx.factory.ReaderFactory;
import me.alyekx.factory.WriterFactory;
import me.alyekx.format.JsonFormat;
import me.alyekx.model.Player;
import me.alyekx.processing.DataProcessors;
import me.alyekx.processing.SortById;
import me.alyekx.processing.UpperCaseName;
import me.alyekx.services.PipelineService;

import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        Injector injector = Guice.createInjector(new AppModule());

        WriterFactory writerFactory = injector.getInstance(WriterFactory.class);
        ReaderFactory readerFactory = injector.getInstance(ReaderFactory.class);

        PipelineService<Player> service = new PipelineService<>(
                readerFactory.fromFile(Path.of("data.txt")),
                writerFactory.create(new JsonFormat())
        )
                .addTransformer(new UpperCaseName())
                .addTransformer(new UpdateNameProcessor(new DataProcessors.NameUpdateParams("<=", "=>")))
                .addBatchProcessor(new FilterByIdProcessor(new DataProcessors.FilterParams(99, 100)))
                .withSorter(new SortById());

        service.execute();
    }
}