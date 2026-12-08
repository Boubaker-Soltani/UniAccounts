package composite;
// هذا الكلاس ينتمي إلى الحزمة composite
// Pattern: Composite
// Component Interface: الواجهة المشتركة لجميع عناصر تع الجامعة
public interface UniversityComponent {
// دالة ترجع اسم العنصر، مثلاً اسم الجامعة أو الكلية أو الطالب
String getName();
default void print(String indent) {
    System.out.println(indent + "- " + getName());
}
// دالة ترجع العدد الإجمالي لحسابات الطلبة الموجودة داخل العنصر
int getAccountCount();

// هنا كاين ملاحظه مهمه هذه واجهة، لذلك نحدد الدوال فقط دون كتابة طريقة تنفيذها هنا
}
