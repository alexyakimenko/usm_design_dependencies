package me.alyekx.di;

import com.google.inject.AbstractModule;
import me.alyekx.factory.ReaderFactory;
import me.alyekx.factory.ReaderFactoryImpl;
import me.alyekx.factory.WriterFactory;
import me.alyekx.factory.WriterFactoryImpl;

public class AppModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(WriterFactory.class).to(WriterFactoryImpl.class);
        bind(ReaderFactory.class).to(ReaderFactoryImpl.class);
    }
}

