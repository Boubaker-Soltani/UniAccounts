package state;

import model.StudentAccount;

// هذي الحالة تمثل حساب الطالب لي راه مفعّل.
public class ActiveState implements AccountState {

    // إذا كان الحساب مفعّل من قبل، نعلمو بلي راه مفعّل بالفعل.
    @Override
    public void activate(StudentAccount account) {
        System.out.println("⚠️ Account is already active.");
    }

    // نعلقو حساب الطالب ونبدلو حالتو إلى Suspended.
    @Override
    public void suspend(StudentAccount account) {
        System.out.println("-> Account suspended: " + account.getId());
        account.setState(new SuspendedState());
    }

    // نغلقو الحساب بسبب التخرج أو الانسحاب.
    @Override
    public void close(StudentAccount account) {
        System.out.println("-> Account closed (Graduation/Withdrawal): " + account.getId());
        account.setState(new ClosedState());
    }

    // نسمحو للطالب بالدخول إلى النظام لأن حسابه مفعّل.
    @Override
    public void accessSystem(StudentAccount account) {
        System.out.println("✅ Successfully logged in with active account: " + account.getId());
    }
}
