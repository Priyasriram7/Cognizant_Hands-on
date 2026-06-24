
public class FactoryTest {

    public static void main(String[] args) {

        DocumentFactory factory;
        factory = new WordFactory();
        factory.openDocument();
        factory = new PdfFactory();
        factory.openDocument();
        factory = new ExcelFactory();

        factory.openDocument();

    }

}
