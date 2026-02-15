import java.util.Scanner;

interface Document {
    void Open();
}

class Report implements Document {
    @Override
    public void Open() {
        System.out.println("Открываем отчет...");
    }
}

class Resume implements Document {
    @Override
    public void Open() {
        System.out.println("Открываем резюме...");
    }
}

class Letter implements Document {
    @Override
    public void Open() {
        System.out.println("Открываем письмо...");
    }
}

class Invoice implements Document {
    @Override
    public void Open() {
        System.out.println("Открываем счет-фактуру...");
    }
}

abstract class DocumentCreator {
    public abstract Document CreateDocument();
}

class ReportCreator extends DocumentCreator {
    @Override
    public Document CreateDocument() {
        return new Report();
    }
}

class ResumeCreator extends DocumentCreator {
    @Override
    public Document CreateDocument() {
        return new Resume();
    }
}

class LetterCreator extends DocumentCreator {
    @Override
    public Document CreateDocument() {
        return new Letter();
    }
}

class InvoiceCreator extends DocumentCreator {
    @Override
    public Document CreateDocument() {
        return new Invoice();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Выберите тип документа: report, resume, letter, invoice");
        String choice = scanner.nextLine().toLowerCase();

        DocumentCreator creator = null;

        switch (choice) {
            case "report":
                creator = new ReportCreator();
                break;
            case "resume":
                creator = new ResumeCreator();
                break;
            case "letter":
                creator = new LetterCreator();
                break;
            case "invoice":
                creator = new InvoiceCreator();
                break;
            default:
                System.out.println("Неизвестный тип документа.");
                System.exit(0);
        }

        Document doc = creator.CreateDocument();
        doc.Open();

        scanner.close();
    }
}
