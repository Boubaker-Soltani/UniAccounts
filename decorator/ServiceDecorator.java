package decorator;

// هذا الكلاس يمثل الخدمة الأساسية تاع الطالب في نمط Decorator
public class ServiceDecorator implements StudentService {

    protected StudentService service;

    public ServiceDecorator(StudentService service) {
        this.service = service;
    }

    // نطبقو الدالة لي ترجع وصف الخدمة
    @Override
    public String getDescription() {
        return "Basic Academic Service";
    }

    // نطبقو الدالة لي ترجع سعر الخدمة
    @Override
    public double getCost() {
        return 0.0; // الخدمة الأساسية مجانية
    }
}
