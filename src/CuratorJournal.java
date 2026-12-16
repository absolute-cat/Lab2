import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Модель: журнал куратора, що зберігає всі записи.
 */
public class CuratorJournal {
    private final List<JournalEntry> entries = new ArrayList<>();

    public void addEntry(JournalEntry entry) {
        entries.add(entry);
    }

    public List<JournalEntry> getAllEntries() {
        return Collections.unmodifiableList(entries);
    }

    public boolean isEmpty() {
        return entries.isEmpty();
    }
}
