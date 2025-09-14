
public class Main {
    public static void main(String[] args) {

        Book book = new Book("Колобок", 1900, "Народая сказка", 10);
        System.out.println("Большая книга? " + book.isBig());
        System.out.println("Содержит ли слово Шар? " + book.matches("Шар"));
        System.out.println("Стоимость книги: " + book.estimatePrice() + " рублей.");

        Book book2 = new Book("Руководство по захвату мира. Пособие для биглей", 2024, "Ева Бигилева", 200);
        System.out.println("Большая книга? " + book2.isBig());
        System.out.println("Содержит ли слово мир? " + book2.matches("мир"));
        System.out.println("Стоимость книги: " + book2.estimatePrice() + " рублей.");
    }
}