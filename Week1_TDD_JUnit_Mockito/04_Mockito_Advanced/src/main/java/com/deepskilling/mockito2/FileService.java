package com.deepskilling.mockito2;
public class FileService {
    private final FileReader reader;
    private final FileWriter writer;
    public FileService(FileReader reader, FileWriter writer) { this.reader = reader; this.writer = writer; }
    public String processFile() {
        String data = "Processed " + reader.read();
        writer.write(data);
        return data;
    }
}
