package Adapter;

import java.util.List;
import model.StudentAccount;

//Target interface
public interface StudentImporter {
    List<StudentAccount> importStudents();
}
