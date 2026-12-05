package observer;
import model.StudentAccount;

// هذي واجهة تحدد الدالة لي تستقبل إشعارات تغييرات حساب الطالب.
public interface AccountObserver {

    // نستعملوها باش نعلمو المراقبين بأي حدث يصرا على حساب الطالب.
    void onAccountEvent(String eventType, StudentAccount account);
}
