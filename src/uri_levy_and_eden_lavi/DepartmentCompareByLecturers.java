package uri_levy_and_eden_lavi;

import java.io.Serializable;
import java.util.Comparator;

public class DepartmentCompareByLecturers implements Comparator<Department>, Serializable {
    public int compare(Department d1, Department d2) {
        int d1Lecturers=d1.CountNumberLecturer();
        int d2Lecturers=d2.CountNumberLecturer();
        if (d1Lecturers>d2Lecturers){
            return 1;
        }
        else if (d1Lecturers<d2Lecturers){
            return -1;
        }
        return 0;
    }
}
