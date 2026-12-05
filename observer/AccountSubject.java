package observer;

import model.StudentAccount;
import java.util.ArrayList;
import java.util.List;

// هذا الكلاس مسؤول على تسيير المراقبين وإرسال الإشعارات ليهم.
public class AccountSubject {

    // قائمة نخزنو فيها جميع المراقبين المسجلين.
    private List<AccountObserver> observers = new ArrayList<>();

    // نضيفو مراقب جديد للقائمة.
    public void attach(AccountObserver observer) {
        observers.add(observer);
    }

    // نحذفو مراقب من القائمة.
    public void detach(AccountObserver observer) {
        observers.remove(observer);
    }

    // نرسلو إشعار لجميع المراقبين كي يصرا تغيير في حساب الطالب.
    public void notifyObservers(String eventType, StudentAccount account) {

        // ندورو على جميع المراقبين الموجودين في القائمة.
        for (AccountObserver observer : observers) {

            // نعلمو كل مراقب بالحدث لي صرا وحساب الطالب المعني.
            observer.onAccountEvent(eventType, account);
        }
    }
}
