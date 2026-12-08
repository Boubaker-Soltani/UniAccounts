import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import Strategy.CsvExport;
import Strategy.JsonExport;
import composite.UniversityGroup;
import facade.UniAccountsFacade;
import model.StudentAccount;
import repos.AccountRepository;

public class Main {

    public static void main(String[] args) {

        UniAccountsFacade facade = new UniAccountsFacade(); // Facade: نقطة الدخول الوحيدة

        // ------------------------------------------------------------
        // TODO 1: add 2 new students (Builder)
        // ------------------------------------------------------------
        System.out.println("TODO 1 : Add 2 new students");

        StudentAccount student1 = new StudentAccount.Builder("20260001", "Amine Haddad", "amine.haddad@univ.dz")
                .phone("0555123456")
                .level("L2")
                .major("Computer Science")
                .scholarship(true)
                .courses(Arrays.asList("Operating Systems", "Databases", "Java"))
                .build();

        StudentAccount student2 = new StudentAccount.Builder("20260002", "Sara Meziane", "sara.meziane@univ.dz")
                .level("L1")
                .major("Computer Science")
                .build();

        facade.registerStudent(student1);
        facade.registerStudent(student2);

        // ------------------------------------------------------------
        // TODO 2: import legacy students (Adapter)
        // ------------------------------------------------------------
        List<StudentAccount> imported = facade.importLegacyStudents();

        System.out.println("TODO 2 : Import legacy students");

        facade.importLegacyStudents();
        System.out.println();

        // ------------------------------------------------------------
        // TODO 3: print the structure of the university (Composite)
        // -----------------------------------------------------------
        System.out.println("TODO 3 : University structure");
        List<StudentAccount> all = new ArrayList<>();
        all.add(student1);
        all.add(student2);
        all.addAll(imported); // القائمة التي رجعتها importLegacyStudents()

        UniversityGroup university = buildUniversity();

        System.out.println("--- University Structure ---");
        university.print(""); // Composite: طباعة عودية للشجرة
        System.out.println("Total accounts: " + university.getAccountCount());
        System.out.println("TODO 7 : Export students (CSV + JSON)");
        // ------------------------------------------------------------
        // TODO 4: export with CSV + JSON (Strategy)
        // ------------------------------------------------------------

        facade.exportAccountsData(new CsvExport());
        facade.exportAccountsData(new JsonExport());

        // ------------------------------------------------------------
        // TODO 5: show the audit logs (Singleton: AuditLogger)
        // ------------------------------------------------------------
        System.out.println("TODO 8 : Audit logs");

        facade.printAuditLogs();
    }

    private static UniversityGroup buildUniversity() {
        AccountRepository repo = AccountRepository.getRepository();
        UniversityGroup university = new UniversityGroup("University");

        UniversityGroup scienceFaculty = new UniversityGroup("Faculty of Science and Technology");
        UniversityGroup csDept = new UniversityGroup("Department of Computer Science");
        UniversityGroup l1 = new UniversityGroup("Group L1");
        UniversityGroup l2 = new UniversityGroup("Group L2");
        UniversityGroup l3 = new UniversityGroup("Group L3");

        UniversityGroup gradFaculty = new UniversityGroup("Faculty of Postgraduate Studies");
        UniversityGroup advDept = new UniversityGroup("Department of Advanced Computing");
        UniversityGroup m1 = new UniversityGroup("Group M1");
        UniversityGroup m2 = new UniversityGroup("Group M2");

        csDept.add(l1);
        csDept.add(l2);
        csDept.add(l3);
        scienceFaculty.add(csDept);
        advDept.add(m1);
        advDept.add(m2);
        gradFaculty.add(advDept);
        university.add(scienceFaculty);
        university.add(gradFaculty);

        for (StudentAccount s : repo.getAllAccounts()) {
            switch (s.getLevel()) {
                case "L1" -> l1.add(s);
                case "L2" -> l2.add(s);
                case "L3" -> l3.add(s);
                case "M1" -> m1.add(s);
                case "M2" -> m2.add(s);
                default -> {
                }
            }
        }
        return university;
    }
}
