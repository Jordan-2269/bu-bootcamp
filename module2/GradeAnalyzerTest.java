import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

public class GradeAnalyzerTest {

    private static final double DELTA = 0.001;

    private ArrayList<Integer> scoresOf(Integer... values) {
        return new ArrayList<>(List.of(values));
    }

    @Test
    void calculateAverage_typicalScores_returnsCorrectAverage() {
        ArrayList<Integer> scores = scoresOf(80, 90, 100);
        assertEquals(90.0, GradeAnalyzer.calculateAverage(scores), DELTA);
    }

    @Test
    void calculateAverage_singleScore_returnsThatScore() {
        ArrayList<Integer> scores = scoresOf(73);
        assertEquals(73.0, GradeAnalyzer.calculateAverage(scores), DELTA);
    }

    @Test
    void calculateAverage_emptyList_returnsZero() {
        ArrayList<Integer> scores = new ArrayList<>();
        assertEquals(0.0, GradeAnalyzer.calculateAverage(scores), DELTA);
    }

    @Test
    void calculateAverage_unevenTotal_keepsDecimalPart() {
        ArrayList<Integer> scores = scoresOf(90, 85);
        assertEquals(87.5, GradeAnalyzer.calculateAverage(scores), DELTA);
    }

    @Test
    void calculateAverage_boundaryScores_handlesZeroAndHundred() {
        ArrayList<Integer> scores = scoresOf(0, 100);
        assertEquals(50.0, GradeAnalyzer.calculateAverage(scores), DELTA);
    }

    @Test
    void calculateAverage_tenScores_returnsExactAverage() {
        ArrayList<Integer> scores = scoresOf(88, 92, 76, 45, 100, 63, 81, 57, 94, 72);
        assertEquals(76.8, GradeAnalyzer.calculateAverage(scores), DELTA);
    }
}
