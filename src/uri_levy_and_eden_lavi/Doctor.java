package uri_levy_and_eden_lavi;

import java.io.Serializable;
import java.util.ArrayList;

public class Doctor extends Lecturer implements Serializable {
    private ArrayList<String> essays;
    public Doctor(String lecturerName,int lecturerId,DegreeLevel lecturerDegree,String degreeName,double lecturerWage,ArrayList<String>essays)
    {
        super(lecturerName,lecturerId,lecturerDegree,degreeName,lecturerWage);
        this.essays=essays;
    }
    public ArrayList<String> getEssays() {
        return essays;
    }
    public void setEssays(ArrayList<String> essays) {
        this.essays = essays;
    }
    public int CountNumberOfEssays(){
        return getEssays().size();
    }
    public boolean IsEssayInLecturer(String essayName){
        return getEssays().contains(essayName);
    }
    @Override
    public String toString() {
        String essays="";
        if (getEssays().size()==0){
            essays="has none";
        }
        else {
            for (int i=0;i<getEssays().size();i++) {
                essays+=getEssays().get(i)+",";
            }
        }
        return super.toString()+"\n"
                +"  Esaays: "+essays;


    }
}
