package observer;

import model.StudentAccount;
import java.util.HashMap;
import java.util.Map;

// هذا هو المراقب الثالث، مسؤول على حساب إحصائيات الأحداث.
public class AdminDashboard implements AccountObserver {

    // نخزنو فيها نوع كل حدث وعدد المرات لي صرا فيها.
    private Map<String, Integer> eventCounts = new HashMap<>();

    // هذي الدالة تتنفذ كي يوصل إشعار بحدث جديد.
    @Override
    public void onAccountEvent(String eventType, StudentAccount account) {

        // نزيدو واحد لعدد الأحداث من نفس النوع.
        eventCounts.put(eventType, eventCounts.getOrDefault(eventType, 0) + 1);

        // نعرضو العدد الإجمالي للأحداث في لوحة التحكم.
        System.out.println("📊 [AdminDashboard]: إجمالي الأحداث من نوع ("
                + eventType + ") أصبح: " + eventCounts.get(eventType));
    }
}
