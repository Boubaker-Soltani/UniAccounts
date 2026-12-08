package composite;

// هنا استوردنا ArrayList باش نقدروا ننشؤوا قائمة ونزيدوا فيها عناصر
import java.util.ArrayList;

// هنا استوردنا List وهي اللي تسمحلنا نخزنو مجموعة من العناصر في قائمة
import java.util.List;
// Pattern: Composite
// هذا الكلاس يمثل مجموعة في الجامعة، كيما الكلية ولا القسم ولا الفوج
// implements معناها هذا الكلاس يطبق الواجهة UniversityComponent
public class UniversityGroup implements UniversityComponent {

    // متغير نخزنو فيه اسم المجموعة، مثلاً كلية العلوم ولا قسم الإعلام الآلي
    private String name;

    // هنا أنشأنا قائمة اسمها children باش نخزنو فيها العناصر التابعة لهذي المجموعة
    // مثلاً الكلية تخزن الأقسام، والقسم يخزن الأفواج
    // new ArrayList<>() معناها أنشأنا قائمة جديدة وفارغة
    private List<UniversityComponent> children = new ArrayList<>();

    // هذا هو Constructor (الباني)، يتنفذ كي ننشؤوا مجموعة جديدة
    // يستقبل اسم المجموعة ويحطو في المتغير name
    public UniversityGroup(String name) {

        // this.name معناها المتغير name الخاص بالكلاس
        // والجهة الثانية name هي القيمة اللي استقبلناها
        this.name = name;
    }

    // هذي الدالة نستخدموها باش نزيدوا عنصر جديد داخل المجموعة
    // component هو العنصر اللي حابين نضيفوه
    public void add(UniversityComponent component) {

        // نضيفوا العنصر إلى قائمة الأبناء children
        children.add(component);
    }


    // هذي الدالة نستخدموها باش نحذفوا عنصر من المجموعة
    // component هو العنصر اللي حابين نحذفوه
    public void remove(UniversityComponent component) {

        // نحذفوا العنصر من قائمة الأبناء
        children.remove(component);
    }

    @Override
    public void print(String indent) {
    System.out.println(indent + "+ " + name + "  [" + getAccountCount() + " accounts]");
    for (UniversityComponent child : children) {
        child.print(indent + "    ");
    }
}


    // Override معناها رانا نعيدوا تنفيذ دالة موجودة في الواجهة
    // هذي الدالة ترجع اسم المجموعة
    @Override
    public String getName() {

        // نرجعوا الاسم اللي خزناه في المتغير name
        return name;
    }

    // هذي الدالة تحسب العدد الإجمالي لحسابات الطلبة داخل المجموعة
    @Override
    public int getAccountCount() {

        // نبدأوا العداد من صفر، لأننا ما حسبنا حتى حساب
        int count = 0;

        // ندوروا على جميع العناصر الموجودة داخل قائمة children
        // child يمثل كل عنصر نلقاوه في القائمة
        for (UniversityComponent child : children) {

            // نحسبوا حسابات العنصر الحالي ونزيدوها للعداد count
            // إذا كان العنصر قسم، يحسب الحسابات الموجودة داخل القسم
            // وإذا كان طالب، يرجع 1
            // هذي تسمى Recursion (الاستدعاء العودي)
            count += child.getAccountCount();
        }

        // في الأخير نرجعوا العدد الإجمالي اللي حسبناه
        return count;
    }

}
