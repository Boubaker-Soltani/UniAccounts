package Strategy;

// CSV التصدير بصيغة 
import java.util.List;

import model.StudentAccount;

public class CsvExport implements ExportStrategy { // تطبق واجهة استراتيجية التصدير csv خوارزمية

    @Override
    public String export(List<StudentAccount> accounts) {

        /*
         * StringBuilder من نوع csv نعرف
         * وظيفته انه يسمح ببناء النصوص وتعديلها تدريجيا
         * كل مرة String دون اتشاء كائن جديد
         */
        StringBuilder csv = new StringBuilder();

        // الاعمدة
        csv.append("id,name,major,level,status\n");

        // تصدير حسابات الطلبة (نفصل بين المعلومات بالفاصلة)
        for (StudentAccount account : accounts) {

            csv.append(escapeCsv(account.getId()))
                    .append(",")
                    .append(escapeCsv(account.getFullName()))
                    .append(",")
                    .append(escapeCsv(account.getMajor()))
                    .append(",")
                    .append(escapeCsv(account.getLevel()))
                    .append(",")
                    .append("\n");
        }

        return csv.toString(); // الى نص csv تحويل
    }

    // ...معالجة حالات التي تحتوي فيها البيانات على فاصلة او علامات اقتباس
    private String escapeCsv(String value) {

        if (value == null) {
            return "";
        }

        if (value.contains(",") ||
                value.contains("\"") ||
                value.contains("\n") ||
                value.contains("\r")) {

            value = value.replace("\"", "\"\"");
            return "\"" + value + "\"";
        }

        return value;
    }
}
