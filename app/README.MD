# build.gradle.kts: Đây là file cấu hình quá trình xây dựng ứng dụng (Build Configuration)

## Nó dùng để làm gì?
- Nó giúp Android Studio biết:
  - Ứng dụng có tên package là gì.
  - Hỗ trợ những phiên bản Android nào.
  - Sử dụng phiên bản Java nào.
  - Cần sử dụng những thư viện nào.
  - Cách biên dịch và đóng gói ứng dụng thành APK.

## Giải thích từng đoạn code trong build.gradle.kts.
1) Plugins.
    - plugins {
    -     alias(libs.plugins.android.application)
    - }
    - Khai báo plugin giúp Gradle hiểu đây là một dự án ứng dụng Android.
    - Plugin này cung cấp khả năng biên dịch Java, xử lý XML, đóng gói APK và nhiều tác vụ xây dựng ứng dụng khác. 
    - libs.plugins.android.application là bí danh được khai báo thông qua file
    - libs.versions.toml. Dùng để quản lý tập trung tên và phiên bản của các thư viện, plugin. Cơ chế này được gọi là Version Catalog
2) Android và namespace
    - android {
    -     namespace = "com.example.locationapp"
    -     compileSdk {
    -         version = release(37)
    -     }
    - android: Khối cầu hình ứng dụng Android
    - namespace: Không gian tên dùng cho các lớp được sinh ra như R
    - compileSdk: Phiên bản Android SDK dùng để biên dịch.
    - release(37): Sử dụng SDK API 37.
3) defaultConfig
    - defaultConfig {
    -     applicationId = "com.example.locationapp"
    -     min Sdk = 24
    -     targetSdk = 37
    -     versionCode = 1
    -     versionName = "1.0"
    -     
    -     testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    - applicationId: Mã định danh của ứng dụng trên thiết bị
    - minSdk: Phiên bản Android tối thiểu mà ứng dụng có thể chạy (hỗ trợ từ Android 7.0 trở lên)
    - targetSdk: Phiên bản Android tối đa mà ứng dụng có thể chạy (Phiên bản API mà ứng dụng hướng tới)
    - versionCode: số phiên bản nội bộ.
    - versionName: phiên bản công khai (Tên phiên bản người dùng nhìn thấy).
    - testInstrumentationRunner: Hỗ trợ chạy kiểm thử trên thiết bị Android.
    - 
4) buildTypes
    - buildTypes {
    -     release {
    -         optimization {
    -             enable = false
    -         }
    -     }
    - }
    - Cấu hình cách xây dựng ứng dụng. Thông thường có hai loại bản build:
      - Debug: Dùng khi lập trình và kiểm tra lỗi.
      - Release: Dùng khi phát hành ứng dụng.
    - enable = false trong cấu hình của bạn đang tắt tối ưu hóa cho bản Release.
