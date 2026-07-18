package uri_levy_and_sagiv_abutbul;

import uri_levy_and_sagiv_abutbul.Interfaces.DataManager;

import java.io.*;

public class CollegeDataManager implements DataManager {

    private static final String FOLDER_NAME = "College_Files";
    private static CollegeDataManager instance;
    private CollegeDataManager() {
    }
    public static CollegeDataManager getInstance() {
        if (instance == null) {
            instance = new CollegeDataManager();
        }
        return instance;
    }
    @Override
    public College loadCollege(String collegeName) {
        File folder = new File(FOLDER_NAME);
        File file = new File(folder, collegeName);

        if (file.exists()) {
            try (FileInputStream fis = new FileInputStream(file);
                 ObjectInputStream ois = new ObjectInputStream(fis)) {
                
                return (College) ois.readObject();
            } catch (Exception e) {
                System.err.println("Error loading college file: " + e.getMessage());
            }
        }
        
        return new College(collegeName);
    }

    @Override
    public void saveCollege(College college) {
        if (college == null) return;

        File folder = new File(FOLDER_NAME);
        if (!folder.exists()) {
            folder.mkdirs();
        }

        File file = new File(folder, college.getCollegeName());

        try (FileOutputStream fos = new FileOutputStream(file);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            
            oos.writeObject(college);
        } catch (Exception e) {
            System.err.println("Error saving college file: " + e.getMessage());
        }
    }
}