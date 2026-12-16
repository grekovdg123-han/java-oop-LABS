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
    static final int THREADS = 4;
    private static final int TIMEOUT_SECONDS = 15;
    private static final Logger log = LoggerFactory.getLogger(ParallelLoader.class);

    public List<ApartmentRecord> loadFiles(List<Path> files) throws IOException, InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(THREADS);
        List<Future<List<ApartmentRecord>>> futures = new ArrayList<>();
        try {
            for (Path file : files) futures.add(executor.submit(new ApartmentLoader(file)));
            List<ApartmentRecord> apartments = new ArrayList<>();
            for (int i = 0; i < futures.size(); i++) {
                try {
                    apartments.addAll(futures.get(i).get(TIMEOUT_SECONDS, TimeUnit.SECONDS));
                } catch (TimeoutException e) {
                    futures.get(i).cancel(true);
                    log.error("Таймаут {} секунд при чтении {}", TIMEOUT_SECONDS, files.get(i));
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
