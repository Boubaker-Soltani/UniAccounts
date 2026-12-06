package Strategy;
// Strategy النمط الاستراتيجي 

import java.util.List;

import model.StudentAccount;

public interface ExportStrategy { // واجهة تصدير حسابات الطلبة

    String export(List<StudentAccount> accounts); // دالة تقوم بالتصدير

}