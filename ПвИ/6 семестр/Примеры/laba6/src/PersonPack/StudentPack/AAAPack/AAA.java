package PersonPack.StudentPack.AAAPack;
import PersonPack.StudentPack.Student;

import java.util.Date;
public class AAA implements Student {
    private String Surname;
    private String Name;
    private String Fathername;
    private Date Birthday;
    private Date FirstDate;
    private String Univer;


    public void setFirstDate(Date d) {
        FirstDate = d;
    }

    public Date getFirstDate() {
        return FirstDate;
    }

    public void setUniversity(String u) {
       if(u.length()<LimitUniversityLength) {
           Univer = u;
       }
    }

    public String getUniversity() {
        return Univer;
    }

    public void setSurname(String surname) {
        Surname = surname;
    }

    public void setName(String name) {
        Name = name;
    }

    public void setFathername(String fathername) {
        Fathername = fathername;
    }

    public void setBirthday(int yyyy, int mm, int dd) {
        if (this.Limityyy < yyyy) this.Birthday = new Date(yyyy, mm, dd);
    }

    public String getSurname() {
        return Surname;
    }

    public String getName() {
        return Name;
    }

    public String getFathername() {
        return Fathername;
    }

    public Date getBirthday() {
        return Birthday;
    }
}
