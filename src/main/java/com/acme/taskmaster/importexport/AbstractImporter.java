package com.acme.taskmaster.importexport;


import java.io.*;
import java.nio.file.*;


public abstract class AbstractImporter<T> {
public final void importFile(Path path) throws IOException {
if (!Files.exists(path)) throw new FileNotFoundException(path.toString());
try (var reader = Files.newBufferedReader(path)) { parse(reader); }
}
protected abstract void parse(Reader reader) throws IOException;
}