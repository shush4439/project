package uri_levy_and_eden_lavi;

public class Professor extends Doctor {
    private String TheCollegeProfessor;

    public Professor(String lecturerName,int lecturerId,DegreeLevel lecturerDegree,String degreeName,double lecturerWage,String[]essays,String theCollegeProfessor) {
        super(lecturerName,lecturerId,lecturerDegree,degreeName,lecturerWage,essays);
        this.TheCollegeProfessor=theCollegeProfessor;
    }
    public String getTheCollegeProfessor() {
        return TheCollegeProfessor;
    }
    public void setTheCollegeProfessor(String theCollegeProfessor) {
        this.TheCollegeProfessor = theCollegeProfessor;
    }
    @Override
    public String toString() {
        return super.toString()+"\n"+
                "  the college that gave the degree: "+getTheCollegeProfessor()+"\n";
    }
}
