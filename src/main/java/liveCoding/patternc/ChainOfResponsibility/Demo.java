package liveCoding.patternc.ChainOfResponsibility;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Demo {
    private static BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
    private static Server server;

    static void init() {
        server = new Server();
        server.register("admin@example.com", "admin_pass");
        server.register("user@example.com", "user_pass");

        Middleware middleware = Middleware.link(
                new ThrottlingMiddleware(2),
                new UserExistsMiddleware(server),
                new RoleCheckMiddleware());

        server.setMiddleware(middleware);
    }

    static void main() throws IOException {
        init();

        boolean success;
        do {
            System.out.println("Welcome to the server");
            System.out.print("Enter your email: ");
            String email = in.readLine();
            System.out.println("Enter your password: ");
            String password = in.readLine();
            success = server.logIn(email,password);
        }while (!success);
    }
}
