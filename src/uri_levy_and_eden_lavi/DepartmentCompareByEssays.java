package uri_levy_and_eden_lavi;

import java.io.Serializable;
import java.util.Comparator;

public class DepartmentCompareByEssays implements Comparator<Department>, Serializable {
    public int compare(Department d1, Department d2) {
        int d1Essays=d1.CountEssaysInDepartment();
        int d2Essays=d2.CountEssaysInDepartment();
        if (d1Essays>d2Essays){
            return 1;
        }
        else if (d1Essays<d2Essays){
            return -1;
        }
        return 0;
    }
}
