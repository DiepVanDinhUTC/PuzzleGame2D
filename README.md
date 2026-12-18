# PuzzleGame

Game ghép ảnh Java Swing với bốn mức 3x3, 4x4, 5x5 và 6x6.

## Chạy game

- Trong IntelliJ IDEA: chọn cấu hình `PuzzleGame`, nhấn **Shift + F10**.
- Hoặc nhấp đúp `RunGame.cmd`. Lệnh này tự biên dịch mã nguồn rồi chạy game.
- Sau khi sửa mã nguồn, chạy `BuildGame.cmd` trước khi chạy lại cấu hình IntelliJ.

Các script hiện dùng JDK tại `C:\Program Files\jdk`. Thư mục chạy phải là thư mục dự án để game tìm được ảnh, âm thanh và dữ liệu.

## Bảng xếp hạng

Trong màn hình chơi, bấm **Bảng xếp hạng**. Chọn tab `3x3`, `4x4`, `5x5` hoặc `6x6`.
Kết quả xếp theo thời gian tăng dần; nếu bằng thời gian thì ưu tiên số bước ít hơn.
Các ván thắng được lưu tự động vào `KetQua.txt` và vẫn còn khi mở lại game.

Các dòng mới có định dạng `độ khó<TAB>HH:MM:SS<TAB>số bước`.
Kết quả từ phiên bản cũ không ghi độ khó nên được giữ trong tab **Kết quả cũ**.
Mở lại cửa sổ BXH để xem kết quả vừa ghi nếu trước đó đã mở cửa sổ này.

## Mã nguồn và kiểm thử

- `src/Game`: mã nguồn được khôi phục từ các file `.class` ban đầu, sau đó sửa timer và thêm BXH.
- `classes`: kết quả biên dịch hiện tại; được ưu tiên khi chạy.
- `backup/original-classes`: bản sao các lớp gốc trước khi sửa.
- `tests/GameRegressionTest.java`: kiểm thử timer, các mức độ khó, lưu/đọc/sắp xếp thành tích và giao diện BXH.

Chạy `powershell -NoProfile -File .\TestGame.ps1` để kiểm thử. Script dùng thư mục tạm riêng, không thay đổi thành tích của người chơi.
