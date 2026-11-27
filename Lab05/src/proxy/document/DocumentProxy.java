package proxy.document;

import proxy.Validation;
import proxy.model.User;

public class DocumentProxy implements Document {
    private final String filename;
    private final User user;
    private final Document document;

    public DocumentProxy(String filename, User user, Document document) {
        this.filename = filename;
        this.user = user;
        this.document = document;
    }

    @Override
    public void display() {
        System.out.println(user.getName() + " запрашивает " + filename);

        if (Validation.canAcsess(user, filename)) {
            System.out.println("Доступ запрещён!");
            return;
        }

        System.out.println("Доступ разрешён!");
        document.display();
    }
}