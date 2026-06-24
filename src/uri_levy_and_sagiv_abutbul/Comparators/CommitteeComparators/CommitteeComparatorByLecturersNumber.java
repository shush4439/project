package uri_levy_and_sagiv_abutbul.Comparators.CommitteeComparators;

import java.io.Serializable;
import java.util.Comparator;
import uri_levy_and_sagiv_abutbul.Committee;

public class CommitteeComparatorByLecturersNumber implements Comparator<Committee>, Serializable {
    @Override
    public int compare(Committee c1, Committee c2) {
        return Integer.compare(c1.getLecturers().size(), c2.getLecturers().size());
    }
}