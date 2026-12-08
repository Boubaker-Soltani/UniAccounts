package Observer;

import java.util.HashMap;
import java.util.Map;

import model.StudentAccount;

public class AdminDashboard implements Observer { // مراقب يعرض الاحداث ومرات حدوثها في واجهة التحكم عند المسؤول

    // تخزين الحدث كمفتاح + عرض مرات حدوثه
    private Map<String, Integer> eventCounts = new HashMap<>();

    @Override
    public void update(String event, StudentAccount account) {


        eventCounts.put( // كل مرة نضيف واحد لنفس الحدث
            event,
            eventCounts.getOrDefault(event, 0) + 1
        );

        System.out.println( // تحديث واجهة التحكم 
            "Dashboard updated: " + event
        );
    }

    // عرض جميع الاحدداث في لوحة التحكم
    public void printDashboard() {

        System.out.println("\n===== ADMIN DASHBOARD =====");

        for (Map.Entry<String, Integer> entry : eventCounts.entrySet()) {

            System.out.println(
                entry.getKey() + " : " + entry.getValue()
            );
        }

        System.out.println("===========================\n");
    }
}
