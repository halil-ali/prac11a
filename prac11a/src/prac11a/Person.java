package prac11a;

public class Person {
   private Office office;
   private String _name;

   public String getName() {
      return _name;
   }
   public String getTelephoneNumber1() {
      return (office.getTelephoneNumber());
   }
   
   public String getTelephoneNumber() {
      return ("(" + office.getOfficeNumber() + ") " + office.getOfficeAreaCode());
   }

}