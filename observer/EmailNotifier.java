package observer;

import model.StudentAccount;

// هذا هو المراقب الثاني، مسؤول على إرسال إشعار للطالب عبر البريد الإلكتروني.
public class EmailNotifier implements AccountObserver {

    // هذي الدالة تتنفذ كي يوصل إشعار بحدث جديد على حساب الطالب.
    @Override
    public void onAccountEvent(String eventType, StudentAccount account) {

        // نطبعو رسالة تعلم الطالب بالعملية لي صرات على حسابه.
        System.out.println("📧 [Email Sent to " + account.getEmail()
                + "]: تم تنفيذ عملية (" + eventType + ") على حسابك.");
    }
}