5) compileOptions
    - compileOptions {
    -     sourceCompatibility = JavaVersion.VERSION_11
    -     targetCompatibility = JavaVersion.VERSION_11
    - }
    - Cấu hình phiên bản ngôn ngữ Java dùng để biên dịch.
    - sourceCompatibility: phiên bản ngôn ngữ Java dùng để biên dịch (Cú pháp và tính năng Java được phép sử dụng).
    - targetCompatibility: phiên bản ngôn ngữ Java được sử dụng để biên dịch ứng dụng (Phiên bản bytecode Java mà trình biên dịch tạo ra trước các bước chuyển đối cho Android.
6) dependencies
    - dependencies {
    -     implementation(libs.activity.ktx)
    -     implementation(libs.appcompat)
    -     implementation(libs.constraintlayout)
    -     implementation(libs.material)
    - 
    -     testImplementation(libs.junit)
    -     androidTestImplementation(libs.espressp.core)
    -     androidTestImplementation(libs.ext.junit)
    - dependencies là nơi khai báo những thư viện mà ứng dụng cần sử dụng. (Thư viện là tập hợp code được xây dựng sẵn để bạn sử dụng mà không phải tự lập trình mọi thứ từ đầu).
    - Các thư viện hiện có:
      - libs.activity.ktx: Hỗ trợ Activity và các tiện ích mở rộng cho Kotlin
      - libs.appcompat: Hỗ trợ các thành phần giao diện người dùng (Hỗ trợ Activity, giao diện và khả năng tương thích Android)
      - libs.constraintlayout: Hỗ trợ các thành phần giao diện người dùng (Thiết kế giao diện bằng ConstraintLayout)
      - libs.material: Cung cấp MaterialButton, MaterialCardView, TextInputLayout...
      - libs.junit: Hỗ trợ kiểm thử đơn vị(Kiểm thử logic Java)
      - libs.espresso.core: Hỗ trợ kiểm thử UI (Kiểm thử thao tác trên giao diện)
      - libs.ext.junit: Tích hợp JUnit với kiểm thử Android
    - Lưu ý:
      - implementation:	Thư viện dùng trong ứng dụng
      - testImplementation:	Thư viện dùng để kiểm thử trên JVM
      - androidTestImplementation:	Thư viện kiểm thử trên điện thoại hoặc máy ảo Android
##  Thêm thư viện định vị GPS 
- implementation("com.google.android.gms:play-services-location:21.3.0");

# AndroidManifest.xml: Đây là file khai báo những thông tin quan trọng của ứng dụng cho hệ điều hành Android.
- manifest; Thẻ gốc của file
- uses-permission: Khai báo các quyền cần thiết cho ứng dụng (Khai báo quyền ứng dụng cần)
- application: Thẻ chứa thông tin về ứng dụng (Cấu hình chung của ứng dụng)
- activity: Khai báo màn hình Activity
- intent-filter: Khai báo các Intent mà thành có thể tiếp nhận
- android:icon: Khai báo icon cho ứng dụng
- android:label: Khai báo tên ứng dụng
- android:theme: chủ đề giao diện
## Cập nhật quyền truy cập (uses-permission)
- Quyền truy cập vị trí:
  - ```xml
  - <uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
  - ```
  - Giải thích: FINE_LOCATION(vị trí chính xác): Có thể đạt độ chính xác vài mét trong điều kiện tốt.
  - ```xml
  - <uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />
  - ```
  - Giải thích: COARSE_LOCATION(vị trí gần đúng): Chỉ cung cấp khu vực vị trí tương đối.
 
# themes.xml: Tập hợp các thuộc tính quy định phong cách chung của ứng dụng
  - style: Khai báo một bộ thuộc tính giao diện.
  - name: Tên style do bạn đặt.
  - parent: Kế thừa thuộc tính từ style khác.
  - Material3: Hệ thống thiết kế Material Design3
  - DayNight: Hỗ trợ chế độ sáng và tối.
  - Light Chủ đề sáng.
  - NoActionBar Không hiển thị thành tiêu đề mặc định.
  - Thẻ item dùng để tùy chỉnh một thuộc tính của Theme
1) Thẻ resources:
  - ```xml<resources xmlns:tools="http://schemas.android.com/tools">```
  - Giải thích:
    - resources: Thẻ chứa các tài nguyên được khai báo trong file.
    - xmlns:tools: Khai báo không gian tên dành cho các thuộc tính hỗ trợ công cụ Android Studio.
2) Khai báo Theme gốc
  - ```xml<style name="Base.Theme.LocationApp"
    parent="Theme.Material3.DayNight.NoActionBar">```
  - Giải thích:
    - Base.Theme.LocationApp: Tên Thêm gốc của ứng dụng.
    - parent Theme mà chúng ta kế thừa

# drawable: là tài nguyên đồ họa trong Android, có thể dùng để hiển thị hình ảnh, icon, hình khối, màu nền, đường viền hoặc hiệu ứng khi nhấn nút.

