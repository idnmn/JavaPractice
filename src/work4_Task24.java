import java.util.Objects;

class Document {
    protected String title;
    protected String author;
    protected String date;

    public Document(String title, String author, String date) {
        this.title = title;
        this.author = author;
        this.date = date;
    }

    public String getDescription() {
        return "Документ: " + title + ", Автор: " + author + ", Изменен: " + date;
    }

    public String getSizeDescription() {
        return "Размер не определен";
    }

    // ВОТ ЭТОГО МЕТОДА У ТЕБЯ НЕ ХВАТАЛО, ДОБАВЬ ЕГО!
    public int getUnits() {
        return 0;
    }

    @Override
    public String toString() {
        return "Document{" + "title='" + title + '\'' + ", author='" + author + '\'' + ", date='" + date + '\'' + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Document document = (Document) o;
        return Objects.equals(title, document.title) && Objects.equals(author, document.author) && Objects.equals(date, document.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, author, date);
    }
}

class TextDocument extends Document {
    private int pageCount;
    private int charsPerPage;

    public TextDocument(String title, String author, String date, int pageCount, int charsPerPage) {
        super(title, author, date);
        this.pageCount = pageCount;
        this.charsPerPage = charsPerPage;
    }

    @Override
    public String getSizeDescription() {
        return "Размер: " + (pageCount * charsPerPage) + " символов (Формула: страницы * символов на странице)";
    }

    @Override
    public int getUnits() {
        return pageCount * charsPerPage;
    }

    @Override
    public String toString() {
        return super.toString() + ", TextDocument{" + "pageCount=" + pageCount + ", charsPerPage=" + charsPerPage + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        TextDocument that = (TextDocument) o;
        return pageCount == that.pageCount && charsPerPage == that.charsPerPage;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), pageCount, charsPerPage);
    }
}

class SpreadsheetDocument extends Document {
    private int rowCount;
    private int colCount;

    public SpreadsheetDocument(String title, String author, String date, int rowCount, int colCount) {
        super(title, author, date);
        this.rowCount = rowCount;
        this.colCount = colCount;
    }

    @Override
    public String getSizeDescription() {
        return "Размер: " + (rowCount * colCount) + " ячеек (Формула: строки * столбцы)";
    }

    @Override
    public int getUnits() {
        return rowCount * colCount;
    }

    @Override
    public String toString() {
        return super.toString() + ", SpreadsheetDocument{" + "rowCount=" + rowCount + ", colCount=" + colCount + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        SpreadsheetDocument that = (SpreadsheetDocument) o;
        return rowCount == that.rowCount && colCount == that.colCount;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), rowCount, colCount);
    }
}

class PresentationDocument extends Document {
    private int slideCount;
    private int objectsPerSlide;

    public PresentationDocument(String title, String author, String date, int slideCount, int objectsPerSlide) {
        super(title, author, date);
        this.slideCount = slideCount;
        this.objectsPerSlide = objectsPerSlide;
    }

    @Override
    public String getSizeDescription() {
        return "Размер: " + (slideCount * objectsPerSlide) + " объектов (Формула: слайды * объекты на слайде)";
    }

    @Override
    public int getUnits() {
        return slideCount * objectsPerSlide;
    }

    @Override
    public String toString() {
        return super.toString() + ", PresentationDocument{" + "slideCount=" + slideCount + ", objectsPerSlide=" + objectsPerSlide + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        PresentationDocument that = (PresentationDocument) o;
        return slideCount == that.slideCount && objectsPerSlide == that.objectsPerSlide;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), slideCount, objectsPerSlide);
    }
}

public class work4_Task24 {
    public static void main(String[] args) {
        // Задание 2
        System.out.println("Задание 2:");
        Document doc1 = new TextDocument("Курсовая", "Игорь", "30.11.2026", 10, 2000);
        Document doc2 = new SpreadsheetDocument("Бюджет", "Игорь", "30.11.2026", 50, 10);
        Document doc3 = new PresentationDocument("Защита", "Игорь", "30.11.2026", 15, 5);

        Document[] samples = {doc1, doc2, doc3};
        for (Document d : samples) {
            System.out.println(d.getDescription());
            System.out.println(d.getSizeDescription());
            System.out.println(d);
            System.out.println("hashCode: " + d.hashCode());
            System.out.println("--------------------");
        }

        System.out.println("doc1.equals(doc2): " + doc1.equals(doc2));
        Document doc1Copy = new TextDocument("Курсовая", "Игорь", "30.11.2026", 10, 2000);
        System.out.println("doc1.equals(doc1Copy): " + doc1.equals(doc1Copy));

        // Задание 4
        System.out.println("\nЗадание 4:");
        Document[] docs = {
                new TextDocument("Курсовая", "Игорь", "30.11.2026", 10, 2000),
                new TextDocument("Реферат", "Игорь", "29.11.2026", 5, 1500),
                new SpreadsheetDocument("Бюджет", "Игорь", "30.11.2026", 50, 10),
                new SpreadsheetDocument("Оценки", "Игорь", "28.11.2026", 20, 5),
                new PresentationDocument("Защита", "Игорь", "30.11.2026", 15, 5),
                new PresentationDocument("Доклад", "Игорь", "27.11.2026", 8, 4)
        };

        int totalUnits = 0;
        for (Document doc : docs) {
            System.out.println(doc.getDescription());
            System.out.println(doc.getSizeDescription());
            System.out.println(doc);
            System.out.println("--------------------");
            totalUnits += doc.getUnits();
        }

        System.out.println("Общий результат (сумма единиц контента): " + totalUnits);
        System.out.println("Способ расчёта: сумма (страницы*символы) + (строки*столбцы) + (слайды*объекты) для всех документов.");
    }
}

