# 🎯 ADHD Focus Quest - Todo App Dự Án Chi Tiết

## 📋 Tổng Quan Dự Án

**Tên dự án**: ADHD Focus Quest  
**Platform**: Android Native (Java)  
**Đối tượng người dùng**: Người mắc ADHD (Attention Deficit Hyperactivity Disorder) cần hỗ trợ quản lý thời gian và tập trung  
**Mục tiêu**: Tạo một ứng dụng Todo kết hợp gamification để giúp người dùng ADHD duy trì động lực hoàn thành công việc hằng ngày

---

## 🎨 Phân Tích UI/UX Reference

Dựa trên các hình ảnh minh họa, ứng dụng gồm 5 màn hình chính:

### 1️⃣ Màn Hình Trang Chủ (Home/Daily Tasks)
![Trang chủ](C:/Users/ADMIN/.gemini/antigravity/brain/5724ee31-d045-4a2d-9453-a6e73ce4e110/uploaded_image_0_1768415637720.png)

**Đặc điểm UI**:
- Background gradient xanh dương nhẹ nhàng (calming colors cho ADHD)
- Hiển thị EXP hiện tại ở góc phải trên (badge tròn)
- Danh sách tasks dạng card bo tròn với shadow nhẹ
- Mỗi task có:
  - Thời gian bắt đầu - kết thúc (5:30 - 6:30)
  - Tên nhiệm vụ (TẬP THỂ DỤC BUỔI SÁNG, ĐI HỌC, NẤU ĂN...)
  - Icon move/drag ở bên phải
- Bottom navigation bar với 4 icons: Info, Home, Add, Delete

**Mục đích**: Hiển thị lịch trình ngày hôm nay theo timeline

### 2️⃣ Màn Hình Thông Tin & Thống Kê (Profile/Stats)
![Thống kê](C:/Users/ADMIN/.gemini/antigravity/brain/5724ee31-d045-4a2d-9453-a6e73ce4e110/uploaded_image_1_1768415637720.png)

**Đặc điểm UI**:
- **EXP hiện tại**: Hiển thị lớn (1,000 EXP)
- **Cấp độ (Level)**: Card hiển thị level "LẠC LỐI" với avatar pet
- **Thống kê streak**:
  - Hoàn thành nhiệm vụ liên tục: 10 NGÀY
  - Tối đa hoàn thành nhiệm vụ liên tục: 53 NGÀY
- **Biểu đồ EXP**: Line chart theo thời gian (1/1/2025 - 14/1/2025)
- **Số EXP đã dùng**: 2,000 EXP
- **Số ngày chưa hoàn thành**: 3 NGÀY (màu đỏ - warning)

**Mục đích**: Gamification, theo dõi tiến độ, tạo động lực

### 3️⃣ Màn Hình Quản Lý Task - View Ngày (Task Management - Daily)
![Quản lý ngày](C:/Users/ADMIN/.gemini/antigravity/brain/5724ee31-d045-4a2d-9453-a6e73ce4e110/uploaded_image_2_1768415637720.png)

**Đặc điểm UI**:
- Title "Quản lý Task" + EXP badge
- Search bar ở trên
- Filter pills: **ngày** - tuần - tháng (active state = ngày)
- Hiển thị ngày hiện tại (1/1/2026)
- Danh sách tasks với indicator màu xanh bên trái (status)
- Bottom nav giống màn hình 1

**Mục đích**: Quản lý và xem tổng quan tasks theo ngày

### 4️⃣ Màn Hình Quản Lý Task - View Tuần (Task Management - Weekly)
![Quản lý tuần](C:/Users/ADMIN/.gemini/antigravity/brain/5724ee31-d045-4a2d-9453-a6e73ce4e110/uploaded_image_3_1768415637720.png)

**Đặc điểm UI**:
- Filter: ngày - **tuần** - tháng (active state = tuần)
- Pills chọn ngày trong tuần: T2, T3, T4, T5, T6, T7, CN
- Timeline separators (T5 1/7/2026, T6 2/7/2026) với thanh progress bar
- Tasks được nhóm theo ngày

**Mục đích**: Lập kế hoạch và theo dõi theo tuần

### 5️⃣ Màn Hình Quản Lý Task - View Tháng (Task Management - Monthly)
![Quản lý tháng](C:/Users/ADMIN/.gemini/antigravity/brain/5724ee31-d045-4a2d-9453-a6e73ce4e110/uploaded_image_4_1768415637720.png)

**Đặc điểm UI**:
- Filter: ngày - tuần - **tháng** (active state = tháng)
- Calendar view (June 2024) với highlight các ngày có task (10, 26)
- Arrow navigation tháng trước/sau
- Bên dưới hiển thị tasks của các ngày được chọn
- Timeline separators theo ngày

**Mục đích**: Xem overview cả tháng và plan dài hạn

---

## ✨ Tính Năng Chi Tiết

### 🎯 Core Features (Must Have)

#### 1. Quản Lý Todo & Thời Gian
- [ ] **Tạo task mới** với các thông tin:
  - Tên nhiệm vụ
  - Thời gian bắt đầu - kết thúc
  - Mô tả chi tiết (optional)
  - EXP reward (do người dùng set)
  - Độ ưu tiên (High/Medium/Low)
  - Category/Tag
  
- [ ] **Loại nhiệm vụ theo chu kỳ**:
  - ✅ Nhiệm vụ một lần (One-time)
  - ✅ Hằng ngày (Daily)
  - ✅ Hằng tuần (Weekly) - chọn các ngày cụ thể
  - ✅ Hằng tháng (Monthly) - chọn ngày trong tháng
  - ✅ Hằng năm (Yearly)
  - ✅ Tùy chỉnh (Custom) - repeat pattern linh hoạt

- [ ] **Actions với task**:
  - Edit task
  - Delete task
  - Mark as complete
  - Snooze/postpone
  - Duplicate task
  - Drag & drop để sắp xếp thứ tự

#### 2. Hệ Thống Thông Báo (Notifications)
- [ ] **Reminder thông minh**:
  - Thông báo trước khi task bắt đầu (5/10/15/30 phút)
  - Thông báo khi đến giờ làm task
  - Thông báo nhắc nhở nếu task chưa complete sau thời gian kết thúc
  - Persistent notification cho ongoing task

- [ ] **ADHD-specific reminders**:
  - Gentle reminders (không aggressive)
  - Customizable notification sound
  - Visual cues (màu sắc, icon)
  - Quick action buttons trên notification (Complete, Snooze, Skip)

#### 3. Hệ Thống EXP & Gamification
- [ ] **Tích EXP**:
  - Hoàn thành task → nhận EXP (do người dùng định sẵn)
  - Bonus EXP cho:
    - Hoàn thành đúng giờ: +20%
    - Hoàn thành sớm: +30%
    - Streak bonus: Liên tục nhiều ngày
    - Perfect day: Hoàn thành TẤT CẢ tasks trong ngày
  - Track total EXP, current EXP, used EXP

- [ ] **Leveling System**:
  - EXP tích lũy → tăng cấp (Level up)
  - Mỗi level có tên riêng (Lạc Lối, Tập Trung, Siêu Tập Trung...)
  - Mỗi level unlock avatar/pet mới
  - Visual progress bar cho next level

#### 4. Hệ Thống Phạt (Penalty System)
- [ ] **Daily EXP Goal**:
  - Người dùng set mục tiêu EXP tối thiểu mỗi ngày
  - Nếu không đạt → trigger penalty

- [ ] **Custom Penalties** (người dùng tự định):
  - Ví dụ: "Không được xem phim", "Phải chạy bộ 2km", "Donate 50k"
  - Penalty list được người dùng tạo trước
  - Random chọn một penalty hoặc cho người dùng chọn
  - Tick confirm đã thực hiện penalty

- [ ] **Accountability**:
  - Show streak bị phá
  - Thống kê số ngày failed trong tuần/tháng
  - Motivational message sau khi failed

#### 5. Shop & Rewards System
- [ ] **Reward Shop**:
  - Người dùng tự tạo danh sách rewards (privileges)
  - Mỗi reward có giá bằng EXP
  - Ví dụ rewards:
    - "1 giờ chơi game" - 500 EXP
    - "Mua đồ ăn vặt yêu thích" - 1000 EXP
    - "Nghỉ làm việc 1 ngày không penalty" - 2000 EXP
    - "Xem 1 episode anime" - 300 EXP

- [ ] **Purchase History**:
  - Track rewards đã redeem
  - Show remaining EXP sau khi mua
  - Confirm dialog trước khi purchase

- [ ] **Limited Edition Rewards**:
  - Seasonal rewards (chỉ có trong event)
  - Achievement rewards (unlock sau milestone)

#### 6. Thống Kê & Báo Cáo (Analytics)
- [ ] **Dashboard**:
  - EXP hiện tại (big number)
  - Level & progress bar
  - Current streak
  - Best streak record
  - Số ngày hoàn thành/failed trong tháng

- [ ] **Charts & Visualizations**:
  - Line chart: EXP theo thời gian (ngày/tuần/tháng)
  - Bar chart: Tasks completed by category
  - Pie chart: Time distribution by category
  - Heatmap: Productivity calendar

- [ ] **Insights**:
  - Most productive time of day
  - Most completed category
  - Average completion rate
  - Trends & patterns

#### 7. Multi-View Calendar
- [ ] **Daily View**:
  - Timeline với tasks theo giờ
  - Focus vào hôm nay
  - Hiển thị progress bar cho ongoing task

- [ ] **Weekly View**:
  - 7 ngày trong tuần
  - Quick switch giữa các ngày
  - Overview tasks của cả tuần
  - Timeline separators

- [ ] **Monthly View**:
  - Calendar grid
  - Highlight ngày có tasks
  - Indicator cho:
    - Số tasks trong ngày
    - Completion status
    - Special days (deadline, event)

- [ ] **Search & Filter**:
  - Search by task name
  - Filter by: Status, Category, Priority, Date range
  - Sort by: Time, Priority, EXP value

---

### 🎨 UI/UX Design Principles

