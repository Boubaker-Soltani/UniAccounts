package facade;

import model.StudentAccount;
import repos.AccountRepository;
import logging.AuditLogger;
import Adapter.LegacyStudentAdapter;
import Adapter.LegacyStudentSystem;
import Observer.Subject;
import Observer.Observer;
import Observer.EmailNotifier;
import Observer.AuditObserver;
import Strategy.ExportStrategy;
import composite.UniversityComponent;

import java.util.ArrayList;
import java.util.List;


// Facade Pattern

public class UniAccountsFacade {

    // Subsystem components
    private final AccountRepository repository;
    private final AuditLogger logger;
    private final LegacyStudentAdapter legacyAdapter;
    private final Subject eventManager;

    
    // ربط الواجهة الانظمة الفرعية
    
    public UniAccountsFacade() {
        // Access centralized Singleton services from Phase 1
        this.repository = AccountRepository.getRepository();
        this.logger = AuditLogger.getInLogger();

        // ربط النظام القديم
        this.legacyAdapter = new LegacyStudentAdapter(new LegacyStudentSystem());

        // Initialize Event Manager and register default Observers (Observer Pattern)
        this.eventManager = new Subject();
        this.eventManager.attach(new EmailNotifier());
        this.eventManager.attach(new AuditObserver());

        logger.log("UniAccountsFacade initialized and connected to all subsystems successfully.");
    }

    // تسجيل طالب جديد
    public boolean registerStudent(StudentAccount student) {
        if (student == null || repository.exist(student.getId())) {
            System.out.println("❌ Registration Failed: Account already exists or invalid data.");
            return false;
        }

        // تخزينه في المستودع
        repository.addAccount(student);

        // (EmailNotifier, AuditObserver) اشعار المراقبين
        eventManager.notify("ACCOUNT_CREATED", student);
        return true;
    }

    // رفع النظام القديم 
    public List<StudentAccount> importLegacyStudents() {
        System.out.println("\n--- Starting Legacy Student Data Import ---");
        List<StudentAccount> legacyAccounts = legacyAdapter.importStudents();
        int importedCount = 0;

        for (StudentAccount acc : legacyAccounts) { // حفظ الطلبة القدامى في المستودع
            if (!repository.exist(acc.getId())) {
                repository.addAccount(acc);
                eventManager.notify("ACCOUNT_IMPORTED", acc);
                importedCount++;
            }
        }

        logger.log("Imported " + importedCount + " legacy student accounts into the system.");
        System.out.println("✅ Import Completed: Successfully added " + importedCount + " legacy accounts.");
        return legacyAccounts;
    }

    // تصدير حسابات الطلبة
    public void exportAccountsData(ExportStrategy strategy) {
        if (strategy == null) {
            System.out.println("❌ Export Failed: No export strategy provided.");
            return;
        }
        System.out.println("\n--- Executing Data Export ---");
        List<StudentAccount> allAccounts = repository.getAllAccounts();
        String exportFile = strategy.export(allAccounts);
        System.out.println(exportFile);
        logger.log("Exported " + allAccounts.size() + " student records using " + strategy.getClass().getSimpleName() + ".");
    }

   // عرض هيكل الجامعة
    public void printStructureStatistics(UniversityComponent node) {
        if (node != null) {
            System.out.println("📊 Structure Statistics [" + node.getName() + "]: " 
                    + node.getAccountCount() + " total students.");
        }
    }

    // اضافة مراقب جديد
    public void registerObserver(Observer observer) {
        this.eventManager.attach(observer);
    }

    // عرض السجل
    public void printAuditLogs() {
        System.out.println("\n--- Centralized Audit Logs ---");
        logger.showLogs();
    }
}
