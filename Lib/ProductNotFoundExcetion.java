package Lib;
/**
 * Check Exception ที่จะถูกโยนเมื่อไม่พบสินค้าที่ต้องการ
 */
public class ProductNotFoundExcetion extends Exception {
    public ProductNotFoundExcetion(String message){
        super(message);
    }
}
