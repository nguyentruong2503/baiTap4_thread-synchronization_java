Do java là ngôn ngữ đa luồng, nên khi nhiều luồng
cùng truy cập và cập nhật một biến chung , chúng chia sẻ cùng vùng nhớ

-> Nếu không đồng bộ , các luồng có thể đọc – ghi cùng lúc, dẫn đến:
 +Một luồng đọc giá trị cũ trước khi luồng khác ghi xong.
 +Kết quả cuối cùng bị ghi đè hoặc sai lệch (race condition).

->Có 3 cách:
- Dùng synchronized:
  +Cách hoạt động: Khi 1 thread vào phương thức có synchronized, các thread khác phải chờ,
chỉ 1 thread truy cập biến tại 1 thời điểm.
  +Ưu điểm : Dễ viết
  +Nhược điểm:
     Hiệu năng thấp hơn khi có nhiều thread   
     Không linh hoạt

- Dùng ReentrantLock:
  +Cách hoạt động: Nếu như synchronized , chương trình sẽ tự động khóa và mở khóa để
cho phép các luồng khác hoạt động thì với ReentrantLock thì phải tự làm việc đó.
  +Ưu điểm : Linh hoạt hơn synchronized
  +Nhược điểm:
     Dễ quên unlock()   
     Bản chất vẫn là chặn các luồng khác vào nên hiệu năng vẫn chậm

- Dùng ReentrantLock:
  +Cách hoạt động: 
     Đọc giá trị hiện tại.
     So sánh xem nó có bị thay đổi không (bằng “compare”).
     Nếu chưa thay đổi → ghi giá trị mới (swap).
     Nếu có thay đổi → lặp lại đến khi thành công
  +Ưu điểm : Hiệu năng cao hơn vì không chặn các luồng
  +Nhược điểm:
  Chỉ dùng được cho kiểu dữ liệu nguyên thủy
  Không dùng cho các khối logic phức tạp