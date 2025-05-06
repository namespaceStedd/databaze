package namespace.stedd.database;

import namespace.stedd.database.connection.DatabaseManagementSystem;
import namespace.stedd.database.connection.ManagementSystem;
import namespace.stedd.database.crud.Select;
import namespace.stedd.database.crud.buddy.SelectBuddy;
import namespace.stedd.database.data.Field;
import namespace.stedd.database.data.Table;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TestClass implements CommandLineRunner {

    @Override
    public void run(String[] args) {
        DatabaseManagementSystem database = new DatabaseManagementSystem(
                ManagementSystem.MySQL,
                "localhost",
                "info_center",
                "root",
                ""
        );

        for (Table table : database.tables()) {
            // System.out.println(table.name());
            for (String field : table.fields()) {
                // System.out.println("    " + field);
            }
        }

        SelectBuddy select = new SelectBuddy(database, "user");
        select.addField("role");
        select.addField("name");
        // select.addParameter(new Field("education_level", "Высшее Бакалавр"));
        // select.addParameter(new Field("education_level", "Доктор"));
        select.addParameter(new Field("identify_data", "filippov"));
        select.addParameter(new Field("identify_data", "shkaraputa"));
        select.defineParameters(false);
        select.defineOrder(new Field("name", "True"));
        select.defineOrder(new Field("role", "False"));
        select.defineCount(1);
        database.select(new Select(select));


    }

}
