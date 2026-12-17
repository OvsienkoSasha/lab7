package lab7.src.main.java.edu.lab;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Використання: java -jar report.jar <файл> <ключ>");
            return;
        }

        List<String> lines;
        try {
            lines = Files.readAllLines(Path.of(args[0]), StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.out.println("Не вдалося прочитати файл: " + args[0]);
            return;
        }

        TitleReport report = new TitleReport(lines);
        long rows = lines.stream().skip(1).filter(line -> !line.isBlank()).count();
        System.out.println("Рядків у файлі: " + rows + ", унікальних записів: " + report.size());

        System.out.println("Жанри (кількість, середній рейтинг):");
        report.byGenre().forEach((genre, stats) -> System.out.printf(
                Locale.US, "%-12s %3d %6.2f%n", genre, stats.getCount(), stats.getAverage()));

        System.out.println("Топ-5 за рейтингом:");
        report.top(5).forEach(t -> System.out.println(t.rating() + " " + t.id() + " " + t.name()));

        String key = args[1];
        String found = report.findById(key)
                .map(t -> t.name() + " (" + t.year() + "), рейтинг " + t.rating())
                .orElse("не знайдено");
        System.out.println("Пошук " + key + ": " + found);
    }
}
