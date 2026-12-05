package decorator;// هذا الملف تابع للحزمة decorator

// Pattern: Decorator
// Concrete Component: هذا هو العنصر الأساسي اللي نبدأو منه
// يعني الخدمات الأساسية اللي يستفاد منها الطالب
public class BasicStudentService implements StudentService {

    // Override معناها رانا نطبقو دالة موجودة في الواجهة StudentService
   // هذي الدالة ترجع وصف الخدمات اللي يستفاد منها الطالب
    @Override
    public String getDescription() {

        // نرجعو نص يوضح بلي الطالب عندو الخدمات الأكاديمية الأساسية
        return "الخدمات الأكاديمية الأساسية";
    }
    // هذي الدالة مسؤولة على حساب تكلفة الخدمات
    @Override
    public double getCost() {

        // نرجعو 0.0 لأن الخدمات الأساسية مجانية وما عندها حتى تكلفة
        return 0.0;
    }

}
