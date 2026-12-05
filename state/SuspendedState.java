package state;

import model.StudentAccount;

// هذي الحالة تمثل حساب الطالب لي راه معلّق.
public class SuspendedState implements AccountState {

    // نلغيو التعليق ونرجعو نفعلو حساب الطالب.
    @Override
    public void activate(StudentAccount account) {
        System.out.println("-> Account suspension cancelled. Account reactivated: " + account.getId());
        account.setState(new ActiveState());
    }

    // إذا كان الحساب معلّق من قبل، نعلمو بلي راه معلّق بالفعل.
    @Override
    public void suspend(StudentAccount account) {
        System.out.println("⚠️ Account is already suspended.");
    }

    // نغلقو الحساب المعلّق ونبدلو حالتو إلى Closed.
    @Override
    public void close(StudentAccount account) {
        System.out.println("-> Suspended account closed: " + account.getId());
        account.setState(new ClosedState());
    }

    // نمنعو الطالب من الدخول للنظام لأن حسابه معلّق.
    @Override
    public void accessSystem(StudentAccount account) {
        System.out.println("⛔ Access denied: Account is currently suspended!");
    }
}
