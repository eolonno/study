import PersonPack.StudentPack.AAAPack.AAA;

import java.util.Date;

public class Psvm {
    public static void main(String[] args) {

        AAA aaa = new AAA();
        aaa.setBirthday(2000, 12, 15);
        aaa.setFathername("Sergeevich");
        aaa.setName("Ivan");
        aaa.setSurname("Denisyuk");
        aaa.setUniversity("BSTU");
        aaa.setFirstDate(new Date(2017,8,20));

        System.out.println(aaa.getName());
        System.out.println(aaa.getSurname());
        System.out.println(aaa.getFathername());
        System.out.println(aaa.getBirthday());
        System.out.println(aaa.getUniversity());
        System.out.println(aaa.getFirstDate());
    }
}
