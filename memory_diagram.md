TH1 (chưa sửa lỗi) :
todayRates và backupRates đều lưu cùng một giá trị tham chiếu trên Stack
cả hai cùng trỏ đến một mảng duy nhất trên Heap
TH2 (đã sửa lỗi) :
Arrays.copyOf() tạo một mảng mới trên Heap
todayRates trỏ tới mảng gốc
backupRates trỏ tới mảng mới
Hai mảng hoàn toàn độc lập
