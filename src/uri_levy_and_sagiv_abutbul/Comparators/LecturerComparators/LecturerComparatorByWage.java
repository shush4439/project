package uri_levy_and_sagiv_abutbul.Comparators.LecturerComparators;

import java.io.Serializable;
import java.util.Comparator;
import uri_levy_and_sagiv_abutbul.Lecturer;

public class LecturerComparatorByWage implements Comparator<Lecturer>, Serializable {
    @Override
    public int compare(Lecturer l1, Lecturer l2) {
        return Double.compare(l1.getLecturerWage(), l2.getLecturerWage());
    }
}