## Một số thẻ thuộc tính của shape
   - shape: Khai báo hình khối.
   - android:shape="rectangle": hình chữ nhật.
   - solid: hình nền bên trong.
   - corners: Bo gó
   - android:radius="16dp": bán kính bo góc.
   - stroke: Tạo đuường viền.
   - android:width="1dp" độ dày đường viền.

# MainActivity.java: 
   - Manifest: Cung cấp tên các quyền của Android.
   - PackageManager: Cung cấp các hằng số biểu thị kết quả kiểm tra quyền.
   - ContextCompat: Hỗ trợ kiểm tra quyền tương thích với các phiên bản Android
## Kiểm tra xem ứng dụng của bạn đã được người dùng cấp quyền truy cập vị trí chính xác chưa
   -```xmlContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED;```
   - Giải thích: Hiểu đơn giản là ứng dụng đang hỏi hệ điều hành Android ơi, ứng dụng LocationApp của tôi đã được cấp quyền truy cập vị trí chính xác chưa?
   - Trong đó:
     - ContextCompat: Class cung cấp công cụ hỗ trợ kiểm tra quyền.
     - checkSelfPermission: Hàm kiểm tra quyền. (Hàm có sẵn dùng để kiểm tra quyền của ứng dụng)
     - this: Activity hiện tại, tức MainActivity.
     - ACCESS_FINE_LOCATION: Loại quyền mà bạn muốn kiểm tra.
   - Sau khi kểm tra, Android trả về một số nguyên:
     - 0: đã cấp quyền.
     - -1: chưa cấp quyền.
   - Phần so sánh kết quả:
      - ```xml== PackageManager.PERMISSION_GRANTED```
      - PackageManager.PERMOISSION_GRANTED: Hằng số biểu thị kết quả kiểm tra quyền.(là một hằng số có giá trị bằng 0)

## Yêu cầu cấp quyền vị trí
- Đầu tiên, chúng chúng ta có hàm hasLocationPermission() để kiểm tra quyền. Bây giờ, nếu chưa có quyền, ứng dụng cần hiển thị hộp thoại xin cấp quyền của Android. 
- Android cung cấp hai cách phổ biến để yêu cầu cấp quyền:
  - requestPermissions(): cách cũ, phải quản lý requestCode
  - Activity Result API: Cách hiện đại, dễ xử lý kết quả hơn.

## Activity Result API: Yêu cầu cấp quyền vị trí
1) Các thư viện cần import: giúp chúng ta yêu cầu cấp quyền và nhận kết quả từ người dùng.
    - ```xml import androidx.activity.result.ActivityResultLauncher;```
    - Giải thích: ActivityResultLauncher: Hỗ trợ yêu cầu cấp quyền và nhận kết quả từ người dùng (Đây là class cung cấp công cụ để khởi chạy một yêu cầu và nhận kết quả trả về).
        - Ví dụ: ứng dụng muốn:
            - Xin quyền truy cập vị trí.
            - Xin quyền sử dụng Camera.
            - Mở thử viện ảnh để chọn ảnh.
            - Mở một Activity khác và nhận kết quả.
            - Phương thức quan trọng của class này là lauch() - dùng để khởi chạy yêu cầu.
    - ```xml import androidx.activity.result.contract.ActivityResultContracts;```      
    - Giải thích: ActivityResultContracts: Hỗ trợ yêu cầu cấp quyền và nhận kết quả từ người dùng (Đây là class chứa các loại yêu cầu được AndroidX định nghĩa sẵn.
        - RequestPermission: Yêu cầu cấp quyền (Xin một quyền).
        - RequestMultiplePermissions: Yêu cầu cấp nhiều quyền (Xin nhiều quyền).
        - GetContent: Mở thử viện ảnh để chọn ảnh (chọn nội dung, ví dụ ảnh).
        - TakePicture: Mở camera để chụp ảnh (chụp ảnh).
        - startActivityForResult: Mở một Activity khác và nhận kết quả.
2)  Hàm ActivityResultLauncher: Khai báo công cụ xin quyền.
    - ```xml 
      private final ActivityResultLauncher<String[]> locationPermissionLauncher =
        registerForActivityResult(
                new ActivityResultContracts.RequestMultiplePermissions(),
                result -> {
                    // Xử lý kết quả cấp quyền ở bước sau.
                }
        );```
    - Giải thích:
    - ActivityResultLauncher<String[]> : Đây là kiểu dữ liệu của công cụ thực hiện yêu cầu.
    - String[]: là mảng chuỗi. Chúng ta sử dụng mảng vì cần yêu cầu hai quyền vị trí cùng lúc.
    - locationPermissionLauncher: là tên biến do chúng ta tự đặt, đại diện cho công cụ xin quyền vị trí.
    - registerForActivityResult(): Đăng ký với Android rằng ứng dụng sẽ thực hiện một yêu cầu và nhận kết quả trả về.
    - new ActivityResultContracts.RequestMultiplePermissions(): Cho Android biết loại yêu cầu của chúng ta là xin nhiều quyền cùng lúc.
    - result -> {...}: Đây là biểu thức Lambda. Phần code bên trong sẽ được thực hiện khi Android trả về kết quả cấp quyền.
