package uri_levy_and_sagiv_abutbul.Comparators.LecturerComparators;

import java.io.Serializable;
import java.util.Comparator;
import uri_levy_and_sagiv_abutbul.Lecturer;

public class LecturerComparatorByName implements Comparator<Lecturer>, Serializable {
    @Override
    public int compare(Lecturer l1, Lecturer l2) {
        return l1.getLecturerName().compareTo(l2.getLecturerName());
    }
}