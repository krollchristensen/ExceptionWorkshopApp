import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * data-/repo-lag: læser tekst fra fil.
 * viser 'throws IOException' (checked) som bobler op til service/gui.
 */
public class TextRepository {
    /**
     * @return første linje i filen eller null hvis filen er tom
     * @throws IOException hvis filen ikke kan åbnes/læses
     */
    public String readFirstLine(String path) throws IOException {
        try (BufferedReader r = new BufferedReader(new FileReader(path))) {
            return r.readLine();
        }
    }
}
