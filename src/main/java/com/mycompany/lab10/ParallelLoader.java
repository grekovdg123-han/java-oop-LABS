package com.mycompany.lab10;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ParallelLoader {
    private static final Logger log = LoggerFactory.getLogger(ParallelLoader.class);

    public List<ApartmentRecord> loadFiles(List<Path> files) throws IOException, InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(4);
        List<Future<List<ApartmentRecord>>> futures = new ArrayList<>();
        try {
            for (Path file : files) futures.add(executor.submit(new ApartmentLoader(file)));
            List<ApartmentRecord> apartments = new ArrayList<>();
            for (int i = 0; i < futures.size(); i++) {
                try {
                    apartments.addAll(futures.get(i).get(15, TimeUnit.SECONDS));
                } catch (TimeoutException e) {
                    futures.get(i).cancel(true);
                    log.error("Таймаут 15 секунд при чтении {}", files.get(i));
                    throw new IOException("Истёк таймаут для " + files.get(i), e);
                } catch (ExecutionException e) {
                    log.error("Не удалось загрузить {}", files.get(i), e.getCause());
                    throw new IOException("Ошибка чтения " + files.get(i), e.getCause());
                }
            }
            return apartments;
        } finally {
            executor.shutdownNow();
        }
    }
}
