package decorator;

// هذا هو المزخرف الثالث، يزيد خدمة الإنترنت السريع للخدمة الأصلية.
public class InternetServiceDecorator extends ServiceDecorator {

    // نستقبلو الخدمة ونبعثوها للكلاس الأب.
    public InternetServiceDecorator(StudentService service) {
        super(service);
    }

    // نزيدو خدمة إنترنت الفايبر لوصف الخدمة.
    @Override
    public String getDescription() {
        return super.getDescription() + " + إنترنت الفايبر";
    }

    // نزيدو 800 دج لسعر الخدمة.
    @Override
    public double getCost() {
        return super.getCost() + 800.0;
    }
}
