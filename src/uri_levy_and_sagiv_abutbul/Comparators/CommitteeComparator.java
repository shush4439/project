package uri_levy_and_sagiv_abutbul.Comparators;

import java.io.Serializable;
import java.util.Comparator;
import uri_levy_and_sagiv_abutbul.Committee; // ודא שזה ה-package של הוועדה אצלך

public class CommitteeComparator {

    public static class ByName implements Comparator<Committee>, Serializable {
        @Override
        public int compare(Committee c1, Committee c2) {
            return c1.getCommitteeName().compareTo(c2.getCommitteeName());
        }
    }

    public static class ByDegreeLevel implements Comparator<Committee>, Serializable {
        @Override
        public int compare(Committee c1, Committee c2) {
            return Integer.compare(c1.getCommitteeDegreeLevel().getRank(), c2.getCommitteeDegreeLevel().getRank());
        }
    }

    public static class ByLecturersNumber implements Comparator<Committee>, Serializable {
        @Override
        public int compare(Committee c1, Committee c2) {
            return Integer.compare(c1.getLecturers().size(), c2.getLecturers().size());
        }
    }
}