package Strategy;

// الذي ينفذ خوارزمية تصدير معينة ويخفي التفاصيل الداخلية Context

import java.util.List;

import model.StudentAccount;

public class AccountExporter {
    private ExportStrategy strategy; // تعريف استراتيجية

    public AccountExporter(ExportStrategy strategy) { // (csv - json) تمرير نوع الاستراتيجة
        this.strategy = strategy;
    }

    // تغيير نوع الاستراتيجية
    public void setStrategy(ExportStrategy strategy) {
        this.strategy = strategy;
    }

    public String export(List<StudentAccount> accounts) { // دالة التصدير

        return strategy.export(accounts); // التصدير حسب نوع الخوارزمية
    }
}
