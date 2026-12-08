package state;

import model.StudentAccount;

// Pattern: State (Interface)
// تضمن الواجهة العمليات المتاحة في دورة حياة الحساب
public interface AccountState {
    void activate(StudentAccount account);
    void suspend(StudentAccount account);
    void close(StudentAccount account);
    void accessSystem(StudentAccount account);
}
