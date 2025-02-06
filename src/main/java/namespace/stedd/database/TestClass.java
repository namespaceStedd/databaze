package namespace.stedd.database;

import namespace.stedd.database.connection.DatabaseManagementSystem;
import namespace.stedd.database.connection.ManagementSystem;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TestClass implements CommandLineRunner {

    @Override
    public void run(String[] args) {
        DatabaseManagementSystem database = new DatabaseManagementSystem(
                ManagementSystem.MySQL,
                "localhost",
                "prace",
                "root",
                ""
        );

    }

}
