package dz.univ.uniaccounts.facade;

import dz.univ.uniaccounts.core.StudentAccount;
import dz.univ.uniaccounts.repository.AccountRepository;
import dz.univ.uniaccounts.logger.AuditLogger;
import dz.univ.uniaccounts.adapter.LegacyStudentAdapter;
import dz.univ.uniaccounts.adapter.LegacyStudentSystem;
import dz.univ.uniaccounts.observer.AccountSubject;
import dz.univ.uniaccounts.observer.AccountObserver;
import dz.univ.uniaccounts.observer.EmailNotifier;
import dz.univ.uniaccounts.observer.AuditObserver;
import dz.univ.uniaccounts.strategy.ExportStrategy;
import dz.univ.uniaccounts.composite.UniversityNode;

import java.util.ArrayList;
import java.util.List;

/**
 * [Facade Pattern]
 * UniAccountsFacade provides a simplified, unified interface to interact with 
 * the complex subsystems of the UniAccounts platform (Repository, Logger, 
 * Legacy Adapter, Observer Publisher, Strategy Exporters, and Composite structure).
 */
public class UniAccountsFacade {

    // Subsystem components
    private final AccountRepository repository;
    private final AuditLogger logger;
    private final LegacyStudentAdapter legacyAdapter;
    private final AccountSubject eventManager;

    /**
     * Constructor: Initializes and wires all underlying subsystems automatically.
     */
    public UniAccountsFacade() {
        // Access centralized Singleton services from Phase 1
        this.repository = AccountRepository.getRepository();
        this.logger = AuditLogger.getInLogger();

        // Initialize Legacy Adapter (Adapter Pattern)
        this.legacyAdapter = new LegacyStudentAdapter(new LegacyStudentSystem());

        // Initialize Event Manager and register default Observers (Observer Pattern)
        this.eventManager = new AccountSubject();
        this.eventManager.addObserver(new EmailNotifier());
        this.eventManager.addObserver(new AuditObserver());

        logger.log("UniAccountsFacade initialized and connected to all subsystems successfully.");
    }

    // =========================================================================
    // High-Level Operations (Simplified Client API)
    // =========================================================================

    /**
     * Registers a new student account in the repository and automatically triggers event notifications.
     * 
     * @param student The StudentAccount object to register.
     * @return true if registration succeeded; false otherwise.
     */
    public boolean registerStudent(StudentAccount student) {
        if (student == null || repository.exist(student.getId())) {
            System.out.println("❌ Registration Failed: Account already exists or invalid data.");
            return false;
        }

        // Store account in centralized Singleton repository
        repository.addAccount(student);

        // Notify observers (EmailNotifier, AuditObserver)
        eventManager.notifyObservers("CREATE", student.getId());
        return true;
    }

    /**
     * Imports legacy student records from the old system, converts them to new accounts, 
     * stores them in the repository, and triggers observer events in one simplified call.
     * 
     * @return The number of newly imported student accounts.
     */
    public int importLegacyStudents() {
        System.out.println("\n--- Starting Legacy Student Data Import ---");
        List<StudentAccount> legacyAccounts = legacyAdapter.fetchAndConvert();
        int importedCount = 0;

        for (StudentAccount acc : legacyAccounts) {
            if (!repository.exist(acc.getId())) {
                repository.addAccount(acc);
                eventManager.notifyObservers("IMPORT_LEGACY", acc.getId());
                importedCount++;
            }
        }

        logger.log("Imported " + importedCount + " legacy student accounts into the system.");
        System.out.println("✅ Import Completed: Successfully added " + importedCount + " legacy accounts.");
        return importedCount;
    }

    /**
     * Exports all student account data using a specified export strategy (CSV, JSON, etc.).
     * 
     * @param strategy The concrete ExportStrategy implementation to use.
     */
    public void exportAccountsData(ExportStrategy strategy) {
        if (strategy == null) {
            System.out.println("❌ Export Failed: No export strategy provided.");
            return;
        }
        System.out.println("\n--- Executing Data Export ---");
        List<StudentAccount> allAccounts = new ArrayList<>(repository.getAllAccounts());
        strategy.export(allAccounts);
        logger.log("Exported " + allAccounts.size() + " student records using " + strategy.getClass().getSimpleName() + ".");
    }

    /**
     * Displays total account statistics for an organizational node (Composite Pattern).
     * 
     * @param node The UniversityNode composite element (Faculty, Department, or Group).
     */
    public void printStructureStatistics(UniversityNode node) {
        if (node != null) {
            System.out.println("📊 Structure Statistics [" + node.getName() + "]: " 
                    + node.getAccountCount() + " total students.");
        }
    }

    /**
     * Adds an extra event observer to the system at runtime.
     * 
     * @param observer The AccountObserver instance to attach.
     */
    public void registerObserver(AccountObserver observer) {
        this.eventManager.addObserver(observer);
    }

    /**
     * Prints the chronological history of all operations recorded in the system.
     */
    public void printAuditLogs() {
        System.out.println("\n--- Centralized Audit Logs ---");
        logger.showLogs();
    }
}
