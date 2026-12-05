package facade;

import model.StudentAccount;
import repos.AccountRepository;
import logging.AuditLogger;
import observer.*;
import strategy.*;
import adapter.*;
import decorator.*;
import java.util.List;

// هذا الكلاس يجمع الخدمات المختلفة ويسهّل التعامل مع النظام (Facade).
public class UniAccountsFacade {

    // نعرفو المتغيرات لي نحتاجوها في النظام.
    private AccountRepository repository;
    private AuditLogger logger;
    private AccountSubject eventManager;

    // هذا هو Constructor لي يجهز الخدمات عند إنشاء Facade.
    public UniAccountsFacade() {

        // نجيبو مستودع الحسابات باستعمال Singleton.
        this.repository = AccountRepository.getRepository();

        // نجيبو سجل الأحداث باستعمال Singleton.
        this.logger = AuditLogger.getInLogger();

        // ننشئو المسؤول على إرسال الإشعارات.
        this.eventManager = new AccountSubject();

        // نسجلو المراقبين باش يستقبلو الإشعارات.
        eventManager.attach(new AuditObserver());
        eventManager.attach(new EmailNotifier());
        eventManager.attach(new AdminDashboard());
    }

    // 1. نسجلو طالب جديد باستعمال Builder و Repository و Observer.
    public StudentAccount registerStudent(String id, String fullName, String email, String level) {

        // ننشئو حساب الطالب ونحددو المستوى تاعو.
        StudentAccount account = new StudentAccount.Builder(id, fullName, email)
                .level(level)
                .build();

        // نضيفو حساب الطالب إلى المستودع.
        repository.addAccount(account);

        // نعلمو المراقبين بلي تسجل طالب جديد.
        eventManager.notifyObservers("REGISTER", account);

        // نرجعو حساب الطالب لي تسجل.
        return account;
    }

    // 2. نفعلو حساب الطالب باستعمال State و Observer.
    public void activateAccount(String id) {

        // نبحثو على حساب الطالب باستعمال المعرف تاعو.
        StudentAccount acc = repository.getAccount(id);

        // نتأكدو بلي الحساب موجود.
        if (acc != null) {

            // نفعلو حساب الطالب حسب حالتو الحالية.
            acc.activate();

            // نعلمو المراقبين بلي الحساب تفعل.
            eventManager.notifyObservers("ACTIVATE", acc);
        }
    }

    // 3. نستوردو حسابات الطلبة القدامى باستعمال Adapter.
    public void importLegacyStudents(LegacyStudentSystem legacySystem) {

        // ننشئو Adapter باش نحولو البيانات القديمة إلى الصيغة الجديدة.
        LegacyStudentAdapter adapter = new LegacyStudentAdapter(legacySystem);

        // نجيبو حسابات الطلبة بعد تحويلها.
        List<StudentAccount> oldAccounts = adapter.getAdaptedAccounts();

        // ندورو على جميع حسابات الطلبة القدامى.
        for (StudentAccount acc : oldAccounts) {

            // نضيفو كل حساب إلى مستودع الحسابات.
            repository.addAccount(acc);

            // نعلمو المراقبين بعملية الاستيراد.
            eventManager.notifyObservers("IMPORT_LEGACY", acc);
        }
    }

    // 4. نصدر بيانات الحسابات باستعمال Strategy.
    public String exportData(ExportStrategy strategy) {

        // نصدر جميع الحسابات بالطريقة لي يختارها المستخدم.
        return strategy.export(repository.getAllAccounts());
    }
}
