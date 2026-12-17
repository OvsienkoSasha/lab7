package lab7.src.main.java.edu.lab;

import java.text.Collator;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class TitleReport {
    private final List<Title> titles;

    public TitleReport(List<String> lines) {
        this.titles = lines.stream()
                .skip(1)                         // заголовок
                .filter(line -> !line.isBlank())
                .map(Title::parse)
                .distinct()                      // прибираємо повні повтори
                .toList();
    }

    public int size() {
        return titles.size();
    }

    // жанри за алфавітом: кількість і середній рейтинг
    public Map<String, DoubleSummaryStatistics> byGenre() {
        Collator ukrainian = Collator.getInstance(Locale.forLanguageTag("uk"));
        return titles.stream()
                .collect(Collectors.groupingBy(
                        Title::genre,
                        () -> new TreeMap<>(ukrainian),
                        Collectors.summarizingDouble(Title::rating)));
    }

    public List<Title> top(int count) {
        return titles.stream()
                .sorted(Comparator.comparingDouble(Title::rating).reversed()
                        .thenComparing(Title::id))
                .limit(count)
                .toList();
    }

    public Optional<Title> findById(String id) {
        return titles.stream()
                .filter(t -> t.id().equals(id))
                .findFirst();
    }
}
