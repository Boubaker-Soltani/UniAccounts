package Adapter;

import java.util.ArrayList;
import java.util.List;
import model.StudentAccount;;

public class LegacyStudentAdapter implements StudentImporter { // المكيف الذي يطبق الواجهة الحالية 

    private LegacyStudentSystem legacySystem; // ربط النظام القديم بالمكيف

    public LegacyStudentAdapter(LegacyStudentSystem legacySystem) {
        this.legacySystem = legacySystem;
    }

    @Override
    public List<StudentAccount> importStudents() {
        List<String> records = legacySystem.fetchRecords(); // الحصول على السجلات القديمة للطلبة

        List<StudentAccount> students = new ArrayList<>(); // قائمة تحتوي حسابات الطلبة

        for (String record : records) {

            String[] parts = record.split(";"); // (ID;LASTNAME;FIRSTNAME;EMAIL;LEVEL) الفصل بين المعلومات الشخصية للطلبة

            // تخزين معلومات بشكل منفصل
            String id = parts[0];
            String lastName = parts[1];
            String firstName = parts[2];
            String email = parts[3];
            String level = parts[4];

            String fullName = firstName + " " + lastName; // دمج الاسم واللقب

            StudentAccount student = new StudentAccount.Builder(id, fullName, email) // تعريف كائن يخزن المعلومات القديمة
                                                        .level(level)
                                                        .build();

            students.add(student); // اضافة الكائن الى قائمة الطلبة
        }

        return students; // ارجاع قائمة الطلبة
    }

}

