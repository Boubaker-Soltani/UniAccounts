package model.decorator;

// 1. Interface الأساسي للخدمات
public interface StudentService {
    void useService();
    double getCost();
}

// 2. ConcreteComponent (الخدمة الأساسية للطالب)
public class BasicStudentService implements StudentService {
    @Override
    public void useService() {
        System.out.println("الخدمة الأساسية: وصول الحساب الجامعي الأكاديمي.");
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}

// 3. Abstract Decorator (المزخرف المجرّد)
public abstract class StudentServiceDecorator implements StudentService {
    protected final StudentService service;

    public StudentServiceDecorator(StudentService service) {
        this.service = service;
    }

    @Override
    public void useService() {
        service.useService();
    }

    @Override
    public double getCost() {
        return service.getCost();
    }
}

// 4. Concrete Decorators (الخدمات الإضافية)

// خدمة المكتبة
public class LibraryDecorator extends StudentServiceDecorator {
    public LibraryDecorator(StudentService service) {
        super(service);
    }

    @Override
    public void useService() {
        super.useService();
        System.out.println(" + إضافة خدمة المكتبة المركزية والكتب الإلكترونية.");
    }

    @Override
    public double getCost() {
        return super.getCost() + 500.0;
    }
}

// خدمة المطعم الجامعي
public class CanteenDecorator extends StudentServiceDecorator {
    public CanteenDecorator(StudentService service) {
        super(service);
    }

    @Override
    public void useService() {
        super.useService();
        System.out.println(" + إضافة خدمة الاشتراك في المطعم الجامعي.");
    }

    @Override
    public double getCost() {
        return super.getCost() + 1000.0;
    }
}

// خدمة شبكة الإنترنت High-Speed WiFi
public class WifiDecorator extends StudentServiceDecorator {
    public WifiDecorator(StudentService service) {
        super(service);
    }

    @Override
    public void useService() {
        super.useService();
        System.out.println(" + إضافة خدمة الاتصال بشبكة الإنترنت الجامعية.");
    }

    @Override
    public double getCost() {
        return super.getCost() + 300.0;
    }
}
