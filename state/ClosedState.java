package state;

import model.StudentAccount;

// هذي الحالة تمثل حساب الطالب لي راه مغلق نهائياً.
public class ClosedState implements AccountState {

    // ما نقدروش نعاودو نفعلو حساب مغلق نهائياً.
    @Override
    public void activate(StudentAccount account) {
        System.out.println("❌ Error: A permanently closed account cannot be activated.");
    }

    // ما نقدروش نعلقو حساب راه مغلق بالفعل.
    @Override
    public void suspend(StudentAccount account) {
        System.out.println("❌ Error: Account is already closed.");
    }

    // نعلمو بلي الحساب مغلق من قبل.
    @Override
    public void close(StudentAccount account) {
        System.out.println("⚠️ Account is already closed.");
    }

    // نمنعو الطالب من الدخول للنظام لأن حسابه مغلق نهائياً.
    @Override
    public void accessSystem(StudentAccount account) {
        System.out.println("🔒 Access denied: This account is permanently closed.");
    }
}
