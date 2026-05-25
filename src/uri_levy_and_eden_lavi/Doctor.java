package uri_levy_and_eden_lavi;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

public class Doctor extends Lecturer implements Serializable {
    private Set<String> essays;
    public Doctor(String lecturerName,int lecturerId,DegreeLevel lecturerDegree,String degreeName,double lecturerWage,Set<String>essays)
    {
        super(lecturerName,lecturerId,lecturerDegree,degreeName,lecturerWage);
        this.essays=essays;
    }
    public Set<String> getEssays() {
        return essays;
    }
    public void setEssays(Set<String> essays) {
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
        if (getEssays().isEmpty()){
            essays="has none";
        }
        else {
            Iterator<String> iterator = getEssays().iterator();
            while (iterator.hasNext()){
                essays+=iterator.next();
            }
        }
        return super.toString()+"\n"
                +"  Esaays: "+essays;


    }
}