3) requestLocationPermission() Viết hàm yêu cầu cấp quyền
    - ```xml private void requestLocationPermission() {
      locationPermissionLauncher.launch(
                new String[]{
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                }
      );}```
    - Giải thích:
    - private void requestLocationPermission(): Đây là hàm do chúng ta tự viết để yêu cầu cấp quyền. kiểu void nghĩa là hàm không trả về giá trị.
    - locationPermissionLauncher.launch(): Đây là hàm thực hiện yêu cầu cấp quyền.( thực hiện yêu cầu đã đăng ký ở phần trước).
    - new String[]: Đây là mảng chuỗi. Chúng ta sử dụng mảng vì cần yêu cầu hai quyền vị trí cùng lúc (Tạo một mảng chứa danh sách hai quyền mà chúng ta muốn yêu cầu Android cấp).
   
## Cập nhật giao diện theo trạng thái cấp quyền.
1) Kiến thức:
- Trong XML, chúng ta đã thiết kế giao diện. Bây giờ cần sử dụng Java để điều khiển các thành phần giao diện đó.
- Để Java có thể thay đổi nội dung, màu chữ và màu nền của thẻ này, chúng ta cần ánh xạ các thành phần từ XML sang java bằng findViewById()
- findViewById() Đây là phương thức dùng để tìm thành phần giao diện thông qua ID đã khai báo trong XML.
- vd:
  - XML: ```XML android:id="@+id/gps_status_title"```
  - Java: ```xml findViewById(R.id.gps_status_title)```

2) Xác nhận thành phần cần ánh xạ.
- gps_status_card:	Thay đổi màu nền trạng thái
- gps_status_title:	Thay đổi tiêu đề trạng thái
- gps_status_subtitle:	Thay đổi nội dung mô tả
- btn_start_tracking:	Cho phép hoặc vô hiệu hóa nút ghi hành trình

3) Các thư viện phụ vụ.
- ```xml 
    import android.view.View;
    import android.widget.TextView;
    import com.google.android.material.button.MaterialButton;```
- Giải thích:
  - View: Điều khiển thành phần giao diện nói chung.
  - TextView: Điều khiển văn bản.
  - MaterialButton: Điều khiển nút MaterialButton.

4) Hàm ảnh xạ:
- ```xml 
  private void initViews() {
    gpsStatusCard = findViewById(R.id.gps_status_card);

    gpsStatusTitle = findViewById(R.id.gps_status_title);

    gpsStatusSubtitle = findViewById(R.id.gps_status_subtitle);

    btnStartTracking = findViewById(R.id.btn_start_tracking);
    }```
