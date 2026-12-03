# No Arrow Gravity — Fabric 26.3

Mod Fabric vô hiệu hóa trọng lực cho **mũi tên thường và mũi tên tẩm thuốc** (`net.minecraft.world.entity.projectile.arrow.Arrow`), giúp mũi tên bay thẳng mà không ảnh hưởng đến mũi tên quang phổ (`SpectralArrow`) hay đinh ba (`ThrownTrident`).

## Cách 1: Build tự động trên GitHub (không cần cài Java/Gradle trên máy)

1. Tạo một repository mới trên GitHub và tải toàn bộ các file trong thư mục `NoArrowGravity-Fabric-26.3` lên (bao gồm cả thư mục ẩn `.github/workflows/build.yml`).
2. Vào tab **Actions** trên GitHub -> chọn workflow **Build Fabric 26.3 Mod JAR** đang chạy (hoặc bấm **Run workflow**).
3. Khi build xong, tải file `.jar` ở mục **Artifacts** (`no-arrow-gravity-fabric-26.3`).
4. Copy file `.jar` vào thư mục `.minecraft/mods/`.

## Cách 2: Build trực tiếp trên máy tính

1. Cài đặt **JDK 25** (ví dụ Eclipse Temurin 25) và **Gradle 9.9.2** (hoặc Gradle 9.6+).
2. Mở Terminal/CMD trong thư mục `NoArrowGravity-Fabric-26.3` và chạy:
   - Windows: `build.bat` hoặc `gradle build`
   - Linux/macOS: `gradle build`
3. Lấy file `no-arrow-gravity-1.0.0+26.3.jar` trong `build/libs/` (không lấy file `-sources.jar`).
4. Đặt file `.jar` vào thư mục `mods` của Minecraft Fabric `26.3` (nếu chơi nhiều người, cần cài cả trên server và client).
