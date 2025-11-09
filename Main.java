public class Main {
    public static void main(String[] args) {
        Author author = new Author();
        System.out.println(author);
        author.setName("Михаил Булгаков");
        author.setEmail("MB@yandex.ru");
        author.setAge(40);
        author.setGender('M');
        System.out.println(author);
        Author author2 = new Author("Лев Толстой", "LT@gmail.ru", 'M', 42);
        System.out.println(author2);
    }
}