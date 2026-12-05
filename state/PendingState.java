package state;

import model.StudentAccount;

// هذي الحالة تمثل حساب الطالب لي مازال يستنى التفعيل.
public class PendingState implements AccountState {

    // هذي الدالة تفعل حساب الطالب وتبدل حالتو إلى Active.
    @Override
    public void activate(StudentAccount account) {
        System.out.println("-> Account activated: " + account.getId());
        account.setState(new ActiveState());
    }

    // ما نقدرش نعلقو حساب مازال يستنى التفعيل.
    @Override
    public void suspend(StudentAccount account) {
        System.out.println("❌ Error: Cannot suspend an account pending activation.");
    }

    // نغلقو الحساب مباشرة ونبدلو حالتو إلى Closed.
    @Override
    public void close(StudentAccount account) {
        System.out.println("-> Account closed directly from pending state.");
        account.setState(new ClosedState());
    }

    // نمنعو الطالب من الدخول للنظام حتى يتفعل حسابه.
    @Override
    public void accessSystem(StudentAccount account) {
        System.out.println("🔒 Access denied: Account is pending activation.");
    }
}
