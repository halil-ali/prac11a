package prac11a;
import java.awt.Graphics;

public class Test {
   //intialise variables
   int _quantity;
   int _itemPrice;
   public static double percentageQuantityDiscount = 0.05;
   public static int minQuantityForDiscount = 500;
   public static double percentageShippingFee = 0.1;
   public static double maxShippingFee = 100.0;

   double price() {
      return calculateBasePrice() - calculateQuantityDiscount() + calculateShipping();
   }

   double calculateBasePrice() {
      return _quantity * _itemPrice;
   }

   double calculateQuantityDiscount() {
      return Math.max(0, _quantity - minQuantityForDiscount) * _itemPrice * percentageQuantityDiscount;
   }

   double calculateShipping() {
      return Math.min(_quantity * _itemPrice * percentageShippingFee, maxShippingFee);
   }



}
