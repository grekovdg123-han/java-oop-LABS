package com.mycompany.lab10;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class SequentialLoader {
    public List<ApartmentRecord> loadFiles(List<Path> files) throws IOException {
        List<ApartmentRecord> apartments = new ArrayList<>();
        for (Path file : files) apartments.addAll(new ApartmentLoader(file).call());
        return apartments;
    }
}
