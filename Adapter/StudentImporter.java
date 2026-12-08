package Adapter;

import java.util.List;
import model.StudentAccount;

//Target interface واجهة النظام الحالية
public interface StudentImporter {
    List<StudentAccount> importStudents(); // تصدير حسابات الطلبة
}
