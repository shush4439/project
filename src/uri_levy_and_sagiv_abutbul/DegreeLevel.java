package uri_levy_and_sagiv_abutbul;
import java.io.Serializable;
@SuppressWarnings("all")
public enum DegreeLevel implements Serializable{
    FIRST_DIPLOMA(1),
    SECOND_DIPLOMA(2),
    DOCTOR(3),
    PROFESSOR(4);

    private int rank;

    DegreeLevel(int rank) {
        this.rank = rank;
    }
    public int getRank() {
        return rank;
    }
    public boolean HeadOfCommitteeRankCheck() {
        if (getRank()>2) {
            return true;
        }
        return false;
    }
    public static String IsValidInput(String input) throws CustomException {
        String normalized = input.toUpperCase().trim();
        for (DegreeLevel degreeLevel : DegreeLevel.values()) {
            if (degreeLevel.name().toUpperCase().trim().equals(input.toUpperCase().trim())) {
                return degreeLevel.name().trim().toUpperCase();
            }
        }
        switch (normalized) {
            case "DOC":
                return "DOCTOR";
            case "PROF":
                return "PROFESSOR";
            case "FIRST":
                return "FIRST_DIPLOMA";
            case "SECOND":
                return "SECOND_DIPLOMA";
            case "FIRST DIPLOMA":
                return "FIRST_DIPLOMA";
            case "SECOND DIPLOMA":
                return "SECOND_DIPLOMA";
            case "1":
                return "FIRST_DIPLOMA";
            case "2":
                return "SECOND_DIPLOMA";
            case "3":
                return "DOCTOR";
            case "4":
                return "PROFESSOR";
            default:
                throw new CustomException("\nYour input isn't a valid degree level, please choose another one: ");
        }
    }
}
