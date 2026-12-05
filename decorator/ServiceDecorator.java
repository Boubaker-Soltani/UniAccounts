package decorator;

// هذا الكلاس يمثل الخدمة الأساسية تاع الطالب في نمط Decorator
public class BasicStudentService implements StudentService {

    // نطبقو الدالة لي ترجع وصف الخدمة
    @Override
    public String getDescription() {
        return "الخدمات الأكاديمية الأساسية";
    }

    // نطبقو الدالة لي ترجع سعر الخدمة
    @Override
    public double getCost() {
        return 0.0; // الخدمة الأساسية مجانية
    }
}