#### Color Scheme (ADHD-Friendly)
```
Primary: 
- Soft Blue (#7CB9FF) - Calming, focus
- Light Blue (#B3E0FF) - Background gradient

Secondary:
- Purple/Violet (#8B7FFF) - Highlights, badges
- Green (#4CAF50) - Success, completed
- Red/Pink (#FF6B9D) - Warning, failed

Neutral:
- White (#FFFFFF) - Cards, containers
- Light Gray (#F5F5F5) - Subtle backgrounds
- Dark Gray (#333333) - Text
```

#### Typography
- **Headings**: Bold, clear hierarchy
- **Body**: High readability, adequate spacing
- **Numbers**: Large, prominent (EXP, streak)

#### Design Patterns
- **Cards**: Rounded corners (16dp), soft shadows
- **Spacing**: Generous padding (ADHD brains need breathing room)
- **Icons**: Simple, recognizable
- **Animations**: Smooth but not distracting
- **Feedback**: Immediate visual/haptic feedback for actions

---

## � Chi Tiết Giao Diện Create/Edit Forms

### 📝 Màn Hình Tạo Task (Add/Edit Task)

![Reference Create Task](C:/Users/ADMIN/.gemini/antigravity/brain/5724ee31-d045-4a2d-9453-a6e73ce4e110/uploaded_image_1768416785004.png)

Dựa trên hình reference, giao diện tạo task có 2 variants:

#### Variant 1: Simple View (Mobile - Portrait)
**Layout Components**:
```
┌─────────────────────────────────────┐
│  Khung xem chi tiết và có thể chỉnh sửa │ (Header - gray text)
├─────────────────────────────────────┤
│  ┌───────────────────────────────┐  │
│  │  TẬP THỂ DỤC BUỔI SÁNG      │  │  (Title card - white with rounded corners)
│  └───────────────────────────────┘  │
│                                     │
│  ┌──────────┐  ┌──────────┐        │
│  │ T5 20/4  │  │ 9:41 AM  │        │  (Date + Time pills - blue)
│  └──────────┘  └──────────┘        │
│                                     │
│       [Tuỳ chỉnh 🔔]               │  (Custom notification button)
│                                     │
│  ┌──────────────────────────────┐  │
│  │        ngày         🔔        │  │  (Repeat selector - white pill)
│  └──────────────────────────────┘  │
│                                     │
│       [cả ngày]                    │  (All-day toggle - blue pill)
│                                     │
│  ┌───────────────────────────────┐ │
│  │                                │ │  (Description text area - white)
│  │                                │ │
│  │                                │ │
│  └───────────────────────────────┘ │
│                                     │
└─────────────────────────────────────┘
```

#### Variant 2: Calendar View (Expanded)
**Layout Components** (với calendar picker):
```
┌─────────────────────────────────────┐
│  Khung xem chi tiết và có thể chỉnh sửa │
├─────────────────────────────────────┤
│  ┌───────────────────────────────┐  │
│  │  TẬP THỂ DỤC BUỔI SÁNG      │  │
│  └───────────────────────────────┘  │
│                                     │
│  ┌──────────┐  ┌──────────┐        │
│  │ T5 20/4  │  │ 9:41 AM  │        │
│  └──────────┘  └──────────┘        │
│                                     │
│       [hằng ngày 🔔]               │  │
│       [cả ngày]                    │  │
│                                     │  ┌─────────────────────────┐
│  ┌───────────────────────────────┐ │  │   June 2024     ◀  ▶   │
│  │                                │ │  │  S  M  T  W  T  F  S   │
│  │                                │ │  │  2  3  4  5  6  7  8   │
│  │                                │ │  │  9 [10] 11 12 13 14 15 │
│  │  (Text area)                   │ │  │ 16 17 18 19 20 21 22   │
│  │                                │ │  │ 23 24 25 [26] 27 28 29 │
│  └───────────────────────────────┘ │  │ 30                      │
│                                     │  │                         │
│                                     │  │  Ends  [8:00] [AM][PM] │
└─────────────────────────────────────┘  └─────────────────────────┘
```

**Đặc Điểm Chi Tiết**:

1. **Header Section**:
   - Text nhỏ, màu xám: "Khung xem chi tiết và có thể chỉnh sửa"
   - Padding: 16dp top

2. **Task Title Input**:
   - White card với rounded corners (20dp)
   - Placeholder: tên task
   - Font: Bold, 16sp
   - Background: #FFFFFF
   - Shadow: elevation 2dp
   - Padding: 16dp vertical, 20dp horizontal

