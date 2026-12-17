HƯỚNG DẪN TẢI, CÀI ĐẶT VÀ SỬ DỤNG OMNICONTROL (v1.0.0)
OmniControl là giải pháp điều khiển máy tính từ xa miễn phí, bảo mật đầu-cuối (ECDSA + Biometric + WireGuard), hỗ trợ cả mạng nội bộ (LAN) và điều khiển qua Internet (4G/5G) thông qua Tailscale.

1. Tải bộ cài đặt chính thức
Tất cả các bộ cài đặt được đóng gói tự động trên GitHub Releases:

Truy cập trang Releases của dự án: [https://github.com/Nghia323/OmniControl/releases](https://github.com/Nghia323/OmniControl/releases)

Chọn phiên bản mới nhất (v1.0.0).

Tải về các tệp tương ứng với thiết bị của bạn:

Máy tính Windows (x64): OmniControlAgent-windows-x64.msi

Máy tính macOS (Universal): OmniControlAgent-macos-universal.dmg

Điện thoại Android: app-arm64-v8a-release.apk (khuyên dùng cho đa số điện thoại hiện nay) hoặc app-universal-release.apk.

2. Cài đặt trên máy tính (Windows)
Mở tệp OmniControlAgent-windows-x64.msi vừa tải về.

Nhấn Next → Install để cài đặt vào hệ thống. Quá trình này sẽ tự động đăng ký và khởi chạy dịch vụ chạy ngầm OmniControlAgentSvc.

Mở tường lửa cho kết nối LAN & Tailscale (Bắt buộc nếu không tự kết nối được):
Mở Windows PowerShell (Run as Administrator) và chạy lệnh:

PowerShell
New-NetFirewallRule -DisplayName "OmniControl Tailscale Access" `
  -Direction Inbound -Protocol UDP -LocalPort 49152 `
  -RemoteAddress 100.64.0.0/10 -Action Allow -ErrorAction SilentlyContinue
Xác nhận thành công: Mở services.msc, kiểm tra thấy dịch vụ OmniControlAgentSvc đang ở trạng thái Running.

3. Cài đặt trên điện thoại (Android)
Chép tệp .apk vào điện thoại (hoặc tải trực tiếp từ trình duyệt trên điện thoại).

Nhấn vào tệp APK để cài đặt. Nếu điện thoại hỏi quyền cài ứng dụng từ nguồn không xác định, chọn Cài đặt (Settings) → bật Cho phép từ nguồn này.

Sau khi cài xong, biểu tượng OmniControl sẽ xuất hiện trên màn hình chính.

Lưu ý: Ứng dụng yêu cầu cấp quyền Camera (để quét mã QR) và Sinh trắc học / Vân tay (để khóa bảo vệ phiên điều khiển).

4. Hướng dẫn kết nối & Sử dụng
Trường hợp A: Điều khiển trong cùng mạng Wi-Fi / LAN (Nhanh nhất)
Mở ứng dụng OmniControl trên điện thoại.

Chọn Quét mã QR trên PC (LAN / P2P).

Cấp quyền Camera và đưa điện thoại hướng vào mã QR hiển thị trên OmniControl Desktop Agent của máy tính.

App sẽ tự động trao đổi khóa bảo mật (ECDSA) và mở vào màn hình điều khiển Dashboard.

Trường hợp B: Điều khiển từ xa qua Internet / 4G / 5G (Dùng Tailscale - Miễn phí 100%)
Cài đặt Tailscale trên cả 2 thiết bị:

Trên PC (Windows): Tải tại [https://tailscale.com/download](https://tailscale.com/download), cài đặt và đăng nhập bằng tài khoản Google/GitHub.

Trên điện thoại (Android): Tải app Tailscale trên Google Play Store và đăng nhập bằng cùng 1 tài khoản ở trên.

Lấy địa chỉ IP Tailscale của PC:

Bấm vào biểu tượng Tailscale ở góc phải thanh taskbar Windows → bấm vào tên máy tính để copy địa chỉ IP dạng 100.x.y.z (ví dụ: 100.84.22.15).

Kết nối trên điện thoại:

Bật công tắc Connected trong app Tailscale trên điện thoại.

Mở app OmniControl → chọn Nhập IP & mã PIN thủ công.

Nhập thông tin:

Địa chỉ IP PC: Nhập IP 100.x.y.z vừa copy.

Cổng (Port): 49152.

Mã PIN 6 số: Nhập mã hiển thị trên OmniControl Desktop Agent.

Nhấn Kết nối ngay.

5. Bảo mật mở khóa bằng Vân tay / FaceID
Sau khi ghép nối thành công lần đầu (bằng QR hoặc IP/PIN), ứng dụng sẽ tự động lưu trạng thái thiết bị.

Từ lần mở app tiếp theo, OmniControl sẽ tự động hiển thị hộp thoại Vân tay / Nhận diện khuôn mặt (BiometricPrompt) để mở khóa, ngăn người lạ tự ý điều khiển PC khi cầm điện thoại của bạn.

Nếu muốn đổi sang PC khác, tại màn hình Dashboard chọn Quay lại màn hình khóa / Ghép nối khác.