package uri_levy_and_sagiv_abutbul;
import java.io.*;

public class CollegeMemento {
    private final byte[] savedState;

    public CollegeMemento(College collegeToSave) throws CustomException {
        this.savedState = serialize(collegeToSave);
    }

    public College getSavedState() throws CustomException {
        return deserialize(this.savedState);
    }

    private byte[] serialize(College college) throws CustomException {
        if (college == null) {
            throw new CustomException("Cannot serialize a null college object.");
        }
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream();
             ObjectOutputStream oos = new ObjectOutputStream(baos)) {
            oos.writeObject(college);
            return baos.toByteArray();
        } catch (IOException e) {
            throw new CustomException("Failed to backup college state: " + e.getMessage());
        }
    }

    private College deserialize(byte[] bytes) throws CustomException {
        if (bytes == null) {
            throw new CustomException("No backup data found to restore.");
        }
        try (ByteArrayInputStream bais = new ByteArrayInputStream(bytes);
             ObjectInputStream ois = new ObjectInputStream(bais)) {
            return (College) ois.readObject();
        } catch (Exception e) {
            throw new CustomException("Failed to restore previous state: " + e.getMessage());
        }
    }
}