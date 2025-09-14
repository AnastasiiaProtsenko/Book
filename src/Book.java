public class Book {
   public String title; //- название книги;
   public int year; //- год выпуска;
   public String author;// - автор;
   public int pages; // - количество страниц.

   public Book(String title, int year, String author, int pages) {
      this.title = title;
      this.year = year;
      this.author = author;
      this.pages = pages;
   }


   public boolean isBig() {
      if (pages > 500) {
         return true;
      } else {
         return false;
      }
   }
   public boolean matches(String word){
      return title.contains(word) || author.contains(word);
   }

   public int estimatePrice() {
      int price = 3 * pages;
      return Math.max(price, 250);
   }

}