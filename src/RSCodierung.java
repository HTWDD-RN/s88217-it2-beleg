import com.google.zxing.common.reedsolomon.*;
import java.util.Arrays;

public class RSCodierung {

    public static void main(String[] args) {

        // 0b1011 entspricht x^3 + x + 1
        GenericGF field = new GenericGF(0b1011, 8, 1);

        ReedSolomonEncoder encoder = new ReedSolomonEncoder(field);
        ReedSolomonDecoder decoder = new ReedSolomonDecoder(field);

        int[] sNumber = {8, 8, 2, 1, 7};
        int[] data = new int[sNumber.length];
        for (int i = 0; i < data.length; i++) {
            data[i] = sNumber[i] % field.getSize();
        }

        System.out.println("Infowort: " + Arrays.toString(data));

        // ZXing beginnt mit dem höchsten Exponenten
        int[] codeword = Arrays.copyOf(reverse(data), 7);
        encoder.encode(codeword, 2);

        System.out.println("Codewort (ZXing): " + Arrays.toString(codeword));
        System.out.println("Codewort (Vorlesung): " + Arrays.toString(reverse(codeword)));

        int pos1 = sNumber[3] % codeword.length;
        int pos2 = sNumber[4] % codeword.length;
        if (pos1 == pos2) {
            pos2 = (pos1 + 1) % codeword.length;
        }

        int index1 = codeword.length - 1 - pos1;
        int index2 = codeword.length - 1 - pos2;
        int[] received = codeword.clone();
        received[index1] = -1;
        received[index2] = -1;
        System.out.println("Auslöschung (Pos. " + pos1 + ", " + pos2 + "): "
                + Arrays.toString(reverse(received)));

        int[] corrected = correct(received, index1, index2, encoder, decoder);
        if (corrected == null) {
            System.out.println("Die beiden Ausfallstellen konnten nicht rekonstruiert werden.");
            return;
        }

        System.out.println("Korrigiertes Codewort: " + Arrays.toString(reverse(corrected)));
        System.out.println("Mit dem Original identisch: " + Arrays.equals(codeword, corrected));
    }

    private static int[] reverse(int[] data) {
        int[] reversed = new int[data.length];
        for (int i = 0; i < data.length; i++) {
            reversed[i] = data[data.length - 1 - i];
        }
        return reversed;
    }

    private static int[] correct(int[] received, int index1, int index2,
                                 ReedSolomonEncoder encoder, ReedSolomonDecoder decoder) {
        // bei zwei Prüfsymbolen kann ZXing nur einen unbekannten Fehler korrigieren
        for (int value = 0; value < 8; value++) {
            int[] candidate = received.clone();
            candidate[index1] = value;
            candidate[index2] = 0;

            try {
                decoder.decode(candidate, 2);
            } catch (ReedSolomonException e) {
                continue;
            }

            boolean matches = true;
            for (int i = 0; i < received.length; i++) {
                if (received[i] != -1 && candidate[i] != received[i]) {
                    matches = false;
                    break;
                }
            }
            if (!matches) {
                continue;
            }

            int[] check = candidate.clone();
            encoder.encode(check, 2);
            if (Arrays.equals(check, candidate)) {
                return candidate;
            }
        }
        return null;
    }
}