- Giải thích:
  - initViews(): là hàm tự viết dùng để gom các thao tác ánh xạ giao diện từ XMl sang Java, giúp Java có thể điều khiển giao diện và giúp code dễ quản lý hơn.
  - Chủ yếu chỉ thực hiện ánh xạ, chưa thay đổi nội dung giao diện.

5) Hàm cập nhật trạng thái giao diện
- ```
  xml private void updatePermissionUI() {
    if (hasLocationPermission()) {
        gpsStatusCard.setBackgroundColor(
                ContextCompat.getColor(this, R.color.warning_background)
        );
        gpsStatusTitle.setText(R.string.gps_checking_title);
        gpsStatusTitle.setTextColor(
                ContextCompat.getColor(this, R.color.warning_text)
        );
        gpsStatusSubtitle.setText(R.string.gps_checking_subtitle);
    } else {
        gpsStatusCard.setBackgroundColor(
                ContextCompat.getColor(this, R.color.error_background)
        );
        gpsStatusTitle.setText(R.string.permission_denied_title);
        gpsStatusTitle.setTextColor(
                ContextCompat.getColor(this, R.color.error_text)
        );
        gpsStatusSubtitle.setText(R.string.permission_denied_subtitle);
    }
    btnStartTracking.setEnabled(false);
    }```
- Giải thích: Nhiệm vụ của hàm là cập nhật giao diện dựa trên trạng thái quyền vị trí.
  - update: Cập nhật.
  - Permission: Quyền truy cập.
  - UI: Giao diện người dùng.
  - ```
    xml gpsStatusCard.setBackgroundColor(
        ContextCompat.getColor(this, R.color.error_background)
    );``` 
  - setBackgroundColor: là hàm có sẵn của Android dùng để thay đổi màu nền.
  - ContextCompat.getColor: là hàm có sẵn của Android dùng để lấy màu từ tài nguyên (dùng để lấy giá trị màu đã khai báo trong color.xml).
  - ```xml gpsStatusTitle.setText(R.string.permission_denied_title);```
  - setText: là hàm có sẵn của Android dùng để thay đổi nội dung của TextView.
  - ```xml 
    gpsStatusTitle.setTextColor(
        ContextCompat.getColor(this, R.color.error_text)
    );```
  - setTextColor: là hàm có sẵn của Android dùng để thay đổi màu chữ.
  - ```xml btnStartTracking.setEnabled(false);```
  - setEnabled: là hàm có sẵn của Android dùng để vô hiệu hóa nút.
- Luồng chạy của Android khi áp dụng updatePermissonUI() trước khi người dùng chọn cấp quyền hay không thì nên để Hàm có chày cùng với android sau khi người dùng chọn có cấp quyền hay không thì mới cập nhật lại.

## Kiểm tra GPS đã bật hay chưa.
- Kiến thức: Tại sao phải kiểm tra GPS?
  - Người dùng có thể đã cấp quyền vị trí cho ứng dụng nhưng lại tắt dịch vụ vị trí trên điện thoại
  - Luồng xử lý:
    - hasLocationPermission(): Kiểm tra quyền vị trí -->  <<Đã cấp quyền>> --> Kiểm tra cái đặt vị trí (Kiểm tra GPS đã bật hay chưa):
        - Trường hợp 1: chưa bật --> Yêu cầu bật vị trí.
        - Trường hợp 2: đã bật phù hợp --> Lấy dữ liệu vị trí.
