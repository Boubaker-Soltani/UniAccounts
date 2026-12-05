package observer;

import logging.AuditLogger;
import model.StudentAccount;

// هذا هو المراقب الأول، يسجل الأحداث لي تصرا على حساب الطالب.
public class AuditObserver implements AccountObserver {

    // نجيبو سجل التدقيق باش نسجلو فيه الأحداث.
    private AuditLogger logger = AuditLogger.getInstance();

    // هذي الدالة تتنفذ كي يوصل إشعار بحدث جديد.
    @Override
    public void onAccountEvent(String eventType, StudentAccount account) {

        // نسجلو نوع الحدث ورقم حساب الطالب في سجل التدقيق.
        logger.log("OBSERVER_AUDIT: [" + eventType + "] للطالب: " + account.getId());
    }
}
