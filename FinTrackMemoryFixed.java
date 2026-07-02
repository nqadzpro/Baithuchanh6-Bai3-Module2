/**
 * HỆ THỐNG PHÂN TÍCH TÀI CHÍNH - FINTRACK (LEGACY CODE)
 * Vấn đề: Lỗi chia sẻ vùng nhớ Heap ngoài ý muốn và lỗi tham chiếu Null.
 */
import java.util.Arrays;
public class FinTrackMemoryFixed {
    public static void main(String[] args) {
        System.out.println("--- KHẢO SÁT BIẾN NGUYÊN THỦY (STÁCK) ---");
        int originalPrice = 500;
        int backupPrice = originalPrice; // Sao chép giá trị
        backupPrice = 700;
        // Kết quả: originalPrice vẫn là 500. Tại sao?
        System.out.println("Original Price: " + originalPrice);
        System.out.println("Backup Price: " + backupPrice); 
        System.out.println("\n--- KHẢO SÁT MẢNG DỮ LIỆU (HEAP) ---");
        int[] todayRates = {10, 20, 30}; 
        int[] backupRates = Arrays.copyOf(todayRates, todayRates.length); 
        // Thay đổi giá trị trên mảng backup
        backupRates[0] = 99; 
        System.out.println("Today Rate [0]: " + todayRates[0]); 
        System.out.println("Backup Rate [0]: " + backupRates[0]);
        modifyArray(todayRates);
        System.out.println("Sau khi gọi modifyArray: ");
        System.out.println(Arrays.toString(todayRates));
        int[] historyRates = new int[3]; 
        historyRates[0] = 50;
        System.out.println("Phần tử đầu tiên: " + historyRates[0]); 
    }
    public static void modifyArray(int[] arr) {
        arr[1] = 200;
    }
}