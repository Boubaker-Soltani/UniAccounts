public class UniAccountsFacade {
    private AccountRepository repository = AccountRepository.getRepository();
    private LegacyStudentAdapter legacyAdapter = new LegacyStudentAdapter(new LegacyStudentSystem());
    private AccountSubject eventManager = new AccountSubject();

    public UniAccountsFacade() {
        eventManager.addObserver(new EmailNotifier());
        eventManager.addObserver(new AuditObserver());
    }

    public void registerNewStudent(StudentAccount student) {
        repository.addAccount(student);
        eventManager.notifyObservers("CREATE", student.getId());
    }

    public void importLegacyData() {
        List<StudentAccount> legacyStudents = legacyAdapter.fetchAndConvert();
        for (StudentAccount acc : legacyStudents) {
            repository.addAccount(acc);
            eventManager.notifyObservers("IMPORT", acc.getId());
        }
    }

    public void exportData(ExportStrategy strategy) {
        strategy.export(new ArrayList<>(repository.getAllAccounts()));
    }
}
