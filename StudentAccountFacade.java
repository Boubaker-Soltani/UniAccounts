//مشكوك في امره كود بش نبعد نرجعله نا قدها وقدود
package model.facade;

import model.StudentAccount;

// أصناف وهمية تُمثل الأنظمة الفرعية (Subsystems) المشاركة في العملية
class AccountRepository {
    public void save(StudentAccount account) {
        System.out.println("[المستودع]: تم حفظ الحساب " + account.getId() + " في القاعدة المركزية.");
    }
}

class AuditLogger {
    public void log(String message) {
        System.out.println("[سجل التدقيق]: " + message);
    }
}

class NotificationService {
    public void sendWelcomeEmail(StudentAccount account) {
        System.out.println("[الإشعارات]: إرسال بريد ترحيبي إلى " + account.getEmail());
    }
}

// Pattern: Facade
// Role: Facade (الصنف الواجهة الذي يجمع وينسق العمليات المعقدة)
public class StudentAccountFacade {
    // مراجع الأصناف والأنظمة الفرعية
    private final AccountRepository repository;
    private final AuditLogger logger;
    private final NotificationService notificationService;

    // المنشئ يقوم بتهيئة الأنظمة الفرعية
    public StudentAccountFacade() {
        this.repository = new AccountRepository();
        this.logger = new AuditLogger();
        this.notificationService = new NotificationService();
    }

    // دالة واحدة مبسطة تُخفي تعقيد الخطوات المتعددة عن العميل
    public void registerStudent(StudentAccount account) {
        System.out.println("--- بدء عملية تسجيل الطالب عبر الـ Facade ---");
        
        // 1. حفظ الحساب في المستودع الرئيسي
        repository.save(account);
        
        // 2. تسجيل العملية في سجل التدقيق
        logger.log("تسجيل طالب جديد: " + account.getFullName() + " (ID: " + account.getId() + ")");
        
        // 3. إرسال بريد الإشعار
        notificationService.sendWelcomeEmail(account);
        
        System.out.println("--- تمت عملية التسجيل بنجاح دون إشغال العميل بالتفاصيل ---\n");
    }
}
