package Strategy;

// json تصدير بصيغة 
import java.util.List;

import model.StudentAccount;

public class JsonExport implements ExportStrategy { // تطبق واجهة استراتيجية التصدير json خوارزمية

    @Override
    public String export(List<StudentAccount> accounts) {

        /*
         * StringBuilder من نوع json نعرف
         * وظيفته انه يسمح ببناء النصوص وتعديلها تدريجيا
         * كل مرة String دون اتشاء كائن جديد
         */
        StringBuilder json = new StringBuilder();

        // JSON بداية مصفوفة
        json.append("[\n");

        for (int i = 0; i < accounts.size(); i++) {

            StudentAccount account = accounts.get(i);

            json.append("  {\n");

            json.append("    \"id\": \"")
                    .append(account.getId())
                    .append("\",\n");

            json.append("    \"name\": \"")
                    .append(account.getFullName())
                    .append("\",\n");
            json.append("    \"major\": \"")
                    .append(account.getMajor())
                    .append("\",\n");
            json.append("    \"level\": \"")
                    .append(account.getLevel())
                    .append("\",\n");

            json.append("    \"status\": \"\"\n");

            json.append("  }");

            // فاصلة بين الكائنات فقط
            if (i < accounts.size() - 1) {
                json.append(",");
            }

            json.append("\n");
        }

        // JSON نهاية مصفوفة
        json.append("]");

        return json.toString(); // الى نص json تحويل
    }
}