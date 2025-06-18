package uri_levy_and_eden_lavi;

import java.io.Serializable;
import java.util.Comparator;

public class LecturerEssaysCompare implements Comparator<Lecturer>, Serializable {
    public int compare(Lecturer lecturer1, Lecturer lecturer2){
            Doctor l1=(Doctor)lecturer1;
            Doctor l2=(Doctor)lecturer2;
            int essaysDifference=Integer.compare(l1.CountNumberOfEssays(),l2.CountNumberOfEssays());
            return essaysDifference;
    }
}
