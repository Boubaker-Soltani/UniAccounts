package decorator;

// هذا هو المزخرف الثاني، يزيد خدمة المطعم الجامعي للخدمة الأصلية.
public class DiningServiceDecorator extends ServiceDecorator {

    // نستقبلو الخدمة ونبعثوها للكلاس الأب.
    public DiningServiceDecorator(StudentService service) {
        super(service);
    }

    // نزيدو المطعم الجامعي لوصف الخدمة.
    @Override
    public String getDescription() {
        return super.getDescription() + " + المطعم الجامعي";
    }

    // نزيدو 1200 دج لسعر الخدمة.
    @Override
    public double getCost() {
        return super.getCost() + 1200.0;
    }
}
