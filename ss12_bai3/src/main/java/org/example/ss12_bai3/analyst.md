Phần 1 - Phân tích: Lợi ích của việc sử dụng application.properties
Việc tách biệt phần "Dữ liệu cấu hình" ra khỏi "Logic nghiệp vụ" (mã nguồn Java) mang lại những lợi ích cực kỳ quan trọng trong phát triển phần mềm:

Dễ dàng bảo trì và thay đổi: Khi tên bệnh viện hoặc hotline thay đổi, bạn chỉ cần sửa duy nhất tại một dòng trong file .properties. Bạn không cần phải mở hàng chục file Java, tìm kiếm và thay thế thủ công, giúp giảm thiểu rủi ro sai sót.

Môi trường độc lập (Environment Independence): Đây là lợi ích lớn nhất. Bạn có thể dùng các file cấu hình khác nhau cho từng môi trường (ví dụ: application-dev.properties cho máy cá nhân của Sơn, application-prod.properties cho máy chủ thực tế). Bạn không cần thay đổi code mà ứng dụng vẫn tự kết nối đúng Database IP tương ứng.

Bảo mật: Các thông tin nhạy cảm như mật khẩu Database hoặc API Key không nên xuất hiện trong code Java (vốn thường được đẩy lên Git). Việc để ở file cấu hình giúp bạn có thể quản lý bảo mật tốt hơn (ví dụ dùng biến môi trường).

Không cần biên dịch lại: Trong nhiều trường hợp cấu hình hệ thống, việc thay đổi file properties giúp quản trị viên điều chỉnh thông số mà không nhất thiết phải build lại toàn bộ project từ đầu.