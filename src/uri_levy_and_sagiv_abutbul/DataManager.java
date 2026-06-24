package uri_levy_and_sagiv_abutbul;

public interface DataManager {
    College loadCollege(String collegeName);
    void saveCollege(College college);
}