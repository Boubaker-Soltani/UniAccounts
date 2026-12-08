package decorator;

// هذا هو النمط Decorator، وهنا نعرّفو الواجهة المشتركة تاع خدمات الطالب.
public interface StudentService {

    // هذي الدالة ترجع وصف الخدمة.
    String getDescription();

    // هذي الدالة ترجع تكلفة الخدمة.
    double getCost();
}
