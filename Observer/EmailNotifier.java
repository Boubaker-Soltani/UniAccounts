package Observer;

import model.StudentAccount;

public class EmailNotifier implements Observer { // مراقب يرسل اشعارات في الايميل

    @Override
    public void update(String event, StudentAccount account) {

        if (account != null) {
            System.out.println("==== EMAIL NOTIFICATION === ");
            System.out.println("To: " + account.getEmail());
            System.out.println("Hello " + account.getFullName() + ",");
            switch (event) {
                // الحساب انشأ حديثا
                case "ACCOUNT_CREATED" -> System.out.println("your account  has been created successfully.");
                // الحساب المفعل
                case "ACCOUNT_ACTIVATED" -> System.out.println("Your account has been activated.");
                // الحساب معلق
                case "ACCOUNT_SUSBENDED" -> System.out.println("Your account has been suspended.");
                // الحساب مغلق
                case "ACCOUNT_CLOSED" -> System.out.println("Your account has been imported closed.");
                // الحساب مأخوذ من نظام قديم
                case "ACCOUNT_IMPORTED" -> System.out.println("Your account has be, imported successfully");
                // حدث اخر
                default -> System.out.println("an update occurred on your account: " + event);
            }
            System.out.println("\nUniAccounts Administraton");
            System.out.println("=================================");
        }
    }
}
