package uri_levy_and_sagiv_abutbul;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@SuppressWarnings("all")
public class Doctor extends Lecturer implements Serializable {
    private Set<String> essays;

    public Doctor(String lecturerName, int lecturerId, DegreeLevel lecturerDegree, String degreeName, double lecturerWage, Set<String> essays) {
        super(lecturerName, lecturerId, lecturerDegree, degreeName, lecturerWage);
        this.essays = essays != null ? new HashSet<>(essays) : new HashSet<>();
    }

    public Set<String> getEssays() {
        return Collections.unmodifiableSet(essays);
    }

    public void setEssays(Set<String> essays) {
        this.essays = essays != null ? new HashSet<>(essays) : new HashSet<>();
    }

    @Override
    public int CountNumberOfEssays() {
        return this.essays.size();
    }

    public boolean IsEssayInLecturer(String essayName) {
        return this.essays.contains(essayName);
    }

    @Override
    public String toString() {
        String essaysStr;
        if (this.essays.isEmpty()) {
            essaysStr = "has none";
        } else {
            essaysStr = String.join(", ", this.essays);
        }
        
        return super.toString() + "\n"
                + "  Essays: " + essaysStr;
    }
}