1) Thư viện cần:
- Trong dự án LocationApp, chung ta đã thêm thư viện:
- ```xml implementation("com.google.android.gms:play-services-location:21.3.0")```
- Giải thích: Thư viện này cung cấp các lớp hỗ trợ kiểm tra cài đặt và lấy dữ liệu vị trí.
    - LocationServices: Cung cấp các client làm việc với dịch vụ vị trí.
    - LocationRequest: Cấu hình yêu cầu lấy vị trí.
    - LocationSettingsRequest: Mô ta yêu cầu về cài đặt vị trí.
    - settingsClient: Kiểm tra cài đặt vị trí trên thiết bị.
    - Priority: Xác định mức ưu tiên độ chính xác.
    - ResolvableApiException: Hỗ trợ yếu cầu người dùng thay đổi cài đặt khi có thể.
- Chúng ta sẽ sử dụng SettingsClient để kiểm tra xem cài đặt vị trí có đáp ứng yêu cầu theo dõi hành trình hay không.

2) Tạo LocationRequest
- Kiến thức: LocationRequest: là một lớp có sẵn trong thư viện Google Play Services Location để cấu hình yêu cầu lấy vị trí.
- Nó dùng để mô tả yêu cầu của ứng dụng đối với việc lấy dữ liệu vị trí, chẳng hạn:
    - Muốn lấy vị trí với độ chính xác như thế nào?
    - Muốn nhận dữ liệu vị trí bao lâu một lần?
    - Khoảng thời gian tối thiểu giữa các lần cập nhật là bao nhiêu?

3) Hàm tạo cấu hình yêu cầu lấy vị trí cho ứng dụng
- ```xml 
  private void createLocationRequest() {

    locationRequest = new LocationRequest.Builder(
            Priority.PRIORITY_HIGH_ACCURACY,
            1000L
    )
            .setMinUpdateIntervalMillis(500L)
            .build();
  }```
- Giải thích: hàm có nhiệm vụ tạo cấu hình yêu cầu lấy vị trí cho ứng dụng. Nó chưa thực sự lấy tọa độ và cũng chưa kiểm tra GPS đã bật hay chưa.
- Chỗ  ```xml new LocationRequest.Builder(
                  Priority.PRIORITY_HIGH_ACCURACY,
                  1000L
       )```
- Giải thích:
  - LocationRequest.Builder: là lớp có sẵn trong thư viện Google Play Services Location để tạo cấu hình yêu cầu lấy vị trí.
  - Builder: Giúp chúng ta xây dựng một đối tượng bằng cách thiết lập từng thông số. Ở đây được truyền vào 2 tham số.
    - Tham số 1: Độ chính xác: ```xml Priority.PRIORITY_HIGH_ACCURACY```
      - Nghĩa là nó yêu cầu hệ thống ưu tiên lấy vị trí có độ chính xác cao.
      - Vì ứng dụng của chúng ta cần tính quãng đường di chuyển nên ưu tiên độ chính xác cao. Tuy nhiên, lựa chọn này không đảm bảo vị trí luôn chính xác và có thể tiêu hao pin nhiều hơn.
      - Các mức ưu tiên:
        - PRIORITY_HIGH_ACCURACY: Độ chính xác cao (ưu tiên độ chính xác cao).
        - PRIORITY_BALANCED_POWER_ACCURACY: Độ chính xác trung bình nhưng tiêu hao pin ít (cân bằng độ chính xác và pin).
        - PRIORITY_LOW_POWER: Ưu tiên tiết kiệm pin nhưng độ chính xác thấp.
        - PRIORITY_NO_POWER: Độ chính xác thấp nhất nhưng tiết kiệm pin nhất (nhận cập nhật thụ động từ nguồn khác).
    - Tham số 2: Khoảng thời gian cập nhật mong muốn:
      - 1000 là 1000 mili giây.
      - L biểu thị kiểu dữ liệu long trong Java.
  - setMinUpdateIntervalMillis(500L)
    - Đây là hàm có sẵn dùng để thiết lập khoảng thời gian cập nhật nhanh nhất đươợc yêu cầu
  - build(); Sau khi thiết lập đầy đủ các thông số, build() sẽ tạo đối tượng LocationRequest hoàn chỉnh và gán vào biến locationRequest.
