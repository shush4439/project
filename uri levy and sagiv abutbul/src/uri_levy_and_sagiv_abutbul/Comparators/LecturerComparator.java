package uri_levy_and_sagiv_abutbul.Comparators;

import java.io.Serializable;
import java.util.Comparator;
import uri_levy_and_sagiv_abutbul.Lecturer; // ודא שזה ה-package של המרצה אצלך
import uri_levy_and_sagiv_abutbul.Doctor;   // ודא שזה ה-package של דוקטור אצלך

public class LecturerComparator {

    public static class ByName implements Comparator<Lecturer>, Serializable {
        @Override
        public int compare(Lecturer l1, Lecturer l2) {
            return l1.getLecturerName().compareTo(l2.getLecturerName());
        }
    }

    public static class ByDegreeLevel implements Comparator<Lecturer>, Serializable {
        @Override
        public int compare(Lecturer l1, Lecturer l2) {
            return Integer.compare(l1.getLecturerDegree().getRank(), l2.getLecturerDegree().getRank());
        }
    }

    public static class ByWage implements Comparator<Lecturer>, Serializable {
        @Override
        public int compare(Lecturer l1, Lecturer l2) {
            return Double.compare(l1.getLecturerWage(), l2.getLecturerWage());
        }
    }

    public static class ByEssays implements Comparator<Lecturer>, Serializable {
        @Override
        public int compare(Lecturer lecturer1, Lecturer lecturer2) {
            Doctor l1 = (Doctor) lecturer1;
            Doctor l2 = (Doctor) lecturer2;
            return Integer.compare(l1.CountNumberOfEssays(), l2.CountNumberOfEssays());
        }
    }
}