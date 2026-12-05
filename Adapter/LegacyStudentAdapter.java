package Adapter;

import java.util.ArrayList;
import java.util.List;
import model.StudentAccount;;

public class LegacyStudentAdapter implements StudentImporter {

    private LegacyStudentSystem legacySystem;

    public LegacyStudentAdapter(LegacyStudentSystem legacySystem) {
        this.legacySystem = legacySystem;
    }

    @Override
    public List<StudentAccount> importStudents() {
        List<String> records = legacySystem.fetchRecords();

        List<StudentAccount> students = new ArrayList<>();

        for (String record : records) {

            String[] parts = record.split(";");

            String id = parts[0];
            String lastName = parts[1];
            String firstName = parts[2];
            String email = parts[3];
            String level = parts[4];

            String fullName = firstName + " " + lastName;

            StudentAccount student = new StudentAccount.Builder(id, fullName, email)
                                                        .level(level)
                                                        .build();

            students.add(student);
        }

        return students;
    }

}

