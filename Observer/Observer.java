package Observer;

// Observer نمط المراقب

import model.StudentAccount;


public interface Observer { // واجهة ترسل الحدث
    public void update(String event, StudentAccount account); // دالة اعلام الكائنات بالحدث
}


