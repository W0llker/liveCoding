package liveCoding.patternc.Decorator;

public class Demo {
    static void main() {
        String salaryRecord = "Psdfssdfasf";

        DataSourceDecorator dataSourceDecorator = new EncryptionDecorator(new FileDataSource("zaza.txt"));
        dataSourceDecorator.writeData(salaryRecord);

        DataSource plain = new FileDataSource("zaza.txt");

        System.out.println(salaryRecord);
        System.out.println(plain.readData());
        System.out.println(dataSourceDecorator.readData());
    }
}
