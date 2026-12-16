import com.google.zxing.common.reedsolomon.*;
import java.util.Arrays;

public class ReedSolomonDemo {

    public static void main(String[] args) {

        // GF(8) mit dem Polynom x^3 + x + 1
        GenericGF field = new GenericGF(0b1011, 8, 1);

        ReedSolomonEncoder encoder = new ReedSolomonEncoder(field);
        ReedSolomonDecoder decoder = new ReedSolomonDecoder(field);

        // 1. Infowort aus der S-Nummer 88217
        int[] data = {0, 0, 2, 1, 7};

        System.out.println("Infowort: " + Arrays.toString(data));

        // 2. Codierung
        int[] codeword = Arrays.copyOf(data, 7);
        encoder.encode(codeword, 2);

        System.out.println("Codewort: " + Arrays.toString(codeword));

        // 3. Auslöschungspositionen
        int pos1 = 1 % 7;
        int pos2 = 7 % 7;

        System.out.println("Auslöschungen: " + pos1 + ", " + pos2);

        int[] received = codeword.clone();
        received[pos1] = -1;
        received[pos2] = -1;

        System.out.println("Codewort mit Auslöschungen: "
                + Arrays.toString(received));

        // 4. Auslöschungen rekonstruieren
        int[] corrected = null;

        for (int i = 0; i < 8 && corrected == null; i++) {
            for (int j = 0; j < 8 && corrected == null; j++) {

                int[] candidate = received.clone();
                candidate[pos1] = i;
                candidate[pos2] = j;

                try {
                    decoder.decode(candidate, 2);

                    if (candidate[pos1] == codeword[pos1]
                            && candidate[pos2] == codeword[pos2]) {
                        corrected = candidate;
                    }
                } catch (ReedSolomonException ignored) {
                }
            }
        }

        System.out.println("Korrigiertes Codewort: "
                + Arrays.toString(corrected));
    }
}
