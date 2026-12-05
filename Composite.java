package model.composite;//أن هذا الملف موجود داخل مجلد composite الذي يوجد داخل model
import model.StudentAccount;
import java.util.ArrayList;
import java.util.List;

// Pattern: Composite
// Role: Component (الواجهة المشتركة لجميع عناصر الشجرة)
public interface Component {
    // دالة استعلام موحدة لحساب عدد الحسابات
    int countAccounts();
}
// Pattern: Composite
// Role: Leaf (عنصر مفرد بسيط لا يحتوي أبناء)
public class StudentAccountLeaf implements Component {
    private final StudentAccount account; // مرجع لحساب الطالب الأساسي

    public StudentAccountLeaf(StudentAccount account) {
        this.account = account;
    }

    // حساب العنصر المفرد يرجع دائماً 1
    @Override
    public int countAccounts() {
        return 1;
    }

    public StudentAccount getAccount() {
        return account;
    }
}

// Pattern: Composite
// Role: Composite (عقدة مركبة تُمثّل جامعة، كلية، قسم، أو فوج)
public class UniversityNode implements Component {
    private final String name; // اسم العقدة (مثال: كلية اعلام الي)
    private final List<Component> children = new ArrayList<>(); // قائمة الأبناء (قد تكون أوراقاً أو عقداً أخرى)

    public UniversityNode(String name) {
        this.name = name;
    }

    // إضافة عنصر جديد إلى الشجرة (ورقة أو عقدة فرعية)
    public void add(Component component) {
        children.add(component);
    }

    // حذف عنصر من الشجرة
    public void remove(Component component) {
        children.remove(component);
    }

    // تجميع عدد الحسابات عبر التكرار السلسلي على جميع الأبناء
    @Override
    public int countAccounts() {
        int total = 0;
        for (Component child : children) {
            total += child.countAccounts(); // استدعاء متعدد الأشكال (Polymorphic Call)
        }
        return total;
    }

    public String getName() {
        return name;
    }
}
