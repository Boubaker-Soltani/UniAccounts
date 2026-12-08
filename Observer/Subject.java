package Observer;

import java.util.ArrayList;
import java.util.List;

import model.StudentAccount;

public class Subject { // كائن يحتفظ بقائمة المراقبين ويقوم باعلامهم
    private List<Observer> observers = new ArrayList<>(); // قائمة المراقبين

    public void attach(Observer o){ // اضافة مراقب
        observers.add(o);
    }
    public void detach(Observer o){ // حدف مراقب
        observers.remove(o);
    }
    public void notify(String event, StudentAccount account){ // ارسال اشعار الى جميع المراقبين
        for(Observer o : observers){
            o.update(event,account);
        }
    }
}

