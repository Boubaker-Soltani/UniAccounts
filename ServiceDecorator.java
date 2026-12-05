package decorator;// هذا الملف تابع للحزمة decorator

// Pattern: Decorator
// Abstract Decorator: هذا كلاس مجرد (ما نقدرش ننشؤوا منو كائن مباشرة)
// دوره يسمح لنا نزيدوا خدمات إضافية للخدمة الأساسية
public abstract class ServiceDecorator implements StudentService {

    // هنا عرفنا متغير نخزنوا فيه الخدمة اللي حابين نزيدولها خدمة أخرى
    // protected معناها نقدروا نستعملوه داخل هذا الكلاس والكلاسات اللي ترث منو
    // StudentService هو نوع الخدمة اللي راح نستقبلوها
    protected StudentService decoratedService;
    // هذا هو Constructor (الباني)
    // يستقبل الخدمة اللي حابين نغلفوها أو نزيدولها خدمات
    public ServiceDecorator(StudentService service) {

        // نخزنوا الخدمة اللي استقبلناها داخل decoratedService
        this.decoratedService = service;
    }

    // هذي الدالة ترجع وصف الخدمة
    @Override
    public String getDescription() {

        // نجيبو وصف الخدمة القديمة ونرجعوه
        // يعني ما نضيعوش الخدمات اللي كانت موجودة من قبل
        return decoratedService.getDescription();
    }

    // هذي الدالة ترجع تكلفة الخدمة
    @Override
    public double getCost() {
        // نجيبو تكلفة الخدمة القديمة ونرجعوها
        // الخدمات الجديدة تقدر تزيد على هذي التكلفة في الكلاسات الأخرى
        return decoratedService.getCost();
    }

}
