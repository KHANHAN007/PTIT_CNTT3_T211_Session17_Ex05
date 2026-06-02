Với nền tảng Game Arcade, nên kết hợp cả phân quyền theo URL và phân quyền cấp phương thức.

Phân quyền theo URL bằng requestMatchers phù hợp cho các nhóm API lớn, có quy tắc rõ ràng như:

/admin/**       → chỉ ADMIN
/moderator/**   → GAME_MODERATOR hoặc ADMIN
/games/play/**  → PLAYER, GAME_MODERATOR, ADMIN
/profile/**     → người dùng đã đăng nhập

Cách này giúp chặn request sớm ngay tại tầng filter của Spring Security. Nhờ vậy, người dùng không đủ quyền sẽ bị từ chối trước khi request đi vào Controller. Đây là lựa chọn tốt cho các API quản trị hoặc kiểm duyệt vì dễ nhìn, dễ quản lý và giảm rủi ro bỏ sót quyền.

Tuy nhiên, phân quyền theo URL chưa đủ cho các trường hợp cần kiểm tra logic chi tiết. Ví dụ: người chơi chỉ được sửa bình luận của chính mình, hoặc chỉ ADMIN mới được xem thống kê doanh thu. Khi đó nên dùng @PreAuthorize vì annotation này hỗ trợ SpEL, có thể kiểm tra role, username hiện tại, tham số truyền vào method hoặc gọi service kiểm tra quyền.

@Secured phù hợp cho các trường hợp đơn giản, chỉ cần kiểm tra role cố định. Ví dụ: chỉ ADMIN được xem danh sách tài khoản, hoặc chỉ GAME_MODERATOR được xóa game.

Vì vậy, chiến lược tối ưu là: dùng requestMatchers để bảo vệ theo nhóm URL tổng quát, dùng @PreAuthorize cho logic phức tạp theo dữ liệu đầu vào, và dùng @Secured cho các quyền đơn giản theo role.