# CS-DPC 리모트 (Android WebView 앱)

`CS-DPC-76.html` 웹 화면을 안드로이드 WebView로 감싼 앱입니다.
- 앱 이름: **CS-DPC 리모트**
- 패키지: `co.kr.koweld.csdpc`
- 최소 사양: Android 8.0 (API 26) 이상, 가로/세로 자유 회전, 전체화면

## 앱 전용으로 추가된 것 (assets/CS-DPC-76.html)
원본 `CS-DPC-76.html`은 그대로 두고, 앱 assets 사본에만 다음을 적용했습니다.
- **네트워크 스트림(ESP32-CAM MJPEG) 입력**: 카메라 연결 방식에서 `네트워크 스트림 (ESP32-CAM MJPEG)` 선택 → URL 입력(예 `http://192.168.0.10:81/stream`) → `연결`.
  앱에서 `fetch`로 MJPEG를 받아 JPEG 프레임을 캔버스에 그리고 `canvas.captureStream()`으로 `camVideo`에 공급하므로 기존 추적·야간모드·레이저 오버레이 파이프라인이 그대로 동작합니다. `/jpg` 같은 단일 스냅샷 주소는 100ms 간격으로 다시 받습니다.
- **설정 저장**: 카메라 방식·URL을 localStorage와 SharedPreferences(`CSDPCNative`)에 함께 저장해 재실행 시 자동 연결합니다.
- **기동 동작**: 앱에서는 저장된 소스(없으면 기기 카메라)로 자동 연결합니다.

## WebView 설정 (MainActivity.java)
- JavaScript, DOM Storage, 파일 접근, `allowUniversalAccessFromFileURLs`, `allowFileAccessFromFileURLs`
- `MIXED_CONTENT_ALWAYS_ALLOW`, 매니페스트 `usesCleartextTraffic="true"` (http MJPEG 허용)
- 카메라 권한 요청 + `onPermissionRequest`에서 VIDEO_CAPTURE 허용
- 파일 선택(`<input type=file>` 사진/촬영) → 갤러리 선택창 연결

## 빌드
빌드 정의는 `android/ci/android.yml`에 있습니다. 저장소 쓰기 토큰(Pickle GitHub 연결)에 GitHub App `workflows` 권한이 없어
`.github/workflows/android.yml` 위치로는 올리지 못했습니다. GitHub 웹에서 새 파일 `.github/workflows/android.yml`로
이 파일 내용을 붙여 넣으면 `main` push 시 Gradle 8.7 + JDK 17로 `assembleDebug`를 실행해 APK를 아티팩트로 올리고,
`android-v*` 태그를 push하면 GitHub Release에 `CS-DPC-remote.apk`를 첨부합니다.

로컬 빌드: `android/` 폴더에서 `gradle assembleDebug` (Gradle 8.7+, JDK 17, Android SDK 34).
같은 `~/.android/debug.keystore`로 서명해야 이전 버전(v1.0) 위에 덮어 설치됩니다(키가 다르면 먼저 삭제 후 설치).

## 버전
- v1.1 (versionCode 2): CS-DPC-76 웹 화면 반영
- v1.0 (versionCode 1): CS-DPC-68 웹 화면

## 배포
- Release `android-v1.1`: https://github.com/csokok-koweld/cs-dpc/releases/download/android-v1.1/CS-DPC-76.apk
- Release `android-v1.0`: https://github.com/csokok-koweld/cs-dpc/releases/download/android-v1.0/CS-DPC-remote.apk
