package uri_levy_and_sagiv_abutbul.Comparators.DepartmentComparators;

import java.io.Serializable;
import java.util.Comparator;
import uri_levy_and_sagiv_abutbul.Department;

public class DepartmentComparatorByLecturers implements Comparator<Department>, Serializable {
    @Override
    public int compare(Department d1, Department d2) {
        return Integer.compare(d1.CountNumberLecturer(), d2.CountNumberLecturer());
    }
}