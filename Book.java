 class Book {  
  
    private String title;  
    private String author;  
    private double price;  

     
     Book(String title, String author, double price) {  
        this.title = title;  
        this.author = author;  
        this.price = price;  
    }  

 
     void setTitle(String title) {  
        this.title = title;  
    }  

  
     void setAuthor(String author) {  
        this.author = author;  
    }  

    
     void setPrice(double price) {  
        this.price = price;  
    }  

   
     void displayDetails() {  
        System.out.println("Title: " + this.title);  
        System.out.println("Author: " + this.author);  
        System.out.println("Price: Rs." + this.price);  
    }  

      
    public static void main(String d[] ) {  
         
        Book b1 = new Book("1984", "Krishna Murthy", 900);  
        
         
        b1.displayDetails();  

         
        b1.setPrice(1000);  
        b1.setTitle("Animal Farm");  
        
          
        b1.displayDetails();  
    }  
}