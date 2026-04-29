import java.util.ArrayList;
import java.util.List;

public class AngelicaPolkadotScore {
    /** Computes the polkadot score for Angelica's dress. */
    public static int computePolkadotScore(String art) {
        String[] lines = art.split("\\R");
        int pupilCount = countPupils(lines);
        Range lipsRange = findLipsXRange(lines);

        int inside = 0;
        int outside = 0;

        for (Point dot : findPolkadots(lines)) {
            if (dot.x >= lipsRange.startX && dot.x <= lipsRange.endX) {
                inside++;
            } else {
                outside++;
            }
        }

        return outside + inside * pupilCount;
    }

    /** Finds all polkadot ('O') positions in the art. */
    public static List<Point> findPolkadots(String[] lines) {
        List<Point> dots = new ArrayList<>();
        for (int y = 0; y < lines.length; y++) {
            for (int x = 0; x < lines[y].length(); x++) {
                if (lines[y].charAt(x) == 'O') {
                    dots.add(new Point(x, y));
                }
            }
        }
        return dots;
    }

    /** Counts pupils: each '()' pair on the nose line is one pupil. */
    public static int countPupils(String[] lines) {
        String noseLine = null;
        for (String line : lines) {
            if (line.contains("/\\") && line.contains("()")) {
                noseLine = line;
                break;
            }
        }

        if (noseLine == null) {
            throw new IllegalArgumentException(
                "Could not locate pupils (expected '/\\' and '()' on the same line)."
            );
        }

        int count = 0;
        for (int i = 0; i < noseLine.length() - 1; i++) {
            if (noseLine.charAt(i) == '(' && noseLine.charAt(i + 1) == ')') {
                count++;
            }
        }
        return count;
    }

    /** Finds the x-range of Angelica's lips. */
    public static Range findLipsXRange(String[] lines) {
        for (String row : lines) {
            List<Integer> tildeXs = new ArrayList<>();
            for (int i = 0; i < row.length(); i++) {
                if (row.charAt(i) == '~') {
                    tildeXs.add(i);
                }
            }

            if (tildeXs.size() == 2 && row.contains(",,,,,,,") && row.contains("      ")) {
                int startX = tildeXs.get(0);
                int endX = tildeXs.get(0);
                for (int x : tildeXs) {
                    startX = Math.min(startX, x);
                    endX = Math.max(endX, x);
                }
                return new Range(startX, endX);
            }
        }

        throw new IllegalArgumentException(
            "Could not locate lips (expected the lower lip line with two '~' characters)."
        );
    }

    public static void main(String[] args) {
        System.out.println(computePolkadotScore(ANGELICA_ART));
    }

    public record Point(int x, int y) {}

    public record Range(int startX, int endX) {}

    private static final String ANGELICA_ART = """
                  ,   ,-',
            ,', ,'  ','  ,'   ÅÑGË£ÏÇÄ †(–)Ë ßRÄ†
          '-',  '      ,'
              ' -,    ',
                  ' -, ',                                         , - - -,
                 ('''''' ®'''''''')                        ,,,,,    ,-' -,''''''''',
                  ` ~„''`„~ '                          ',  ,', -' , -,'' '''''''''',
                      "„  " - „                   „ - ",®,-'     `~~' '''''''
                     „"         " „         „ - "      ,',,,',
                   „-" " " " " " " ~~~~~~" - „       ,'
                „" –,'' ~ ,       • ; •          "      "„
                \"\"\"\";      ' - , ,  ; , , , - '' ' ' -,_ ', ',
               , -' ' ',           ,'    ,'             ',~', ',
             ,'         ' - , ,()' /\\    ',          (),'¯ ,'   `¸`;
             ',                            ` ` ` ` ` `      ,-,,,-'
               '-,                                  ,¬  ,-'
                  ' -, ~            ~~~~~~' ' ` ,-'
                      `~-,,,,,,,      ,,,,,,,,,,-~'
          ('('('(,,,              ;    ;                •Å(V)åö•
           '-, '-,'''      ,-';',`'ˆˆˆˆˆ ,' ;' ' -,           •97•
             ;¯ ;      ;  ;  ', ; ; ,'  ;  ‚¸  ' -,        •••
             ;   ;     ;       '''''''''''    ``'-,',  ,'
             ;   ;, -¬;    O   O   O  O   '-',,,,,,,,,,,,
             ;        ;  O   O     O O    O  ,'     O     ,'
              ' - - ' `;    O        O  O    O   O    ,'
                   ,-'   O    O    O  O      O    O   ,'
                ,-' O O  O   O        O        O ,'
             ,-'   O      O   O   O     O  O     ,'
          ,-'  O    O    O  O   O   O O O   O,-'-,
           ``¬ -,,,,,,,-¬~,~~~~~~~~~--',)  (' -,
                        ',   (',                     ' -,    '-,
                         ',)  (',                        `-,)  ' -,
                          ',    ',                           `-,  ,',-----,
                           ',)   ;                              `\\,- ---'
                       ¸,,,,'‡  (;
                      (¸,,,,,';_'\\ ßy §(V)òó†(–)775 ™.
            """.trim();
}
