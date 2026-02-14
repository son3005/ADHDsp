# 🚀 Hướng dẫn Build và Run ADHD Focus Quest

## 📋 Yêu cầu

- **Android Studio**: Dolphin (2021.3.1) trở lên
- **JDK**: Java 8 hoặc 11
- **Android SDK**: API 21 - API 34
- **Emulator** hoặc **Điện thoại Android** (API 21+)

---

## 🎯 CÁCH 1: Chạy trên Emulator (Khuyến nghị cho testing)

### Bước 1: Mở Project trong Android Studio

```bash
# Mở Android Studio
# File → Open → Chọn folder này
E:\Coding\University\Year 3 -2\Mobile App\project
```

### Bước 2: Sync Gradle

1. Đợi Android Studio load project
2. Click **File** → **Sync Project with Gradle Files**
3. Hoặc nhấn **Ctrl + Shift + O**
4. Đợi Gradle sync hoàn tất (1-2 phút lần đầu)

> ✅ **Lỗi package sẽ biến mất sau khi sync!**

### Bước 3: Tạo Virtual Device (Emulator)

1. Click icon **Device Manager** (📱) ở toolbar phải
2. Click **Create Device**
3. **Hardware**: Chọn **Pixel 6** hoặc **Pixel 4**
4. **System Image**: 
   - Click **Download** bên cạnh **API 34 (Android 14)**
   - Hoặc chọn bất kỳ API 21-34 đã cài
5. **AVD Name**: Đặt tên (VD: "Pixel_6_API_34")
6. Click **Finish**

### Bước 4: Run App

1. Chọn emulator vừa tạo trong **device dropdown** (toolbar)
2. Click nút **Run** ▶️ (màu xanh lá)
3. Đợi:
   - Gradle build (~30s - 2 phút)
   - Emulator khởi động (~30s)
   - App cài đặt và mở

> 🎉 **App sẽ tự động mở trên emulator!**

---

## 📱 CÁCH 2: Chạy trên Điện thoại Thật

### Bước 1: Bật USB Debugging trên điện thoại

**Trên điện thoại Android:**

1. Vào **Settings** (Cài đặt)
2. **About Phone** (Giới thiệu điện thoại)
3. Nhấn vào **Build Number** (Số bản dựng) **7 lần**
4. Nhập mật khẩu để bật Developer Mode
5. Quay lại Settings → **Developer Options** (Tùy chọn nhà phát triển)
6. Bật **USB Debugging**

### Bước 2: Kết nối USB

1. Cắm dây USB vào máy tính
2. Trên điện thoại, chọn **File Transfer** hoặc **MTP**
3. Cho phép "Allow USB Debugging" khi điện thoại hỏi
4. Tích "Always allow from this computer"

### Bước 3: Kiểm tra kết nối

Trong Android Studio, kiểm tra device dropdown:
- Nếu thấy tên điện thoại → **Thành công!** ✅
- Nếu không thấy → Thử rút dây cắm lại

### Bước 4: Run

1. Chọn điện thoại trong dropdown
2. Click **Run** ▶️
3. App sẽ cài và mở trên điện thoại

---

## 🔨 CÁCH 3: Build APK File

### Debug APK (Để test)

```bash
# Mở Terminal trong Android Studio (Alt + F12)
# Hoặc mở PowerShell tại folder project

# Trên Windows:
.\gradlew assembleDebug

# APK sẽ được tạo tại:
# app\build\outputs\apk\debug\app-debug.apk
```

### Release APK (Để phát hành)

```bash
# Build release APK
.\gradlew assembleRelease

# APK tạo tại:
# app\build\outputs\apk\release\app-release-unsigned.apk
```

> ⚠️ **Release APK cần signing key để cài được!**

### Cài APK thủ công

1. Copy file `app-debug.apk` vào điện thoại
2. Mở file trên điện thoại
3. Cho phép "Install from Unknown Sources"
4. Click **Install**

---

## 🐛 Troubleshooting

### Lỗi: "Unable to start the daemon process"

**Fix:**
```bash
# Tắt Gradle daemon
.\gradlew --stop

# Build lại
.\gradlew assembleDebug
```

### Lỗi: "SDK location not found"

**Fix:**
1. Tạo file `local.properties` trong project root
2. Thêm dòng (thay `YOUR_USERNAME`):
```properties
sdk.dir=C\:\\Users\\YOUR_USERNAME\\AppData\\Local\\Android\\Sdk
```

### Lỗi: "Emulator không khởi động"

**Fix:**
1. Kiểm tra **BIOS** đã bật **Virtualization** (VT-x/AMD-V)
2. Hoặc dùng emulator không cần virtualization:
   - Device Manager → Create Device
   - Chọn **x86** (không phải x86_64)

### App crash ngay khi mở

**Fix:**
1. Check **Logcat** trong Android Studio
2. Tìm dòng màu đỏ với "Exception"
3. Báo lỗi cho dev

---

## 📊 Build Times (Lần đầu)

| Task | Time |
|------|------|
| Gradle Sync | 1-2 phút |
| First Build | 2-3 phút |
| Emulator Boot | 30s - 1 phút |
| App Install | 10-20s |
| **Total** | **~5 phút** |

> ⚡ **Lần sau sẽ nhanh hơn (30s - 1 phút)**

---

## ✅ Kiểm tra App hoạt động

Sau khi app mở, test các tính năng:

1. **HomeFragment** với Today's Tasks
2. **FAB (+)** để thêm task mới
3. **Click vào task** để complete và nhận EXP
4. **EXP Badge** cập nhật sau khi complete

---

## 🎯 Next Steps

Sau khi chạy thành công:
- Test thêm/sửa/xóa tasks
- Test notifications (cần thiết bị thật hoặc emulator với Google Play)
- Test urgency color coding
- Report bugs nếu có

---

**Last Updated:** 2026-01-15  
**Tested on:** Android Studio Hedgehog | API 21-34