3. **Date & Time Selector**:
   - Hai buttons nằm ngang (inline)
   - Style: Blue pills (#7CB9FF)
   - Format: "T5 20/4/2024" và "9:41 AM"
   - Icon: Calendar và Clock
   - Ripple effect khi tap → mở calendar/time picker

4. **Notification Toggle** ("Tuỳ chỉnh 🔔"):
   - Small button, outlined style
   - Icon bell ở cuối
   - Tap → expand notification options (5/10/15/30 phút)

5. **Repeat Selector**:
   - Dropdown pill với icon bell
   - Options: "ngày", "hằng ngày", "hằng tuần", "hằng tháng", "hằng năm", "tuỳ chỉnh"
   - Background: White
   - Border: 1dp light gray

6. **All-Day Toggle** ("cả ngày"):
   - Blue pill button
   - Toggle ON/OFF
   - Khi ON: ẩn time picker

7. **Description Text Area**:
   - Large white card
   - Multi-line input
   - Placeholder: "Thêm ghi chú..."
   - Min lines: 4
   - Max lines: 8

8. **Calendar Picker** (khi chọn date):
   - Material Calendar View
   - Month navigation arrows
   - Highlight current date (blue circle)
   - Selected dates: filled blue circle
   - Grid layout 7 columns

9. **Time Picker** (End time):
   - Inline display
   - "Ends" label
   - Hour input (8:00)
   - AM/PM toggle buttons

**Additional Fields** (không có trong hình nhưng cần thiết):
```
┌─────────────────────────────────────┐
│  [EXP Reward]                       │  (Number input)
│   ┌────────┐                        │
│   │  100   │ EXP                    │
│   └────────┘                        │
│                                     │
│  [Priority]                         │  (Chip selector)
│   🔴 High  ⚪ Medium  🟢 Low        │
│                                     │
│  [Category]                         │  (Dropdown or chips)
│   💪 Health  📚 Work  🏠 Home     │
│                                     │
└─────────────────────────────────────┘
```

---

### 💸 Màn Hình Tạo Penalty (Add/Edit Penalty)

**Cùng design language với Create Task**

```
┌─────────────────────────────────────┐
│     Tạo Hình Phạt Mới                │ (Header)
├─────────────────────────────────────┤
│  ┌───────────────────────────────┐  │
│  │  CHẠY BỘ 2 KM                │  │  (Penalty title card)
│  └───────────────────────────────┘  │
│                                     │
│  [Mức độ nghiêm trọng]             │
│   ⭐ ⭐ ⭐ ☆ ☆                      │  (5-star severity rating)
│                                     │
│  [Icon/Emoji Selector]             │
│   🏃 💪 📱 🎮 💰 🍔 📺 🎬      │  (Quick icon picker)
│                                     │
│  ┌───────────────────────────────┐ │
│  │  Mô tả chi tiết (optional)    │ │
│  │                                │ │  (Description text area)
│  │  Chạy bộ quanh hồ gần nhà     │ │
│  │  hoặc trên máy chạy bộ        │ │
│  └───────────────────────────────┘ │
│                                     │
│  ┌─────────────────────────────┐   │
│  │ [✓] Kích hoạt penalty này   │   │  (Active toggle)
│  └─────────────────────────────┘   │
│                                     │
│     [Huỷ]           [Lưu]          │  (Action buttons)
└─────────────────────────────────────┘
```

**Đặc Điểm UI**:
1. **Header**: "Tạo Hình Phạt Mới" hoặc "Chỉnh Sửa Hình Phạt"
2. **Title Card**: Giống create task, white rounded card
3. **Severity Stars**: 
   - 1 star: Very light (Nhẹ nhàng)
   - 3 stars: Medium (Vừa phải)
   - 5 stars: Severe (Nghiêm trọng)
   - Color: Filled = #FFD700 (gold), Empty = #E0E0E0
4. **Icon Selector**: 
   - Grid 4x2 emojis
   - Tappable, highlight when selected
   - Size: 40dp each
5. **Description**: Optional multi-line text
6. **Active Toggle**: Switch để enable/disable penalty này
7. **Buttons**:
   - "Huỷ": Outlined button, gray
   - "Lưu": Filled button, blue

**Penalty List View** (sau khi tạo):
```
┌─────────────────────────────────────┐
│  Danh Sách Hình Phạt      [+ Thêm]  │
├─────────────────────────────────────┤
│  ┌───────────────────────────────┐  │
│  │ 🏃  CHẠY BỘ 2 KM             │  │
│  │     ⭐⭐⭐                     │  │
│  │     [✓ Active]          [⋮]   │  │
│  └───────────────────────────────┘  │
│                                     │
│  ┌───────────────────────────────┐  │
│  │ 💰  DONATE 50K               │  │
│  │     ⭐⭐⭐⭐⭐                 │  │
│  │     [✗ Inactive]        [⋮]   │  │
│  └───────────────────────────────┘  │
│                                     │
│  ┌───────────────────────────────┐  │
│  │ 📺  KHÔNG XEM PHIM 1 NGÀY    │  │
│  │     ⭐⭐                       │  │
│  │     [✓ Active]          [⋮]   │  │
│  └───────────────────────────────┘  │
└─────────────────────────────────────┘
```

**Menu Actions** (khi tap [⋮]):
- ✏️ Chỉnh sửa
- 🗑️ Xóa
- 🔄 Kích hoạt/Vô hiệu hóa

---

### 🎁 Màn Hình Tạo Reward (Add/Edit Reward - Shop)

**Cùng design language với Create Task & Penalty**

```
┌─────────────────────────────────────┐
│     Tạo Phần Thưởng Mới              │ (Header)
├─────────────────────────────────────┤
│  ┌───────────────────────────────┐  │
│  │  1 GIỜ CHƠI GAME             │  │  (Reward title card)
│  └───────────────────────────────┘  │
│                                     │
│  [Giá EXP]                         │
│   ┌────────┐                        │
│   │  500   │ EXP                    │  (Number input)
│   └────────┘                        │
│                                     │
│  [Icon/Emoji Selector]             │
│   🎮 🍔 🎬 📱 🎧 🎨 ✈️ 🎁      │  (Quick icon picker)
│                                     │
│  ┌───────────────────────────────┐ │
│  │  Mô tả phần thưởng            │ │
│  │                                │ │
│  │  Được chơi game yêu thích     │ │  (Description)
│  │  trong 60 phút                 │ │
│  └───────────────────────────────┘ │
│                                     │
│  [Loại Phần Thưởng]                │
│   ⚪ Thường                        │  (Radio buttons)
│   ⚪ Limited Edition               │
│   ⚪ Achievement Reward            │
│                                     │
│  ┌─────────────────────────────┐   │
│  │ [✓] Hiển thị trong shop     │   │  (Available toggle)
│  └─────────────────────────────┘   │
│                                     │
│     [Huỷ]           [Lưu]          │  (Action buttons)
└─────────────────────────────────────┘
```

**Đặc Điểm UI**:
1. **Title Card**: Tên phần thưởng, white rounded card
2. **EXP Cost Input**: 
   - Number input với suffix "EXP"
   - Min: 1, Max: 99999
   - Helper text: "Số EXP cần để đổi thưởng này"
3. **Icon Selector**: Grid emojis (giống penalty)
4. **Description**: Multi-line text area
5. **Reward Type**:
   - Normal: Luôn có trong shop
   - Limited Edition: Theo season/event
   - Achievement: Unlock sau milestone
6. **Available Toggle**: Hiển thị trong shop hay không
7. **Buttons**: Huỷ (gray) / Lưu (blue)

**Shop Display View** (danh sách rewards):
```
┌─────────────────────────────────────┐
│  🏪 Cửa Hàng Phần Thưởng            │
│  💰 EXP hiện tại: 1,250             │
├─────────────────────────────────────┤
│  ┌───────────────┐ ┌──────────────┐│
│  │  🎮           │ │  🍔          ││
│  │  1 Giờ Chơi   │ │  Đồ Ăn Vặt  ││
│  │  Game         │ │  Yêu Thích   ││
│  │               │ │              ││
│  │  💎 500 EXP   │ │  💎 300 EXP  ││
│  │  [Mua Ngay]   │ │  [Mua Ngay]  ││
│  └───────────────┘ └──────────────┘│
│                                     │
│  ┌───────────────┐ ┌──────────────┐│
│  │  🎬           │ │  ✈️          ││
│  │  Xem 1        │ │  Weekend     ││
│  │  Episode      │ │  Trip        ││
│  │               │ │              ││
│  │  💎 400 EXP   │ │  💎 5000 EXP ││
│  │  [Mua Ngay]   │ │  [🔒 Chưa đủ]││
│  └───────────────┘ └──────────────┘│
│                                     │
│  ┌─────────────────────────────┐   │
│  │ ⭐ Limited Edition          │   │
│  │                              │   │
│  │  🎁 NGHỈ 1 NGÀY KHÔNG PENALTY│  │
│  │     💎 2,000 EXP             │  │
│  │     ⏰ Còn 3 ngày            │   │  (Countdown for limited)
│  │     [Mua Ngay]               │   │
│  └─────────────────────────────┘   │
└─────────────────────────────────────┘
```

**Card Styles**:
- **Available**: Full color, bright
- **Can't Afford**: Grayed out, 🔒 icon
- **Limited Edition**: Gold border, countdown timer
- **Purchased**: Checkmark overlay, "Đã mua"

**Purchase Confirmation Dialog**:
```
┌─────────────────────────────────────┐
│  Xác Nhận Mua Phần Thưởng           │
├─────────────────────────────────────┤
│          🎮                          │
│                                     │
│    1 Giờ Chơi Game                  │
│                                     │
│  Giá: 500 EXP                       │
│  EXP hiện tại: 1,250                │
│  Còn lại sau khi mua: 750           │
│                                     │
│  ┌─────────────────────────────┐   │
│  │ ⚠️ Bạn có chắc muốn đổi     │   │
│  │    phần thưởng này không?   │   │
│  └─────────────────────────────┘   │
│                                     │
│     [Huỷ]         [Xác Nhận]        │
└─────────────────────────────────────┘
```

---

## 🎭 Hệ Thống Avatar & Level Progression

### Level Avatar System

**Concept**: Mỗi level có một avatar/pet riêng biệt thể hiện tiến trình của người dùng

**Level Progression Table**:

| Level | Tên Level | EXP Required | Avatar Theme | Đặc Điểm |
|-------|-----------|--------------|--------------|----------|
| 1 | Lạc Lối | 0 | Confused Pet | Mắt lác, lơ mơ |
| 2 | Tìm Đường | 1,000 | Explorer Pet | Đội mũ explorer |
| 3 | Khởi Động | 2,500 | Active Pet | Đang chạy/nhảy |
| 4 | Tập Trung | 5,000 | Focused Pet | Đeo kính, nghiêm túc |
| 5 | Siêu Tập Trung | 10,000 | Super Focus | Glowing eyes, aura |
| 6 | Chuyên Gia | 20,000 | Expert Pet | Graduation cap |
| 7 | Bậc Thầy | 40,000 | Master Pet | Staff/scepter |
| 8 | Huyền Thoại | 80,000 | Legendary | Wings, crown |

**Avatar Display Locations**:
1. **Profile Screen**: Large (120dp x 120dp)
2. **Level Card**: Medium (80dp x 80dp)
3. **Top Bar Badge**: Small (32dp x 32dp)

**Avatar Card Design** (trên Profile):
```
┌─────────────────────────────────────┐
│         Cấp độ                      │
│                                     │
│     ┌─────────────────────┐        │
│     │                      │        │
│     │      [AVATAR]        │        │  (Pet image)
│     │                      │        │
│     └─────────────────────┘        │
│                                     │
│        LẠC LỐI                      │  (Level name - bold)
│                                     │
│  ▰▰▰▰▰▰▰▰▱▱▱▱▱▱▱▱  60%            │  (Progress to next level)
│  800 / 1,000 EXP                    │
│                                     │
│  💡 Còn 200 EXP để lên level 2      │  (Motivational text)
└─────────────────────────────────────┘
```

**Level Up Animation**:
1. **Trigger**: Khi total EXP vượt threshold
2. **Animation Sequence**:
   - Screen flash (gold light)
   - Confetti animation (Lottie)
   - Old avatar fade out
   - New avatar fade in với scale animation
   - Text "LEVEL UP!" với bounce effect
   - Sound effect: Success chime
3. **Dialog**:
```
┌─────────────────────────────────────┐
│          🎉 LEVEL UP! 🎉            │
├─────────────────────────────────────┤
│                                     │
│      [OLD AVATAR] → [NEW AVATAR]    │
│                                     │
│    Lạc Lối  ➜  Tìm Đường           │
│                                     │
│  Chúc mừng! Bạn đã lên Level 2      │
│                                     │
│  🎁 Bonus: +50 EXP                  │
│  🔓 Unlocked: New avatar            │
│                                     │
│           [Tuyệt Vời!]              │
└─────────────────────────────────────┘
```

**Avatar Asset Requirements**:
> **Lưu ý**: User sẽ cung cấp các hình avatar cho mỗi level

**Asset Specifications**:
- Format: PNG với transparent background
- Size: 512x512px (sẽ scale xuống khi dùng)
- Style: Cartoon/cute/friendly (ADHD-friendly)
- Color palette: Vibrant but not overwhelming
- Expression: Positive, encouraging

**Folder Structure**:
```
res/
└── drawable/
    ├── avatar_level_1_lac_loi.png
    ├── avatar_level_2_tim_duong.png
    ├── avatar_level_3_khoi_dong.png
    ├── avatar_level_4_tap_trung.png
    ├── avatar_level_5_sieu_tap_trung.png
    ├── avatar_level_6_chuyen_gia.png
    ├── avatar_level_7_bac_thay.png
    └── avatar_level_8_huyen_thoai.png
```

**Avatar Utility Class**:
```java
public class AvatarManager {
    private static final int[] AVATAR_RESOURCES = {
        R.drawable.avatar_level_1_lac_loi,
        R.drawable.avatar_level_2_tim_duong,
        R.drawable.avatar_level_3_khoi_dong,
        R.drawable.avatar_level_4_tap_trung,
        R.drawable.avatar_level_5_sieu_tap_trung,
        R.drawable.avatar_level_6_chuyen_gia,
        R.drawable.avatar_level_7_bac_thay,
        R.drawable.avatar_level_8_huyen_thoai
    };
    
    public static int getAvatarForLevel(int level) {
        if (level >= 1 && level <= AVATAR_RESOURCES.length) {
            return AVATAR_RESOURCES[level - 1];
        }
        return AVATAR_RESOURCES[0]; // Default to level 1
    }
    
    public static String getLevelName(int level) {
        String[] names = {
            "Lạc Lối", "Tìm Đường", "Khởi Động", 
            "Tập Trung", "Siêu Tập Trung", 
            "Chuyên Gia", "Bậc Thầy", "Huyền Thoại"
        };
        if (level >= 1 && level <= names.length) {
            return names[level - 1];
        }
        return names[0];
    }
}
```

**Avatar Collection Screen** (Optional Feature):
```
┌─────────────────────────────────────┐
│  📚 Bộ Sưu Tập Avatar               │
├─────────────────────────────────────┤
│  ┌──────┐ ┌──────┐ ┌──────┐        │
│  │ ✓    │ │ ✓    │ │ 🔒   │        │  (Unlocked / locked)
│  │ [🐣] │ │ [🐥] │ │ [?]  │        │
│  │ Lv 1 │ │ Lv 2 │ │ Lv 3 │        │
│  └──────┘ └──────┘ └──────┘        │
│                                     │
│  ┌──────┐ ┌──────┐ ┌──────┐        │
│  │ 🔒   │ │ 🔒   │ │ 🔒   │        │
│  │ [?]  │ │ [?]  │ │ [?]  │        │
│  │ Lv 4 │ │ Lv 5 │ │ Lv 6 │        │
│  └──────┘ └──────┘ └──────┘        │
│                                     │
│  Progress: 2/8 Unlocked             │
└─────────────────────────────────────┘
```

---

## 📂 Category Management System

### Tổng Quan
Cho phép người dùng **tự tạo và quản lý categories** cho:
- ✅ Tasks (công việc)
- ✅ Penalties (hình phạt)
- ✅ Rewards (phần thưởng)

Mỗi category có **icon + màu sắc + tên** riêng để dễ phân biệt và organize.

---

### UI - Category Management Screen

```
┌─────────────────────────────────────┐
│  🗂️ Quản Lý Danh Mục                │
│  ┌─────────────────────────────┐   │
│  │ [Tasks] [Penalties] [Rewards]│   │  (Tab selector)
│  └─────────────────────────────┘   │
├─────────────────────────────────────┤
│  📋 Danh Mục Tasks        [+ Thêm]  │
│                                     │
│  ┌───────────────────────────────┐ │
│  │ 💪 Health & Fitness           │ │
│  │    #4CAF50          5 tasks   │ │  (Color + task count)
│  │              [Edit] [Delete]  │ │
│  └───────────────────────────────┘ │
│                                     │
│  ┌───────────────────────────────┐ │
│  │ 📚 Work & Study               │ │
│  │    #2196F3          12 tasks  │ │
│  │              [Edit] [Delete]  │ │
│  └───────────────────────────────┘ │
│                                     │
│  ┌───────────────────────────────┐ │
│  │ 🏠 Home & Family              │ │
│  │    #FF9800          8 tasks   │ │
│  │              [Edit] [Delete]  │ │
│  └───────────────────────────────┘ │
│                                     │
│  ┌───────────────────────────────┐ │
│  │ 🎮 Entertainment              │ │
│  │    #9C27B0          3 tasks   │ │
│  │              [Edit] [Delete]  │ │
│  └───────────────────────────────┘ │
└─────────────────────────────────────┘
```

---

### UI - Create/Edit Category Dialog

```
┌─────────────────────────────────────┐
│  Tạo Danh Mục Mới                   │
├─────────────────────────────────────┤
│  [Tên danh mục]                     │
│   ┌───────────────────────────┐    │
│   │ Health & Fitness          │    │  (Text input)
│   └───────────────────────────┘    │
│                                     │
│  [Icon]                             │
│   ┌────────────────────────────┐   │
│   │ 💪 🏃 🍎 🧘 🚴 🏋️ 🥗 💊 │   │  (Icon picker grid)
│   │ 🏊 ⚽ 🎾 🏀 🥊 🧗 🤸 🚶 │   │
│   │ 📚 💼 🖥️ 📝 📊 📖 🎓 🔬 │   │
│   │ 🏠 🍳 🧹 🛁 🛏️ 🌱 🔧 🎨 │   │
│   │ 🎮 🎬 🎵 📺 🎭 🎪 🎨 🎯 │   │
│   └────────────────────────────┘   │
│   (Selected: 💪)                   │
│                                     │
│  [Màu sắc]                          │
│   ┌────────────────────────────┐   │
│   │ 🔴 🟠 🟡 🟢 🔵 🟣 ⚫ ⚪ │   │  (Color picker)
│   │ 🟤 🩷 💛 💚 💙 💜 🩶 🩵 │   │
│   └────────────────────────────┘   │
│   Current: #4CAF50 ■               │
│                                     │
│  [Áp dụng cho]                      │
│   ☑️ Tasks                          │  (Checkboxes)
│   ☐ Penalties                       │
│   ☐ Rewards                         │
│                                     │
│     [Huỷ]           [Lưu]          │
└─────────────────────────────────────┘
```

**Features**:
1. **Text Input**: Tên category (max 30 chars)
2. **Icon Picker**: Grid 8x6 emojis, tappable, highlight selected
3. **Color Picker**: 16 pre-defined colors + custom color picker
4. **Apply To**: Multi-select cho task/penalty/reward
5. **Preview**: Realtime preview của category

---

### UI - Category Selector (trong Task/Penalty/Reward Forms)

**Dropdown Style**:
```
┌─────────────────────────────────────┐
│  [Category]                         │
│   ┌───────────────────────────┐    │
│   │ 💪 Health & Fitness    ▼ │    │  (Tap to expand)
│   └───────────────────────────┘    │
│                                     │
│   Dropdown expanded:                │
│   ┌───────────────────────────┐    │
│   │ 💪 Health & Fitness       │    │  (Selected)
│   │ 📚 Work & Study           │    │
│   │ 🏠 Home & Family          │    │
│   │ 🎮 Entertainment          │    │
│   │ ➕ Tạo danh mục mới...    │    │  (Create new option)
│   └───────────────────────────┘    │
└─────────────────────────────────────┘
```

**Chip Style** (Alternative):
```
┌─────────────────────────────────────┐
│  [Category]                         │
│                                     │
│  💪 Health  📚 Work  🏠 Home       │  (Horizontal scroll chips)
│  🎮 Fun  ➕ Thêm                    │
│                                     │
│  (Selected: 💪 Health - highlighted)│
└─────────────────────────────────────┘
```

---

### Database Schema - Category Entity

```java
@Entity(tableName = "categories")
public class Category {
    @PrimaryKey(autoGenerate = true)
    private long id;
    
    @ColumnInfo(name = "name")
    private String name; // "Health & Fitness"
    
    @ColumnInfo(name = "icon")
    private String icon; // Emoji or icon resource name
    
    @ColumnInfo(name = "color")
    private String color; // Hex color "#4CAF50"
    
    @ColumnInfo(name = "type")
    private String type; // "TASK", "PENALTY", "REWARD", "ALL"
    
    @ColumnInfo(name = "is_default")
    private boolean isDefault; // System categories can't be deleted
    
    @ColumnInfo(name = "created_at")
    private long createdAt;
    
    @ColumnInfo(name = "order_index")
    private int orderIndex; // For custom sorting
    
    // Getters and Setters
}
```

**Default Categories** (Pre-installed):

**For Tasks**:
- 💪 Health & Fitness - #4CAF50 (Green)
- 📚 Work & Study - #2196F3 (Blue)
- 🏠 Home & Family - #FF9800 (Orange)
- 🎮 Entertainment - #9C27B0 (Purple)
- 💰 Finance - #FFC107 (Amber)
- 🛒 Shopping - #E91E63 (Pink)
- 🚗 Transportation - #607D8B (Blue Gray)
- 🌟 Personal - #00BCD4 (Cyan)

**For Penalties**:
- 💪 Physical - #F44336 (Red)
- 💡 Mental - #FF9800 (Orange)
- 💰 Financial - #FFC107 (Amber)
- 🎭 Social - #9C27B0 (Purple)

**For Rewards**:
- 🎮 Digital - #2196F3 (Blue)
- 🍔 Food - #FF5722 (Deep Orange)
- 🎬 Media - #9C27B0 (Purple)
- ✈️ Experience - #00BCD4 (Cyan)

---

### CategoryDao

```java
@Dao
public interface CategoryDao {
    @Insert
    long insertCategory(Category category);
    
    @Update
    void updateCategory(Category category);
    
    @Delete
    void deleteCategory(Category category);
    
    @Query("SELECT * FROM categories WHERE type = :type OR type = 'ALL' ORDER BY order_index ASC")
    LiveData<List<Category>> getCategoriesByType(String type);
    
    @Query("SELECT * FROM categories ORDER BY order_index ASC")
    LiveData<List<Category>> getAllCategories();
    
    @Query("SELECT COUNT(*) FROM tasks WHERE category_id = :categoryId")
    int getTaskCountForCategory(long categoryId);
    
    @Query("UPDATE categories SET order_index = :newIndex WHERE id = :categoryId")
    void updateCategoryOrder(long categoryId, int newIndex);
}
```

---

### Update Task/Penalty/Reward Entities

**Task Entity Update**:
```java
@Entity(tableName = "tasks")
public class Task {
    // ... existing fields ...
    
    @ColumnInfo(name = "category_id")
    private long categoryId; // Foreign key to Category
    
    @Ignore
    private Category category; // For joined queries
    
    // ... getters and setters ...
}
```

**Penalty Entity Update**:
```java
@Entity(tableName = "penalties")
public class Penalty {
    // ... existing fields ...
    
    @ColumnInfo(name = "category_id")
    private long categoryId;
    
    @Ignore
    private Category category;
    
    // ... getters and setters ...
}
```

**Reward Entity Update**:
```java
@Entity(tableName = "rewards")
public class Reward {
    // ... existing fields ...
    
    @ColumnInfo(name = "category_id")
    private long categoryId;
    
    @Ignore
    private Category category;
    
    // ... getters and setters ...
}
```

---

## 🔗 Penalty Chain/Sequence System

### Tổng Quan
Hệ thống phạt **theo chuỗi liên tiếp** khi người dùng fail nhiều ngày:
- 📅 **Ngày 1 fail** → Penalty A
- 📅 **Ngày 2 fail liên tiếp** → Penalty B
- 📅 **Ngày 3 fail liên tiếp** → Penalty C
- 🔄 **Option lặp lại**: Ngày 4 → lại penalty A
- ➕ **Option cộng dồn**: Ngày 5 → Penalty A + Penalty B (khi lặp)

---

### UI - Create Penalty Chain

```
┌─────────────────────────────────────┐
│  ⛓️ Tạo Chuỗi Hình Phạt              │
├─────────────────────────────────────┤
│  [Tên chuỗi]                        │
│   ┌───────────────────────────┐    │
│   │ Chuỗi Phạt Thể Dục        │    │
│   └───────────────────────────┘    │
│                                     │
│  ━━━ Ngày Thất Bại Liên Tiếp ━━━   │
│                                     │
│  📅 Ngày 1:                         │
│   ┌───────────────────────────┐    │
│   │ 🏃 Chạy bộ 1km        [x] │    │  (Select penalty)
│   └───────────────────────────┘    │
│                                     │
│  📅 Ngày 2:                         │
│   ┌───────────────────────────┐    │
│   │ 🏃 Chạy bộ 2km        [x] │    │
│   └───────────────────────────┘    │
│                                     │
│  📅 Ngày 3:                         │
│   ┌───────────────────────────┐    │
│   │ 💪 20 burpees         [x] │    │
│   └───────────────────────────┘    │
│                                     │
│  📅 Ngày 4:                         │
│   ┌───────────────────────────┐    │
│   │ 💰 Donate 100k        [x] │    │
│   └───────────────────────────┘    │
│                                     │
│     [+ Thêm ngày]                   │
│                                     │
│  ━━━━━ Options ━━━━━               │
│                                     │
│  ☑️ Lặp lại chuỗi                   │  (Checkbox)
│     (Ngày 5 → lặp lại Ngày 1)       │
│                                     │
│  ☐ Cộng dồn khi lặp                 │  (Checkbox)
│     (Ngày 5 → Ngày 1 + Ngày 2)      │
│                                     │
│  ☐ Reset khi thành công             │  (Checkbox)
│     (Thành công 1 ngày → reset về 0)│
│                                     │
│  [Mức độ tăng dần]                  │
│   ⚪ Không tăng                     │
│   🔘 Tăng theo chuỗi                │  (Selected)
│   ⚪ Tăng gấp đôi mỗi lần           │
│                                     │
│     [Huỷ]           [Lưu]          │
└─────────────────────────────────────┘
```

---

### Penalty Chain Modes

#### Mode 1: Simple Sequence (Không lặp)
```
Day 1 fail → Penalty A (🏃 1km)
Day 2 fail → Penalty B (🏃 2km)
Day 3 fail → Penalty C (💪 20 burpees)
Day 4 fail → Penalty D (💰 Donate 100k)
Day 5+ fail → Penalty D (giữ nguyên max penalty)
```

#### Mode 2: Loop Sequence (Lặp lại)
```
Day 1 fail → Penalty A (🏃 1km)
Day 2 fail → Penalty B (🏃 2km)
Day 3 fail → Penalty C (💪 20 burpees)
Day 4 fail → Penalty A (🏃 1km) ← Lặp lại từ đầu
Day 5 fail → Penalty B (🏃 2km)
Day 6 fail → Penalty C (💪 20 burpees)
...cycle continues...
```

#### Mode 3: Loop + Cumulative (Lặp + Cộng dồn)
```
Day 1 fail → Penalty A (🏃 1km)
Day 2 fail → Penalty B (🏃 2km)
Day 3 fail → Penalty C (💪 20 burpees)
Day 4 fail → Penalty A + Penalty B (🏃 1km + 🏃 2km)
Day 5 fail → Penalty B + Penalty C (🏃 2km + 💪 20 burpees)
Day 6 fail → Penalty C + Penalty A (💪 20 burpees + 🏃 1km)
...cycle continues with stacking...
```

#### Mode 4: Escalating (Tăng dần)
```
Day 1 fail → Penalty A × 1 (🏃 1km)
Day 2 fail → Penalty B × 1 (🏃 2km)
Day 3 fail → Penalty C × 1 (💪 20 burpees)
Day 4 fail → Penalty A × 2 (🏃 2km) ← Double first penalty
Day 5 fail → Penalty B × 2 (🏃 4km)
Day 6 fail → Penalty C × 2 (💪 40 burpees)
...continues doubling...
```

---

### UI - Active Penalty Chain Display

```
┌─────────────────────────────────────┐
│  ⚠️ Chuỗi Thất Bại Hiện Tại         │
├─────────────────────────────────────┤
│  "Chuỗi Phạt Thể Dục"               │
│                                     │
│  Ngày thất bại liên tiếp: 3         │
│                                     │
│  ▰▰▰▱▱▱▱▱▱▱ Day 3 of 10            │
│                                     │
│  📅 Lịch sử:                        │
│  ┌───────────────────────────────┐ │
│  │ 13/01 ✗ 🏃 Chạy bộ 1km      │ │  (Day 1)
│  │ 14/01 ✗ 🏃 Chạy bộ 2km      │ │  (Day 2)
│  │ 15/01 ✗ 💪 20 burpees       │ │  (Day 3 - today)
│  └───────────────────────────────┘ │
│                                     │
│  🎯 Hôm nay (15/01):                │
│  ┌─────────────────────────────┐   │
│  │  💪 20 BURPEES              │   │  (Current penalty - highlighted)
│  │                              │   │
│  │  [✓ Đã hoàn thành]          │   │  (Confirm button)
│  └─────────────────────────────┘   │
│                                     │
│  ⚠️ Nếu thất bại ngày mai:          │
│  → 💰 Donate 100k                   │  (Next penalty preview)
│                                     │
│  💡 Hoàn thành tasks hôm nay để     │
│     reset chuỗi phạt về 0!          │
└─────────────────────────────────────┘
```

---

### Database Schema - Penalty Chain

**PenaltyChain Entity**:
```java
@Entity(tableName = "penalty_chains")
public class PenaltyChain {
    @PrimaryKey(autoGenerate = true)
    private long id;
    
    @ColumnInfo(name = "name")
    private String name; // "Chuỗi Phạt Thể Dục"
    
    @ColumnInfo(name = "is_active")
    private boolean isActive;
    
    @ColumnInfo(name = "loop_enabled")
    private boolean loopEnabled; // Lặp lại chuỗi
    
    @ColumnInfo(name = "cumulative_enabled")
    private boolean cumulativeEnabled; // Cộng dồn
    
    @ColumnInfo(name = "reset_on_success")
    private boolean resetOnSuccess; // Reset khi thành công
    
    @ColumnInfo(name = "escalation_mode")
    private String escalationMode; // "NONE", "LINEAR", "DOUBLE"
    
    @ColumnInfo(name = "created_at")
    private long createdAt;
    
    // Getters and Setters
}
```

**PenaltyChainItem Entity** (Chi tiết từng ngày):
```java
@Entity(tableName = "penalty_chain_items")
public class PenaltyChainItem {
    @PrimaryKey(autoGenerate = true)
    private long id;
    
    @ColumnInfo(name = "chain_id")
    private long chainId; // Foreign key to PenaltyChain
    
    @ColumnInfo(name = "day_number")
    private int dayNumber; // 1, 2, 3, 4...
    
    @ColumnInfo(name = "penalty_id")
    private long penaltyId; // Foreign key to Penalty
    
    @ColumnInfo(name = "multiplier")
    private float multiplier; // 1.0, 2.0 (for escalation)
    
    @ForeignKey(
        entity = PenaltyChain.class,
        parentColumns = "id",
        childColumns = "chain_id",
        onDelete = ForeignKey.CASCADE
    )
    
    @ForeignKey(
        entity = Penalty.class,
        parentColumns = "id",
        childColumns = "penalty_id"
    )
    
    // Getters and Setters
}
```

**PenaltyChainProgress Entity** (Track tiến trình):
```java
@Entity(tableName = "penalty_chain_progress")
public class PenaltyChainProgress {
    @PrimaryKey(autoGenerate = true)
    private long id;
    
    @ColumnInfo(name = "chain_id")
    private long chainId;
    
    @ColumnInfo(name = "current_day")
    private int currentDay; // Đang ở ngày thứ mấy trong chuỗi fail
    
    @ColumnInfo(name = "consecutive_fails")
    private int consecutiveFails; // Số ngày fail liên tiếp
    
    @ColumnInfo(name = "last_fail_date")
    private long lastFailDate;
    
    @ColumnInfo(name = "total_fails")
    private int totalFails; // Tổng số lần fail (all time)
    
    @ColumnInfo(name = "started_at")
    private long startedAt;
    
    @ForeignKey(
        entity = PenaltyChain.class,
        parentColumns = "id",
        childColumns = "chain_id",
        onDelete = ForeignKey.CASCADE
    )
    
    // Getters and Setters
}
```

---

### Penalty Chain Logic

**PenaltyChainManager.java**:
```java
public class PenaltyChainManager {
    
    /**
     * Tính penalty cho ngày hiện tại dựa trên chain rules
     */
    public static List<Penalty> calculatePenaltiesForDay(
        PenaltyChain chain,
        List<PenaltyChainItem> items,
        PenaltyChainProgress progress
    ) {
        List<Penalty> penalties = new ArrayList<>();
        
        int currentDay = progress.getCurrentDay();
        int chainLength = items.size();
        
        if (chain.isLoopEnabled()) {
            // Mode: Loop
            int dayIndex = (currentDay - 1) % chainLength;
            
            if (chain.isCumulativeEnabled()) {
                // Mode: Loop + Cumulative
                // Add current penalty + previous penalty
                int currentIndex = dayIndex;
                int previousIndex = (dayIndex - 1 + chainLength) % chainLength;
                
                penalties.add(getPenaltyForDay(items, currentIndex));
                penalties.add(getPenaltyForDay(items, previousIndex));
            } else {
                // Mode: Loop only
                penalties.add(getPenaltyForDay(items, dayIndex));
            }
        } else {
            // Mode: Simple sequence (no loop)
            int dayIndex = Math.min(currentDay - 1, chainLength - 1);
            penalties.add(getPenaltyForDay(items, dayIndex));
        }
        
        // Apply escalation
        if (chain.getEscalationMode().equals("DOUBLE")) {
            int cycleNumber = (currentDay - 1) / chainLength + 1;
            float multiplier = (float) Math.pow(2, cycleNumber - 1);
            applyMultiplier(penalties, multiplier);
        } else if (chain.getEscalationMode().equals("LINEAR")) {
            int cycleNumber = (currentDay - 1) / chainLength + 1;
            applyMultiplier(penalties, cycleNumber);
        }
        
        return penalties;
    }
    
    /**
     * Update progress khi user fail daily goal
     */
    public static void onDailyGoalFailed(
        PenaltyChainProgress progress,
        long currentDate
    ) {
        long lastFail = progress.getLastFailDate();
        boolean isConsecutive = isConsecutiveDay(lastFail, currentDate);
        
        if (isConsecutive) {
            progress.setConsecutiveFails(progress.getConsecutiveFails() + 1);
            progress.setCurrentDay(progress.getCurrentDay() + 1);
        } else {
            // Not consecutive, reset
            progress.setConsecutiveFails(1);
            progress.setCurrentDay(1);
            progress.setStartedAt(currentDate);
        }
        
        progress.setLastFailDate(currentDate);
        progress.setTotalFails(progress.getTotalFails() + 1);
    }
    
    /**
     * Reset progress khi user complete daily goal
     */
    public static void onDailyGoalCompleted(PenaltyChain chain, 
                                            PenaltyChainProgress progress) {
        if (chain.isResetOnSuccess()) {
            progress.setConsecutiveFails(0);
            progress.setCurrentDay(0);
        }
    }
    
    private static Penalty getPenaltyForDay(List<PenaltyChainItem> items, int index) {
        // Implementation to get penalty from database
        return null; // placeholder
    }
    
    private static void applyMultiplier(List<Penalty> penalties, float multiplier) {
        // Multiply severity or duration
        // Implementation depends on penalty type
    }
    
    private static boolean isConsecutiveDay(long lastDate, long currentDate) {
        // Check if currentDate is next day after lastDate
        long dayDiff = (currentDate - lastDate) / (24 * 60 * 60 * 1000);
        return dayDiff == 1;
    }
}
```

---

### UI - Penalty Chain Examples

**Example 1: Simple Fitness Chain**
```
┌─────────────────────────────────────┐
│  Chuỗi Phạt Tập Thể Dục             │
├─────────────────────────────────────┤
│  Day 1: 🏃 Chạy bộ 1km              │
│  Day 2: 🏃 Chạy bộ 2km              │
│  Day 3: 💪 30 squats                │
│  Day 4: 💪 20 burpees               │
│  Day 5: 🏃 Chạy bộ 5km              │
│                                     │
│  ☐ Lặp lại                          │
│  ☐ Cộng dồn                         │
│  ☑️ Reset khi thành công            │
└─────────────────────────────────────┘
```

**Example 2: Financial Penalty (Escalating)**
```
┌─────────────────────────────────────┐
│  Chuỗi Phạt Tài Chính               │
├─────────────────────────────────────┤
│  Day 1: 💰 Donate 20k               │
│  Day 2: 💰 Donate 50k               │
│  Day 3: 💰 Donate 100k              │
│                                     │
│  ☑️ Lặp lại                         │
│  ☐ Cộng dồn                         │
│  ☑️ Reset khi thành công            │
│  🔘 Tăng gấp đôi mỗi lần            │
│                                     │
│  Preview:                           │
│  Day 4: 💰 40k (Day 1 × 2)          │
│  Day 5: 💰 100k (Day 2 × 2)         │
│  Day 6: 💰 200k (Day 3 × 2)         │
└─────────────────────────────────────┘
```

**Example 3: Mixed Penalties (Loop + Cumulative)**
```
┌─────────────────────────────────────┐
│  Chuỗi Phạt Hỗn Hợp                 │
├─────────────────────────────────────┤
│  Day 1: 🏃 Chạy bộ 1km              │
│  Day 2: 📱 Không dùng social 1 ngày │
│  Day 3: 💰 Donate 50k               │
│                                     │
│  ☑️ Lặp lại                         │
│  ☑️ Cộng dồn                        │
│  ☐ Reset khi thành công             │
│                                     │
│  Preview cộng dồn:                  │
│  Day 4: 🏃 1km + 📱 No social       │
│  Day 5: 📱 No social + 💰 50k       │
│  Day 6: 💰 50k + 🏃 1km             │
└─────────────────────────────────────┘
```

---

### Penalty Notification for Chains

```
┌─────────────────────────────────────┐
│  🚨 Penalty Alert - Day 3           │
├─────────────────────────────────────┤
│  Bạn đã thất bại 3 ngày liên tiếp!  │
│                                     │
│  Hôm nay bạn phải:                  │
│  💪 20 burpees                      │
│                                     │
│  Nếu tiếp tục thất bại ngày mai:    │
│  💰 Donate 100k                     │
│                                     │
│  💡 Hoàn thành daily goal để reset! │
│                                     │
│     [Đánh dấu hoàn thành]           │
└─────────────────────────────────────┘
```

---

## 🏗️ Kiến Trúc Kỹ Thuật (Technical Architecture)

### Architecture Pattern
**Clean Architecture + MVVM**

```
┌─────────────────────────────────────┐
│         Presentation Layer          │
│  (Activities, Fragments, ViewModels)│
└───────────────┬─────────────────────┘
                │
┌───────────────▼─────────────────────┐
│          Domain Layer               │
│   (Use Cases, Business Logic)       │
└───────────────┬─────────────────────┘
                │
┌───────────────▼─────────────────────┐
│           Data Layer                │
│  (Repositories, Data Sources)       │
│   - Local DB (Room)                 │
│   - Preferences                     │
└─────────────────────────────────────┘
```

### Tech Stack

#### Core
- **Language**: Java (primary), Kotlin (optional for modern features)
- **Minimum SDK**: API 24 (Android 7.0)
- **Target SDK**: API 34 (Android 14)
- **Build Tool**: Gradle 8.2+

#### Android Jetpack
```gradle
// Architecture Components
implementation 'androidx.lifecycle:lifecycle-viewmodel:2.7.0'
implementation 'androidx.lifecycle:lifecycle-livedata:2.7.0'
implementation 'androidx.navigation:navigation-fragment:2.7.6'

// Database
implementation 'androidx.room:room-runtime:2.6.1'
annotationProcessor 'androidx.room:room-compiler:2.6.1'
implementation 'androidx.room:room-rxjava3:2.6.1'

// UI
implementation 'com.google.android.material:material:1.11.0'
implementation 'androidx.recyclerview:recyclerview:1.3.2'
implementation 'androidx.cardview:cardview:1.0.0'

// WorkManager (cho scheduled notifications)
implementation 'androidx.work:work-runtime:2.9.0'
```

#### Third-Party Libraries
```gradle
// Chart library
implementation 'com.github.PhilJay:MPAndroidChart:v3.1.0'

// Calendar view
implementation 'com.github.prolificinteractive:material-calendarview:2.0.1'

// Date/Time picker
implementation 'com.github.wdullaer:MaterialDateTimePicker:v4.2.3'

// Animations
implementation 'com.airbnb.android:lottie:6.3.0'

// Reactive
implementation 'io.reactivex.rxjava3:rxjava:3.1.8'
implementation 'io.reactivex.rxjava3:rxandroid:3.0.2'

// Gson for JSON
implementation 'com.google.code.gson:gson:2.10.1'

// Image loading (avatars, icons)
implementation 'com.github.bumptech.glide:glide:4.16.0'
```

---

## 📊 Database Schema (Room Database)

### Entity 1: Task
```java
@Entity(tableName = "tasks")
public class Task {
    @PrimaryKey(autoGenerate = true)
    private long id;
    
    @ColumnInfo(name = "title")
    private String title;
    
    @ColumnInfo(name = "description")
    private String description;
    
    @ColumnInfo(name = "start_time")
    private long startTime; // timestamp
    
    @ColumnInfo(name = "end_time")
    private long endTime; // timestamp
    
    @ColumnInfo(name = "exp_reward")
    private int expReward;
    
    @ColumnInfo(name = "priority")
    private int priority; // 1=High, 2=Medium, 3=Low
    
    @ColumnInfo(name = "category")
    private String category;
    
    @ColumnInfo(name = "repeat_type")
    private String repeatType; // ONCE, DAILY, WEEKLY, MONTHLY, YEARLY, CUSTOM
    
    @ColumnInfo(name = "repeat_pattern")
    private String repeatPattern; // JSON string cho custom pattern
    
    @ColumnInfo(name = "is_completed")
    private boolean isCompleted;
    
    @ColumnInfo(name = "completed_time")
    private long completedTime;
    
    @ColumnInfo(name = "created_at")
    private long createdAt;
    
    @ColumnInfo(name = "notification_enabled")
    private boolean notificationEnabled;
    
    @ColumnInfo(name = "notification_time_before")
    private int notificationTimeBefore; // minutes before start
    
    // Getters and Setters
}
```

### Entity 2: TaskCompletion (History)
```java
@Entity(tableName = "task_completions")
public class TaskCompletion {
    @PrimaryKey(autoGenerate = true)
    private long id;
    
    @ColumnInfo(name = "task_id")
    private long taskId;
    
    @ColumnInfo(name = "completion_date")
    private long completionDate; // date only, normalized
    
    @ColumnInfo(name = "completion_time")
    private long completionTime; // actual timestamp
    
    @ColumnInfo(name = "exp_earned")
    private int expEarned;
    
    @ColumnInfo(name = "bonus_exp")
    private int bonusExp;
    
    @ColumnInfo(name = "completion_status")
    private String status; // ON_TIME, EARLY, LATE, SKIPPED
    
    @ForeignKey(
        entity = Task.class,
        parentColumns = "id",
        childColumns = "task_id",
        onDelete = ForeignKey.CASCADE
    )
    
    // Getters and Setters
}
```

### Entity 3: UserProfile
```java
@Entity(tableName = "user_profile")
public class UserProfile {
    @PrimaryKey
    private long id; // Always 1 (singleton)
    
    @ColumnInfo(name = "total_exp")
    private int totalExp;
    
    @ColumnInfo(name = "current_exp")
    private int currentExp; // exp chưa dùng
    
    @ColumnInfo(name = "used_exp")
    private int usedExp;
    
    @ColumnInfo(name = "current_level")
    private int currentLevel;
    
    @ColumnInfo(name = "current_streak")
    private int currentStreak;
    
    @ColumnInfo(name = "best_streak")
    private int bestStreak;
    
    @ColumnInfo(name = "last_active_date")
    private long lastActiveDate;
    
    @ColumnInfo(name = "daily_exp_goal")
    private int dailyExpGoal;
    
    @ColumnInfo(name = "avatar_url")
    private String avatarUrl;
    
    // Getters and Setters
}
```

### Entity 4: Reward
```java
@Entity(tableName = "rewards")
public class Reward {
    @PrimaryKey(autoGenerate = true)
    private long id;
    
    @ColumnInfo(name = "title")
    private String title;
    
    @ColumnInfo(name = "description")
    private String description;
    
    @ColumnInfo(name = "exp_cost")
    private int expCost;
    
    @ColumnInfo(name = "icon_url")
    private String iconUrl;
    
    @ColumnInfo(name = "is_available")
    private boolean isAvailable;
    
    @ColumnInfo(name = "is_limited_edition")
    private boolean isLimitedEdition;
    
    @ColumnInfo(name = "created_at")
    private long createdAt;
    
    // Getters and Setters
}
```

### Entity 5: PurchaseHistory
```java
@Entity(tableName = "purchase_history")
public class PurchaseHistory {
    @PrimaryKey(autoGenerate = true)
    private long id;
    
    @ColumnInfo(name = "reward_id")
    private long rewardId;
    
    @ColumnInfo(name = "purchase_date")
    private long purchaseDate;
    
    @ColumnInfo(name = "exp_spent")
    private int expSpent;
    
    @ColumnInfo(name = "is_redeemed")
    private boolean isRedeemed;
    
    @ForeignKey(
        entity = Reward.class,
        parentColumns = "id",
        childColumns = "reward_id"
    )
    
    // Getters and Setters
}
```

### Entity 6: Penalty
```java
@Entity(tableName = "penalties")
public class Penalty {
    @PrimaryKey(autoGenerate = true)
    private long id;
    
    @ColumnInfo(name = "description")
    private String description; // "Chạy bộ 2km", "Không xem phim"
    
    @ColumnInfo(name = "severity")
    private int severity; // 1-5
    
    @ColumnInfo(name = "is_active")
    private boolean isActive;
    
    @ColumnInfo(name = "created_at")
    private long createdAt;
    
    // Getters and Setters
}
```

### Entity 7: PenaltyRecord
```java
@Entity(tableName = "penalty_records")
public class PenaltyRecord {
    @PrimaryKey(autoGenerate = true)
    private long id;
    
    @ColumnInfo(name = "penalty_id")
    private long penaltyId;
    
    @ColumnInfo(name = "triggered_date")
    private long triggeredDate;
    
    @ColumnInfo(name = "reason")
    private String reason; // "Không đạt daily goal: 500/1000 EXP"
    
    @ColumnInfo(name = "is_completed")
    private boolean isCompleted;
    
    @ColumnInfo(name = "completed_date")
    private long completedDate;
    
    @ForeignKey(
        entity = Penalty.class,
        parentColumns = "id",
        childColumns = "penalty_id"
    )
    
    // Getters and Setters
}
```

### DAOs (Data Access Objects)

```java
@Dao
public interface TaskDao {
    @Insert
    long insertTask(Task task);
    
    @Update
    void updateTask(Task task);
    
    @Delete
    void deleteTask(Task task);
    
    @Query("SELECT * FROM tasks WHERE id = :taskId")
    LiveData<Task> getTaskById(long taskId);
    
    @Query("SELECT * FROM tasks ORDER BY start_time ASC")
    LiveData<List<Task>> getAllTasks();
    
    @Query("SELECT * FROM tasks WHERE start_time >= :startOfDay AND start_time < :endOfDay ORDER BY start_time ASC")
    LiveData<List<Task>> getTasksForDay(long startOfDay, long endOfDay);
    
    @Query("SELECT * FROM tasks WHERE is_completed = 0 ORDER BY start_time ASC")
    LiveData<List<Task>> getPendingTasks();
    
    @Query("SELECT * FROM tasks WHERE category = :category")
    LiveData<List<Task>> getTasksByCategory(String category);
}

// Tương tự cho các DAOs khác: TaskCompletionDao, RewardDao, PenaltyDao...
```

---

## 🔔 Notification System Architecture

### Notification Types
1. **Task Reminder** - trước khi task bắt đầu
2. **Task Start** - khi đến giờ làm
3. **Task Overdue** - quá giờ chưa complete
4. **Daily Summary** - cuối ngày tổng kết
5. **Streak Alert** - sắp mất streak
6. **Level Up** - khi lên level mới
7. **Penalty Warning** - sắp bị phạt

### Implementation với WorkManager

```java
public class TaskReminderWorker extends Worker {
    public TaskReminderWorker(@NonNull Context context, 
                               @NonNull WorkerParameters params) {
        super(context, params);
    }
    
    @NonNull
    @Override
    public Result doWork() {
        long taskId = getInputData().getLong("task_id", -1);
        
        // Lấy task từ database
        Task task = getTaskFromDatabase(taskId);
        
        if (task != null && !task.isCompleted()) {
            // Show notification
            showNotification(task);
        }
        
        return Result.success();
    }
    
    private void showNotification(Task task) {
        NotificationCompat.Builder builder = 
            new NotificationCompat.Builder(getApplicationContext(), CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_notification)
                .setContentTitle(task.getTitle())
                .setContentText("Còn 15 phút nữa bắt đầu!")
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .addAction(R.drawable.ic_check, "Complete", completePendingIntent)
                .addAction(R.drawable.ic_snooze, "Snooze", snoozePendingIntent)
                .setAutoCancel(true);
                
        NotificationManagerCompat.from(getApplicationContext())
            .notify(task.getId(), builder.build());
    }
}
```

### Schedule Notifications
```java
public class NotificationScheduler {
    public static void scheduleTaskReminder(Context context, Task task) {
        Data inputData = new Data.Builder()
            .putLong("task_id", task.getId())
            .build();
            
        long delay = task.getStartTime() - 
                    (task.getNotificationTimeBefore() * 60 * 1000) - 
                    System.currentTimeMillis();
        
        OneTimeWorkRequest reminderWork = 
            new OneTimeWorkRequest.Builder(TaskReminderWorker.class)
                .setInputData(inputData)
                .setInitialDelay(delay, TimeUnit.MILLISECONDS)
                .build();
                
        WorkManager.getInstance(context).enqueue(reminderWork);
    }
}
```

---

## 🎮 Gamification Logic

### EXP Calculation Algorithm

```java
public class ExpCalculator {
    public static int calculateExp(Task task, long completionTime) {
        int baseExp = task.getExpReward();
        long startTime = task.getStartTime();
        long endTime = task.getEndTime();
        
        // Bonus cho hoàn thành đúng giờ
        if (completionTime <= endTime) {
            // Hoàn thành đúng giờ: +20%
            baseExp = (int)(baseExp * 1.2);
            
            // Hoàn thành sớm hơn 50% thời gian: +30%
            long duration = endTime - startTime;
            if (completionTime < startTime + (duration / 2)) {
                baseExp = (int)(baseExp * 1.3);
            }
        }
        
        return baseExp;
    }
    
    public static int calculateStreakBonus(int currentStreak) {
        // Mỗi 7 ngày streak: +10% exp cho tất cả tasks
        int weekMultiplier = currentStreak / 7;
        return weekMultiplier * 10; // percentage bonus
    }
    
    public static boolean isPerfectDay(List<Task> tasksToday, 
                                       List<TaskCompletion> completions) {
        // Check if ALL tasks today are completed
        return tasksToday.size() == completions.size();
    }
}
```

### Level System

```java
public class LevelSystem {
    private static final int[] LEVEL_THRESHOLDS = {
        0,      // Level 1: Lạc Lối
        1000,   // Level 2: Tìm Đường
        2500,   // Level 3: Khởi Động
        5000,   // Level 4: Tập Trung
        10000,  // Level 5: Siêu Tập Trung
        20000,  // Level 6: Chuyên Gia
        40000,  // Level 7: Bậc Thầy
        // ... more levels
    };
    
    public static int calculateLevel(int totalExp) {
        for (int i = LEVEL_THRESHOLDS.length - 1; i >= 0; i--) {
            if (totalExp >= LEVEL_THRESHOLDS[i]) {
                return i + 1;
            }
        }
        return 1;
    }
    
    public static int getExpForNextLevel(int currentLevel) {
        if (currentLevel < LEVEL_THRESHOLDS.length) {
            return LEVEL_THRESHOLDS[currentLevel];
        }
        return Integer.MAX_VALUE;
    }
}
```

---

## 🧠 ADHD-Specific Optimizations

### 1. Gentle Reminders
- Không spam notifications
- Sử dụng màu sắc calming (xanh dương, tím nhạt)
- Âm thanh notification nhẹ nhàng, không gây shock
- Option để tắt haptic feedback

### 2. Dopamine-Driven Design
- **Instant gratification**: Animation ngay khi complete task
- **Visual progress**: Progress bars, streaks, levels
- **Positive reinforcement**: Celebration animations, encouraging messages
- **Clear goals**: Daily EXP goal bar prominently displayed

### 3. Reduce Cognitive Load
- **Simple navigation**: Maximum 4 buttons trên bottom nav
- **One task at a time**: Highlight current task
- **Visual hierarchy**: Size, color, spacing để emphasize quan trọng
- **Smart defaults**: Pre-fill common values

### 4. Time Blindness Solutions
- **Visual time indicators**: "Còn 15 phút"
- **Color-coded urgency**: 
  - Green: > 1 hour
  - Yellow: 30-60 minutes
  - Orange: 15-30 minutes
  - Red: < 15 minutes
- **Time block visualization**: Gantt-like view cho daily schedule

### 5. Hyperfocus Support
- **Do Not Disturb mode**: Tự động khi đang làm task
- **Focus timer**: Pomodoro integration (optional)
- **Minimal distractions**: Clean UI, không có ads

### 6. Memory Aids
- **Task history**: Xem lại những gì đã làm
- **Notes section**: Ghi chú nhỏ cho task
- **Context tags**: Reminder về location, tools needed

---

## 📱 Màn Hình & Navigation Flow

```
┌──────────────────────────────────────────────┐
│             Splash Screen                    │
│          (App logo + loading)                │
└───────────────┬──────────────────────────────┘
                │
                ▼
┌──────────────────────────────────────────────┐
│          Onboarding (First Time)             │
│  - Giải thích app là gì                      │
│  - Setup daily goal                          │
│  - Chọn avatar                               │
└───────────────┬──────────────────────────────┘
                │
                ▼
┌──────────────────────────────────────────────┐
│           MainActivity                       │
│  ┌──────────────────────────────────────┐   │
│  │                                       │   │
│  │         Fragment Container            │   │
│  │                                       │   │
│  │  [HomeFragment]                       │   │
│  │  [TaskManagementFragment]             │   │
│  │  [StatisticsFragment]                 │   │
│  │  [ShopFragment]                       │   │
│  │  [ProfileFragment]                    │   │
│  │                                       │   │
│  └──────────────────────────────────────┘   │
│  ┌──────────────────────────────────────┐   │
│  │      Bottom Navigation Bar            │   │
│  │  [Info] [Home] [Add] [Shop]          │   │
│  └──────────────────────────────────────┘   │
└──────────────────────────────────────────────┘
                │
                ├─ Tap "Add" ─────────┐
                │                      ▼
                │         ┌──────────────────────┐
                │         │  AddTaskActivity     │
                │         │  - Input fields      │
                │         │  - DateTime picker   │
                │         │  - Save/Cancel       │
                │         └──────────────────────┘
                │
                ├─ Tap Task ──────────┐
                │                      ▼
                │         ┌──────────────────────┐
                │         │ TaskDetailActivity   │
                │         │ - View full info     │
                │         │ - Edit/Delete        │
                │         │ - Mark complete      │
                │         └──────────────────────┘
                │
                └─ Tap "Shop" ────────┐
                                       ▼
                          ┌──────────────────────┐
                          │  ShopFragment        │
                          │  - Reward grid       │
                          │  - Purchase dialog   │
                          └──────────────────────┘
```

---

## 🗂️ Package Structure

```
com.adhdfocusquest
│
├── ui/
│   ├── main/
│   │   ├── MainActivity.java
│   │   └── MainViewModel.java
│   │
│   ├── home/
│   │   ├── HomeFragment.java
│   │   ├── HomeViewModel.java
│   │   └── TaskAdapter.java
│   │
│   ├── tasks/
│   │   ├── TaskManagementFragment.java
│   │   ├── TaskManagementViewModel.java
│   │   ├── AddTaskActivity.java
│   │   ├── TaskDetailActivity.java
│   │   └── adapters/
│   │       ├── DailyTaskAdapter.java
│   │       ├── WeeklyTaskAdapter.java
│   │       └── MonthlyTaskAdapter.java
│   │
│   ├── stats/
│   │   ├── StatisticsFragment.java
│   │   ├── StatisticsViewModel.java
│   │   └── charts/
│   │       ├── ExpChartView.java
│   │       └── StreakChartView.java
│   │
│   ├── shop/
│   │   ├── ShopFragment.java
│   │   ├── ShopViewModel.java
│   │   ├── RewardAdapter.java
│   │   └── PurchaseDialog.java
│   │
│   └── profile/
│       ├── ProfileFragment.java
│       ├── ProfileViewModel.java
│       └── SettingsActivity.java
│
├── data/
│   ├── database/
│   │   ├── AppDatabase.java
│   │   ├── entities/
│   │   │   ├── Task.java
│   │   │   ├── TaskCompletion.java
│   │   │   ├── UserProfile.java
│   │   │   ├── Reward.java
│   │   │   ├── Penalty.java
│   │   │   └── ...
│   │   └── dao/
│   │       ├── TaskDao.java
│   │       ├── TaskCompletionDao.java
│   │       └── ...
│   │
│   ├── repository/
│   │   ├── TaskRepository.java
│   │   ├── UserRepository.java
│   │   ├── RewardRepository.java
│   │   └── AnalyticsRepository.java
│   │
│   └── preferences/
│       └── SharedPreferencesManager.java
│
├── domain/
│   ├── usecases/
│   │   ├── AddTaskUseCase.java
│   │   ├── CompleteTaskUseCase.java
│   │   ├── CalculateExpUseCase.java
│   │   ├── CheckDailyGoalUseCase.java
│   │   └── PurchaseRewardUseCase.java
│   │
│   └── models/
│       ├── TaskModel.java
│       └── UserStatsModel.java
│
├── services/
│   ├── NotificationService.java
│   ├── TaskReminderWorker.java
│   ├── DailyCheckWorker.java
│   └── StreakUpdateWorker.java
│
├── utils/
│   ├── DateTimeUtils.java
│   ├── ExpCalculator.java
│   ├── LevelSystem.java
│   ├── NotificationHelper.java
│   └── Constants.java
│
└── widgets/
    ├── CustomCalendarView.java
    ├── ExpProgressBar.java
    └── StreakBadge.java
```

---

## ⏱️ Timeline Triển Khai

### Phase 1: Foundation (Week 1-2)
- [ ] Setup project structure
- [ ] Implement database schema với Room
- [ ] Create basic models & entities
- [ ] Setup navigation architecture
- [ ] Implement SharedPreferences manager

### Phase 2: Core Task Management (Week 3-4)
- [ ] Home screen với daily task list
- [ ] Add/Edit/Delete task functionality
- [ ] Task detail screen
- [ ] Basic notification system
- [ ] Mark task as complete

### Phase 3: Multi-View Calendar (Week 5)
- [ ] Daily view implementation
- [ ] Weekly view implementation
- [ ] Monthly view với calendar
- [ ] Search & filter functionality

### Phase 4: Gamification (Week 6-7)
- [ ] EXP calculation logic
- [ ] Level system implementation
- [ ] Streak tracking
- [ ] Statistics screen với charts
- [ ] Profile overview

### Phase 5: Penalty System (Week 8)
- [ ] Daily goal checking
- [ ] Penalty management (CRUD)
- [ ] Penalty trigger logic
- [ ] Failed days tracking

### Phase 6: Shop & Rewards (Week 9)
- [ ] Reward management
- [ ] Shop interface
- [ ] Purchase logic
- [ ] Purchase history

### Phase 7: Advanced Notifications (Week 10)
- [ ] WorkManager scheduled tasks
- [ ] Smart reminders
- [ ] Quick actions on notifications
- [ ] Daily summary notifications

### Phase 8: Polish & ADHD Optimizations (Week 11-12)
- [ ] UI/UX refinements
- [ ] Animations & transitions
- [ ] Color coding theo urgency
- [ ] Onboarding flow
- [ ] Settings screen

### Phase 9: Testing & Bug Fixes (Week 13)
- [ ] Unit tests
- [ ] Integration tests
- [ ] UI tests với Espresso
- [ ] Bug fixing
- [ ] Performance optimization

### Phase 10: Beta & Launch (Week 14)
- [ ] Beta testing với users
- [ ] Feedback implementation
- [ ] Final polishing
- [ ] Play Store preparation
- [ ] Launch! 🚀

---

## 🎁 Tối Ưu & Features Bonus

### 1. Widget Support
- Home screen widget hiển thị:
  - Tasks hôm nay
  - Current EXP
  - Current streak
  - Quick add task button

### 2. Backup & Sync
- Export data to JSON
- Import data from backup
- Cloud sync (Google Drive integration - optional)

### 3. Themes
- Light mode (default)
- Dark mode (ADHD-friendly dark theme)
- Custom color schemes

### 4. Pomodoro Timer
- Integn với task
- 25 phút focus + 5 phút break
- Auto-pause notifications during focus

### 5. Habit Tracking
- Separate tab cho habits
- Streak visualization
- Habit suggestions based on ADHD research

### 6. Social Features (Advanced)
- Share progress với friends
- Accountability partner
- Leaderboards (optional, có thể gây stress)

### 7. AI Suggestions (Future)
- Smart task scheduling based on productivity patterns
- Suggest optimal task order
- Break reminder based on focus time

### 8. Voice Input
- Add task bằng voice command
- Quick capture ideas

### 9. Customizable Sounds
- Upload custom notification sounds
- Different sounds cho different task types

### 10. Analytics Export
- Export reports to PDF
- Share progress với therapist/coach

---

## 🎯 Success Metrics

### User Engagement
- Daily Active Users (DAU)
- Task completion rate
- Average streak length
- Retention rate (7-day, 30-day)

### ADHD-Specific Metrics
- % users maintaining >3 day streak
- Average time to complete task after notification
- Notification engagement rate
- Reward purchase frequency

### App Performance
- App load time < 2 seconds
- Notification delivery accuracy >99%
- Database query time < 100ms
- Crash-free rate >99.5%

---

## 🔒 Privacy & Security

- **Local-first**: All data stored locally on device
- **No tracking**: No analytics without explicit consent
- **Encrypted backup**: If cloud sync implemented
- **No ads**: Distraction-free experience
- **Open source considerations**: Có thể open-source để community contribute

---

## 📝 Kết Luận

Đây là một dự án **ambitious nhưng feasible** với timeline ~14 tuần. App này không chỉ là một todo app thông thường mà được thiết kế đặc biệt cho người ADHD với:

✅ **Gamification mạnh mẽ** - Tạo động lực bền vững  
✅ **ADHD-optimized UX** - Giảm cognitive load, tăng focus  
✅ **Flexible scheduling** - Hỗ trợ đầy đủ chu kỳ lặp lại  
✅ **Accountability system** - Penalty để giữ kỷ luật  
✅ **Rewarding experience** - Shop để tạo mục tiêu cụ thể  

---

**Next Steps**:
1. Review document này
2. Feedback/adjust features nếu cần
3. Tạo `implementation_plan.md` chi tiết cho Phase 1
4. Bắt đầu coding! 🚀

---

*Document này sẽ được update liên tục trong quá trình phát triển.*
