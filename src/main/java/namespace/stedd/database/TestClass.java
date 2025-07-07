package namespace.stedd.database;

import namespace.stedd.database.connection.DatabaseManagementSystem;
import namespace.stedd.database.connection.ManagementSystem;
import namespace.stedd.database.crud.Delete;
import namespace.stedd.database.crud.Insert;
import namespace.stedd.database.crud.Select;
import namespace.stedd.database.crud.Update;
import namespace.stedd.database.crud.buddy.DeleteBuddy;
import namespace.stedd.database.crud.buddy.InsertBuddy;
import namespace.stedd.database.crud.buddy.SelectBuddy;
import namespace.stedd.database.crud.buddy.UpdateBuddy;
import namespace.stedd.database.data.Field;
import namespace.stedd.database.data.Table;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;

// @Component
public class TestClass {   ///} implements CommandLineRunner {

    // @Override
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

        /* SelectBuddy select = new SelectBuddy(database, "user");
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
        ArrayList<HashMap<String, Object>> rows = database.select(new Select(select));
        System.out.println(rows); */

        DatabaseManagementSystem textbookDatabase = new DatabaseManagementSystem(
                ManagementSystem.MySQL,
                "localhost",
                "cryptography",
                "root",
                ""
        );

        for (Table table : textbookDatabase.tables()) {
            // System.out.println(table.name());
            for (String field : table.fields()) {
                // System.out.println("    " + field);
            }
        }

        /* ArrayList<Field> fields = new ArrayList<>();
        fields.add(new Field("name", "Актуальность потеряна."));
        fields.add(new Field("material", "Её больше не найти."));
        fields.add(new Field("type", "plain_text"));
        fields.add(new Field("id_chapter", "2"));
        fields.add(new Field("id_subchapter", "5"));
        // System.out.println(fields);
        InsertBuddy insertBuddy = new InsertBuddy(textbookDatabase, "material", fields);
        Insert insert = new Insert(insertBuddy);
        // System.out.println("Insert: \n" + insert.query());
        boolean success = textbookDatabase.insert(insert);
        System.out.println("Добавление: " + success); */

        /* ArrayList<Field> values = new ArrayList<>();
        values.add(new Field("name", "Актуальность потеряна навсегда."));
        values.add(new Field("material", "Даже не пытайся."));
        Field[] keys = {
                new Field("id", "55"),
                new Field("type", "plain_text")
        };
        UpdateBuddy updateBuddy = new UpdateBuddy(textbookDatabase, "material", true, values, keys);
        // UpdateBuddy updateBuddy = new UpdateBuddy(textbookDatabase, "material", values);
        Update update = new Update(updateBuddy);
        boolean success = textbookDatabase.update(update);
        System.out.println("Перезапись: " + success); */

        /* Field[] keys = {
                new Field("id", "55"),
                new Field("type", "plain_text")
        };
        // DeleteBuddy deleteBuddy = new DeleteBuddy(textbookDatabase, "material");
        DeleteBuddy deleteBuddy = new DeleteBuddy(textbookDatabase, "material", true, keys);
        Delete delete = new Delete(deleteBuddy);
        boolean success = textbookDatabase.delete(delete);
        System.out.println("Удаление: " + success); */

    }

    public void oldrun(String[] args) {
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

        /* SelectBuddy select = new SelectBuddy(database, "user");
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
        database.select(new Select(select)); */

        DatabaseManagementSystem textbookDatabase = new DatabaseManagementSystem(
                ManagementSystem.MySQL,
                "localhost",
                "cryptography",
                "root",
                ""
        );

        for (Table table : textbookDatabase.tables()) {
            // System.out.println(table.name());
            for (String field : table.fields()) {
                // System.out.println("    " + field);
            }
        }

        /* ArrayList<Field> fields = new ArrayList<>();
        fields.add(new Field("name", "Актуальность потеряна."));
        fields.add(new Field("material", "Её больше не найти."));
        fields.add(new Field("type", "plain_text"));
        fields.add(new Field("id_chapter", "2"));
        fields.add(new Field("id_subchapter", "5"));
        // System.out.println(fields);
        InsertBuddy insertBuddy = new InsertBuddy(textbookDatabase, "material", fields);
        Insert insert = new Insert(insertBuddy);
        // System.out.println("Insert: \n" + insert.query());
        textbookDatabase.insert(insert); */

        /* ArrayList<Field> values = new ArrayList<>();
        values.add(new Field("name", "Новая старая глава"));
        values.add(new Field("type", "plain_citate"));
        Field[] keys = {
                new Field("id", "17"),
                new Field("name", "Новая глава")
        };
        UpdateBuddy updateBuddy = new UpdateBuddy(textbookDatabase, "material", true, values, keys);
        // UpdateBuddy updateBuddy = new UpdateBuddy(textbookDatabase, "material", values);
        Update update = new Update(updateBuddy);
        textbookDatabase.update(update); */

        /* Field[] keys = {
                new Field("id", "17"),
                new Field("name", "Новая глава")
        };
        // DeleteBuddy deleteBuddy = new DeleteBuddy(textbookDatabase, "material");
        DeleteBuddy deleteBuddy = new DeleteBuddy(textbookDatabase, "material", true, keys);
        Delete delete = new Delete(deleteBuddy);
        textbookDatabase.delete(delete); */

    }

}