4) Tạo hàm LocationSettingsRequest
- hàm LocationRequest để xác định nhu cầu lấy vị trí của ứng dụng. Bây giờ sẽ sử dụng cấu hình đó tạo yêu cầu kiểm tra cài đặt GPS.
- ```xml 
  private void createLocationSettingsRequest() {

    locationSettingsRequest = new LocationSettingsRequest.Builder()
            .addLocationRequest(locationRequest)
            .build();
    }```
- Giải thích:Nhiệm vụ của hàm là tạo yêu cầu kiểm tra cài đặt vị trí.
- ```xml .addLocationRequest(locationRequest)``` nó tiếp nhận đối tượng LocationRequest đã được tạo ở trên.
- build(); Sau khi thiết lập đầy đủ các thông số, build() sẽ tạo đối tượng LocationSettingsRequest hoàn chỉnh và gán vào biến locationSettingsRequest.

5) Kiểm tra cài đặt GPS trên điện thoại
- ```xml 
  private void checkLocationSettings(){
        settingsClient = LocationServices.getSettingsClient(this);
        settingsClient.checkLocationSettings(locationSettingsRequest)
                .addOnSuccessListener(reponse -> { 
                    Toast.makeText(
                            this,
                            "Cài đặt vị trí đã đáp ứng yêu cầu",
                            Toast.LENGTH_SHORT
                    ).show();
                })
                .addOnFailureListener(exception -> {
                    Toast.makeText(
                            this,
                            "Cài đặt vị trí chưa đáp ứng yêu cầu",
                            Toast.LENGTH_SHORT
                    ).show();
                });
    }```
- Giải thích: 
- ```xml settingsClient = LocationServices.getSettingsClient(this);```
- trong đó:
  - LocationServices: Cung cấp các client làm việc với dịch vụ vị trí. (lớp có sẵn của goodle)
  - getSettingsClient: Hỗ trợ kiểm tra cài đặt vị trí trên thiết bị. (Hàm có sẵn dùng để lấy đối tượng settingClient)
  - this: Activity hiện tại, tức MainActivity. (Đại diện cho MainActivity hiện đại)
  - settingsClient: Kiểm tra cài đặt vị trí trên thiết bị.  (Biêến do chúng ta tự đặt để lưu đối tượng vừa lấy)
-```xml settingsClient.checkLocationSettings(locationSettingsRequest)```
- Trong đó:
  - Hàm checkLocationSettings() dùng để kiểm tra cài đặt vị trí trên thiết bị (là một hàm của thư viện sẽ nhận yêu cầu mà chúng ta đã tạo ở bước 10.2 và thực hiện kiểm tra cài đặt v trí).
  - Chương trình này không đứng chờ kết quả mà sẽ nhận kết quả thông callback
- ```xml 
  .addOnSuccessListener(response -> {

    // Xử lý khi kiểm tra thành công

    })```
- Trong đó:
  - Đây là hàm có sẵn dùng để đăng ký callback khi kiểm tra thành công.
  - response là tham số chứa kết quả kiểm tra thành công.
- ```xml 
  .addOnFailureListener(exception -> {

    // Xử lý khi kiểm tra thất bại

    });```
- Trong đó:
  - Đây là hàm có sẵn dùng để đăng ký callback khi kiểm tra thất bại.
  - exception chứa thông tin về nguyên nhân thất bại. Sau này chúng ta sẽ sử dụng nó để xác định có yêu cầu người dùng bật vị trí hay không

## hiển thị hộp thoại yêu cầu bật GPS
1) Các thư viên cần:
   - ```xml 
     import com.google.android.gms.common.api.ResolvableApiException;
     import androidx.activity.result.IntentSenderRequest;
     import android.app.Activity;```
   - Giải thích:
     - esolvableApiException:	Xử lý lỗi có phương án giải quyết
     - IntentSenderRequest:	Tạo yêu cầu mở hộp thoại xử lý của hệ thống
     - Activity:	Sử dụng hằng số kiểm tra kết quả người dùng lựa chọn
