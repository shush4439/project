package uri_levy_and_sagiv_abutbul.Interfaces;

import uri_levy_and_sagiv_abutbul.College;

public interface DataManager {
    College loadCollege(String collegeName);
    void saveCollege(College college);
}