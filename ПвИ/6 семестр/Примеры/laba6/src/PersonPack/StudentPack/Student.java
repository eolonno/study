package PersonPack.StudentPack;
import PersonPack.person;

public interface Student extends person {
    void setFirstDate(java.util.Date d);

    java.util.Date getFirstDate();

    void setUniversity(String u);

    String getUniversity();

    int LimitUniversityLength = 200;


}
