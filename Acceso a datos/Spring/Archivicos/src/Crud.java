import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Crud {
    static void main() throws URISyntaxException {


        try (RandomAccessFile raf = new RandomAccessFile("src/Archivo.txt", "rw")){
            raf.seek(raf.length());
            raf.write("ultimo".getBytes(StandardCharsets.UTF_8));

            Files.readAllLines(Path.of("src/Archivo.txt")).forEach(l->{
                System.out.println(l);
            });
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
