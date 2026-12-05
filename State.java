package model.state;

import model.StudentAccount;

// 1. Interface الخاص بالحالة
public interface AccountState {
    void login(StudentAccountContext context);
    void activate(StudentAccountContext context);
    void suspend(StudentAccountContext context);
    void close(StudentAccountContext context);
    String getStateName();
}

// 2. Context (مستوعب الحالة ورابط كائن الحساب)
public class StudentAccountContext {
    private final StudentAccount account;
    private AccountState currentState;

    public StudentAccountContext(StudentAccount account) {
        this.account = account;
        this.currentState = new PendingState(); // الحالة الافتراضية عند الإنشاء هي PENDING
    }

    public void setState(AccountState state) {
        this.currentState = state;
    }

    public AccountState getState() {
        return currentState;
    }

    public StudentAccount getAccount() {
        return account;
    }

    public void login() {
        currentState.login(this);
    }

    public void activate() {
        currentState.activate(this);
    }

    public void suspend() {
        currentState.suspend(this);
    }

    public void close() {
        currentState.close(this);
    }
}

// 3. Concrete States (الحالات الملموسة)

// حالة: في انتظار التفعيل (PENDING)
public class PendingState implements AccountState {
    @Override
    public void login(StudentAccountContext context) {
        System.out.println("فشل الدخول: الحساب (" + context.getAccount().getId() + ") في انتظار التفعيل (PENDING).");
    }

    @Override
    public void activate(StudentAccountContext context) {
        System.out.println("تم تفعيل الحساب بنجاح.");
        context.setState(new ActiveState());
    }

    @Override
    public void suspend(StudentAccountContext context) {
        System.out.println("لا يمكن تعليق حساب غير مفعّل بعد.");
    }

    @Override
    public void close(StudentAccountContext context) {
        System.out.println("إغلاق الحساب قبل التفعيل.");
        context.setState(new ClosedState());
    }

    @Override
    public String getStateName() {
        return "PENDING";
    }
}

// حالة: نشط (ACTIVE)
public class ActiveState implements AccountState {
    @Override
    public void login(StudentAccountContext context) {
        System.out.println("تم تسجيل الدخول بنجاح للحساب النشط: " + context.getAccount().getFullName());
    }

    @Override
    public void activate(StudentAccountContext context) {
        System.out.println("الحساب مفعّل بالفعل.");
    }

    @Override
    public void suspend(StudentAccountContext context) {
        System.out.println("تم تعليق الحساب.");
        context.setState(new SuspendedState());
    }

    @Override
    public void close(StudentAccountContext context) {
        System.out.println("تم إغلاق الحساب عند التخرج أو الانقطاع.");
        context.setState(new ClosedState());
    }

    @Override
    public String getStateName() {
        return "ACTIVE";
    }
}

// حالة: معلّق (SUSPENDED)
public class SuspendedState implements AccountState {
    @Override
    public void login(StudentAccountContext context) {
        System.out.println("رفض الدخول: الحساب معلّق (SUSPENDED). لا يمكن الوصول للخدمات.");
    }

    @Override
    public void activate(StudentAccountContext context) {
        System.out.println("إعادة تفعيل الحساب المعلّق.");
        context.setState(new ActiveState());
    }

    @Override
    public void suspend(StudentAccountContext context) {
        System.out.println("الحساب معلق بالفعل.");
    }

    @Override
    public void close(StudentAccountContext context) {
        System.out.println("إغلاق الحساب المعلّق.");
        context.setState(new ClosedState());
    }

    @Override
    public String getStateName() {
        return "SUSPENDED";
    }
}

// حالة: مغلق (CLOSED)
public class ClosedState implements AccountState {
    @Override
    public void login(StudentAccountContext context) {
        System.out.println("رفض الدخول: الحساب مغلق نهائياً (CLOSED).");
    }

    @Override
    public void activate(StudentAccountContext context) {
        System.out.println("لا يمكن إعادة تفعيل حساب مغلق.");
    }

    @Override
    public void suspend(StudentAccountContext context) {
        System.out.println("الحساب مغلق بالفعل.");
    }

    @Override
    public void close(StudentAccountContext context) {
        System.out.println("الحساب مغلق بالفعل.");
    }

    @Override
    public String getStateName() {
        return "CLOSED";
    }
}
