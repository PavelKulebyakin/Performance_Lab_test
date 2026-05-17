import java.io.IOException;
import java.math.BigDecimal;
import java.math.MathContext;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class task2 {
    public static List<Integer> solution(BigDecimal[] center, BigDecimal[] radius, List<BigDecimal[]> points) {
        List<Integer> result = new ArrayList<>();

        BigDecimal h = center[0];
        BigDecimal k = center[1];
        BigDecimal r = radius[0];
        BigDecimal l = radius[1];

        for (BigDecimal[] point : points) {
            BigDecimal x = point[0];
            BigDecimal y = point[1];

            BigDecimal dx = x.subtract(h);
            BigDecimal dy = y.subtract(k);

            BigDecimal dx2 = dx.multiply(dx);
            BigDecimal dy2 = dy.multiply(dy);

            BigDecimal r2 = r.multiply(r);
            BigDecimal l2 = l.multiply(l);

            BigDecimal calc = dx2.divide(r2, MathContext.DECIMAL128).add(dy2.divide(l2, MathContext.DECIMAL128));

            int pos = calc.compareTo(BigDecimal.ONE);

            switch (pos) {
                case 0 -> result.add(0);
                case -1 -> result.add(1);
                case 1 -> result.add(2);
            }
        }

        return result;
    }

    public static void main(String[] args) throws IOException {
        Path ellicseFilePath = Path.of(args[0]);
        Path pointsFilePath = Path.of(args[1]);

        List<String> ellipseData = Files.readAllLines(ellicseFilePath);

        String[] centerData = ellipseData.get(0).split(" ");
        String[] radiusData = ellipseData.get(1).split(" ");

        BigDecimal[] center = {new BigDecimal(centerData[0]), new BigDecimal(centerData[1])};
        BigDecimal[] radius = {new BigDecimal(radiusData[0]), new BigDecimal(radiusData[1])};

        List<String> pointsData = Files.readAllLines(pointsFilePath);

        List<BigDecimal[]> points = new ArrayList<>();

        for (String line : pointsData) {
            String[] xy = line.split(" ");
            BigDecimal[] point = {new BigDecimal(xy[0]), new BigDecimal(xy[1])};
            points.add(point);
        }

        List<Integer> result = solution(center, radius, points);

        for (Integer i : result) {
            System.out.println(i);
        }
    }
}