2) Tạo Laucher nhận kết quả GPS
   - ```xml 
     private final ActivityResultLauncher<IntentSenderRequest> gpsSettingsLauncher =
        registerForActivityResult(
                new ActivityResultContracts.StartIntentSenderForResult(),
                result -> {

                    if (result.getResultCode() == Activity.RESULT_OK) {

                        checkLocationSettings();

                    } else {

                        showGpsUnavailable();

                    }
                }
        );```

   - Giải thích: 
     - gpsSettingsLauncher: Đây là biến do chúng ta tự đặt tên, có nhiệm vụ gửi yêu cầu mở hộp thoại và nhận kết quả sau khi người dùng lựa chọn.
     - new ActivityResultContracts.StartIntentSenderForResult() : Đây là lớp có sẵn của Android, giúp thực hiện yêu cầu thông qua IntentSender và nhận kết quả trả về.
3) 
-  ```xml exception instanceof ResolvableApiException: ```
- instanceof là toán tử có sẵn trong Java, dùng để kiểm tra đối tượng có thuộc kiểu dữ liệu được chỉ định hay không.

# LocationHelper.java (cần chỉnh)
- Kiến thức:
  - FusedLocationProviderClient là lớp có sẵn trong thư viện Google Play Services Location, giúp lấy vị trí thiết bị bằng cách kết hợp nhiều nguồn dữ liệu như GPS, Wi-Fi, mạng di động và cảm biến.
  - Phân biệt với SettingsClient
    - SettingsClient:	Kiểm tra cài đặt vị trí
    - LocationRequest:	Cấu hình nhu cầu lấy vị trí
    - LocationSettingsRequest:	Tạo yêu cầu kiểm tra cài đặt
    - FusedLocationProviderClient:	Lấy dữ liệu vị trí
    - Location:	Chứa dữ liệu vị trí nhận được
    - LocationCallback:	Nhận kết quả cập nhật vị trí
- Phân biệt:
  - MainActivity.java
    - Quản lý giao diện.
    - Xin quyền vị trí.
    - Kiểm tra GPS đã bật hay chưa.
    - Hiển thị dữ liệu.
  - LocationHelper.java
    - Khởi tạo dịch vụ lấy vị trí.
    - Bắt đầu cập nhật vị trí.
    - Nhận dữ liệu vị trí.
    - Dừng cập nhật vị trí.
  - JourneyTracker.java
    - Tính tổng quản đường.
    - Phân biệt đứng yên và di chuyển.
    - Lọc sai số GPS
    - Quản lý hành trình.

## Hoàn thiện LocationHelper.java
- ```xml 
  public LocationHelper(Context context,
                          LocationListener locationListener) {
        this.context = context;
        this.locationListener = locationListener;
        fusedLocationClient =
                LocationServices.getFusedLocationProviderClient(context);
        locationCallback = new LocationCallback() {

            @Override
            public void onLocationResult(LocationResult locationResult) {
                if (locationResult == null) {
                    return;
                }
                for (Location location : locationResult.getLocations()) {

                    LocationHelper.this.locationListener
                            .onLocationChanged(location);
                }
            }
  };```
- Giải thích:
  -  fusedLocationClient = LocationServices.getFusedLocationProviderClient(context); : Dòng này thực sự khởi tạo client để làm việc với dịch vụ vị trí của google  

# MainActivity.java (tt)
1) Thêm thư viện:
- ```xml 
  import android.location.Location;
  import java.util.Locale;```
  
- Giải thích:
    - Location:	Chứa dữ liệu vị trí nhận được
    - Locale:	Quy định cách định dạng số khi hiển thị