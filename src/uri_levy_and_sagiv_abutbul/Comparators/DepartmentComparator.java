package uri_levy_and_sagiv_abutbul.Comparators;

import java.io.Serializable;
import java.util.Comparator;
import uri_levy_and_sagiv_abutbul.Department;

public class DepartmentComparator {

    public static class ByLecturers implements Comparator<Department>, Serializable {
        @Override
        public int compare(Department d1, Department d2) {
            return Integer.compare(d1.CountNumberLecturer(), d2.CountNumberLecturer());
        }
    }

    public static class ByEssays implements Comparator<Department>, Serializable {
        @Override
        public int compare(Department d1, Department d2) {
            return Integer.compare(d1.CountEssaysInDepartment(), d2.CountEssaysInDepartment());
        }
    }
}