package uri_levy_and_eden_lavi;

public class Doctor extends Lecturer {
    private String[]essays;
    public Doctor(String lecturerName,int lecturerId,DegreeLevel lecturerDegree,String degreeName,double lecturerWage,String[]essays)
    {
        super(lecturerName,lecturerId,lecturerDegree,degreeName,lecturerWage);
        this.essays=essays;
    }
    public String[] getEssays() {
        return essays;
    }
    public void setEssays(String[] essays) {
        this.essays = essays;
    }
    public int CountNumberOfEssays(){
        int count=0;
        for (int i=0;i<getEssays().length;i++) {
            if (getEssays()[i]!=null) {
                count++;
            }
        }
        return count;
    }
    public boolean IsEssayInLecturer(String essayName){
        for (int i=0;i<getEssays().length;i++){
            if (getEssays()[i]!=null&& getEssays()[i].equals(essayName)) {
                return true;
            }
        }
        return false;
    }
    @Override
    public String toString() {
        String essays="";
        for (int i=0;i<getEssays().length;i++) {
            essays+=getEssays()[i]+",";
        }
        return super.toString()+"\n"
                +"  Esaays: "+essays;


    }
}
