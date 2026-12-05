package decorator;

// هذا هو المزخرف الأول، يزيد خدمة المكتبة الرقمية للخدمة الأساسية.
public class LibraryServiceDecorator extends ServiceDecorator {

    // نستقبلو الخدمة ونبعثوها للكلاس الأب.
    public LibraryServiceDecorator(StudentService service) {
        super(service);
    }

    // نزيدو المكتبة الرقمية لوصف الخدمة.
    @Override
    public String getDescription() {
        return super.getDescription() + " + المكتبة الرقمية";
    }

    // نزيدو 500 دج لسعر الخدمة.
    @Override
    public double getCost() {
        return super.getCost() + 500.0;
    }
}
