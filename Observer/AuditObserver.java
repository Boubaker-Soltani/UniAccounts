package Observer;

import logging.AuditLogger;
import model.StudentAccount;

public class AuditObserver implements Observer { // مراقب السجل الدقيق
    private AuditLogger logger;

    public AuditObserver() {
        this.logger = AuditLogger.getInLogger();
    }

    @Override
    public void update(String event, StudentAccount account) { // تسجيل الحدث في السجل الدقيق
        if (account != null) {
            logger.log(event + " : Student ID : " + account.getId() + ", Name : " + account.getFullName());
        }
    }
}
