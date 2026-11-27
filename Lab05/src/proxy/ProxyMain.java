package proxy;

import proxy.document.Document;
import proxy.document.DocumentProxy;
import proxy.document.RealDocument;
import proxy.model.User;
import proxy.model.UserRole;

import java.util.UUID;

public class ProxyMain {
    public static void main(String[] args) {

        User admin = new User(UserRole.ADMIN, UUID.randomUUID(), "Александр");
        User student = new User(UserRole.STUDENT, UUID.randomUUID(), "Иван");

        Document document = new RealDocument("Экзаменационные билеты.pdf");

        Document adminProxy = new DocumentProxy("Экзаменационные билеты.pdf", admin, document);
        Document studentProxy = new DocumentProxy("Экзаменационные билеты.pdf", student, document);

        adminProxy.display();
        studentProxy.display();
    }
}