package uri_levy_and_sagiv_abutbul;

import java.io.Serializable;
import java.util.Objects;
import java.util.Set;

@SuppressWarnings("all")
public class Professor extends Doctor implements Serializable {
    private String theCollegeProfessor;

    public Professor(String lecturerName, int lecturerId, DegreeLevel lecturerDegree, String degreeName, double lecturerWage, Set<String> essays, String theCollegeProfessor) {
        super(lecturerName, lecturerId, lecturerDegree, degreeName, lecturerWage, essays);
        this.theCollegeProfessor = theCollegeProfessor;
    }

    public String getTheCollegeProfessor() {
        return theCollegeProfessor;
    }

    public void setTheCollegeProfessor(String theCollegeProfessor) {
        this.theCollegeProfessor = theCollegeProfessor;
    }

    @Override
    public String toString() {
        return super.toString() + "\n" +
                "  The college that gave the degree: " + theCollegeProfessor;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false; 
        
        Professor other = (Professor) obj;
        return Objects.equals(this.theCollegeProfessor, other.theCollegeProfessor);
    }
}