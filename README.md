# TRAVEL.ZIP — 객체지향 프로그래밍(OOP) 기반 포트폴리오 데이터 생성기

1차 과제에서 제작한 개인 여행 포트폴리오(`TRAVEL.ZIP`)의 콘텐츠 관리 및 페이지 데이터 생성 과정을 **Java 객체지향 프로그래밍**으로 개선한 프로젝트입니다.

* **1차 포트폴리오 사이트:** https://jookyung0.github.io/
* **개선 전 원본 코드 비교:** [before/index.html](./before/index.html)
* **개선 후 반영된 페이지:** [site/index.html](./site/index.html)
* **자동 생성된 산출물:** [output/gallery-data.js](./output/gallery-data.js), [output/archive-summary.html](./output/archive-summary.html)

---

## 1. 어떤 기능을 왜 개선했는가? (개선 전후 비교)

### 이전 방식 (Before: `before/index.html`)
1차 과제의 `index.html`은 5개 도시의 메타데이터(`CHAPTER_META`), 30장의 사진 정보(`PHOTO_ARCHIVE`), 그리고 필터 탭의 도시별 사진 개수(`Hong Kong (10)`, `All (30)`)가 HTML과 `<script>` 내부에 **수동으로 하드코딩**되어 있었습니다.
* 새 사진이나 도시를 추가할 때 HTML 버튼 영역과 JS 배열을 동시에 수정해야 하며, 총 개수(`(10)`, `(30)`)를 사람이 직접 계산해 고쳐야 했습니다.
* 장소명 누락, 잘못된 이미지 확장자, 중복 사진 등록, 범위를 벗어난 위·경도 입력 등을 사전에 차단할 검증 장치가 없었습니다.

### 개선 방식 (After: `src/` + `site/index.html`)
Java OOP 프로그램이 도시(`CityGallery`)와 사진(`PhotoEntry`)을 객체로 관리·검증하고, 검증을 통과한 데이터만으로 웹페이지에 바로 반영되는 `gallery-data.js`와 요약 페이지 `archive-summary.html`을 **자동 생성**하도록 구조를 개선했습니다.
* `site/index.html`에서는 수동으로 적어 두었던 데이터 배열과 필터 버튼을 제거하고, Java가 생성한 `gallery-data.js`의 `CITY_STATS`, `CHAPTER_META`, `PHOTO_ARCHIVE`를 읽어 탭 개수와 갤러리를 자동 렌더링합니다.
* 겉모습과 기존 인터랙션(도시 필터, 라이트박스, 영상 재생, 벚꽃 효과)은 그대로 유지하면서도, 데이터 무결성 보장과 콘텐츠 확장성을 확보했습니다.

---

## 2. 주요 객체의 역할과 협력 구조

### 객체 협력 흐름도
```text
[Main (Composition Root)]
   │  1) 구현체 조립 (InMemoryGalleryRepository 주입)
   │  2) TravelArchiveSeed를 통해 도시·사진 데이터 검증 및 등록
   ▼
[PortfolioBuildService] ──(Association)──▶ [GalleryRepository] ◁-- [InMemoryGalleryRepository]
   │                                              │ (보관: 0..*)
   │ (Dependency: 호출 시 전달)                     ▼
   ▼                                       [CityGallery] ──(보관)──▶ [PhotoEntry (record)]
[PortfolioFormatter] ◁──┬── [JsDataFormatter]      (gallery-data.js 생성)
                        └── [HtmlSummaryFormatter] (archive-summary.html 생성)
```

### CRC 카드 (책임과 협력자)

| 클래스 / 인터페이스 | 책임 (Responsibilities: 보관 정보 + 수행 동작) | 협력자 (Collaborators) |
| :--- | :--- | :--- |
| **`PhotoEntry`** *(record)* | 사진 1장의 도시명, 배지 클래스, 파일명, 장소명, 설명 보관. 생성 시 공백 값 및 허용 확장자(`.jpg/.jpeg/.png/.webp`) 검증 | 없음 |
| **`CityGallery`** | 도시 메타데이터(이름, 배지, 제목, 설명, 위·경도)와 소속 사진 목록 보관. 좌표 포맷팅, 사진 개수 자동 계산, 도시·배지 불일치 및 중복 파일 차단 | `PhotoEntry` |
| **`GalleryRepository`** *(interface)* | 도시 갤러리 저장(`save`), 이름 조회(`findByName`), 전체 목록 조회(`findAll`) 규약 정의 (`InMemoryGalleryRepository`가 구현) | `CityGallery` |
| **`PortfolioFormatter`** *(interface)* | 검증된 도시 목록을 문자열 결과물로 변환(`format`)하는 공통 규약 정의 (`JsDataFormatter`, `HtmlSummaryFormatter`가 구현) | `CityGallery`, `PhotoEntry` |
| **`PortfolioBuildService`** | 저장소와 포매터 사이의 전체 생성 유스케이스를 조율(도시 등록, 사진 추가, 전체 개수 집계, 포맷 변환 위임) | `GalleryRepository`, `PortfolioFormatter`, `CityGallery`, `PhotoEntry` |
| **`Main`** *(Composition Root)* | 사용할 구현체(`InMemoryGalleryRepository`, 포매터 2종)를 선택·조립하고 결과 파일을 `output/`과 `site/`에 출력 | 전체 객체 |

---

## 3. 적용한 객체지향 개념과 핵심 설계 결정

### ① 캡슐화, 불변식(Invariant), 실패 원자성, 스냅샷 보호
* **생성자 가드(Guard Check):** `PhotoEntry`와 `CityGallery`는 생성 시점에 빈 문자열, 잘못된 이미지 확장자, 위도(`-90.0 ~ 90.0`)·경도(`-180.0 ~ 180.0`) 범위 이탈을 `IllegalArgumentException`으로 차단해 유효한 상태만 생성되도록 보장합니다.
* **실패 원자성(Failure Atomicity):** `CityGallery.addPhoto()`는 도시 불일치·배지 불일치·중복 파일 검사를 모두 통과한 뒤에만 내부 리스트에 추가(`Check -> Commit`)하므로, 잘못된 요청이 거절되어도 기존 유효 상태가 훼손되지 않습니다.
* **스냅샷 반환(Snapshot Out):** `CityGallery.photos()`와 `InMemoryGalleryRepository.findAll()`은 내부 컬렉션 참조를 직접 노출하지 않고 `List.copyOf()`로 불변 복사본을 반환해 외부의 임의 수정(`clear()`, `add()`)을 차단합니다.

### ② 핵심 설계 결정 1: Association(생성자 주입) vs Dependency(메서드 매개변수) 분리
* `PortfolioBuildService`는 프로그램 실행 동안 계속 데이터를 조회해야 하는 `GalleryRepository`를 **생성자 주입(Association, `private final` 필드)**으로 보유합니다.
* 반면 출력 형식을 결정하는 `PortfolioFormatter`는 필드에 고정하지 않고 `build(PortfolioFormatter formatter)`의 **매개변수(Dependency)**로 전달받습니다. 덕분에 서비스 인스턴스를 새로 만들지 않고도 **하나의 서비스 객체**로 웹 반영용 `JsDataFormatter`와 요약 리포트용 `HtmlSummaryFormatter`를 자유롭게 교체해 실행할 수 있습니다.

### ③ 핵심 설계 결정 2: 상속(Inheritance) 대신 인터페이스 기반 합성·위임(Composition) 선택
* 출력 형식 확장을 위해 공통 부모 클래스를 상속받는 대신 `PortfolioFormatter` 인터페이스와 구현체 분리(Realization)를 선택했습니다. 각 포매터가 서로 공유할 내부 상태가 없고 출력 문자열 생성 정책만 다르기 때문에, 인터페이스를 통해 `PortfolioBuildService` 코드를 수정하지 않고도 추후 JSON·Markdown 등 새 포매터를 쉽게 추가할 수 있습니다.

---

## 4. 동작 확인 사례 (`VerificationTest.java`)

`src/VerificationTest.java`에 정상 동작, 경계·예외 상황, 상태 유지, 확장성 4가지 범주의 자동 검증 코드를 작성해 실행했습니다.

| 구분 | 입력 / 요청 조건 | 예상 결과 | 실제 확인 결과 |
| :--- | :--- | :--- | :--- |
| **정상 동작** | 기존 5개 도시·30장 등록 후 `JsDataFormatter`, `HtmlSummaryFormatter` 각각 실행 | 총 30장·홍콩 10장 집계, 좌표(`22.3193° N, 114.1694° E`) 및 JS/HTML 결과 정상 생성 | **PASS** (`site/index.html`에서 5개 도시 탭 및 30장·라이트박스 정상 동작 확인) |
| **경계·예외** | 공백 장소명(`"   "`), `.txt` 확장자, 위도 `90.1`, 다른 도시 사진 등록, 미등록 도시(`"Paris"`) 조회 | 규칙에 따라 `IllegalArgumentException` 또는 `IllegalStateException` 발생 | **PASS** (5가지 비정상 입력 모두 의도한 예외 발생 확인) |
| **상태 유지** | 홍콩 갤러리에 이미 등록된 사진 중복 추가 시도 및 `photos()` 반환 리스트에 `clear()` 호출 | 중복 추가 거절 후 기존 10장 유지(실패 원자성), 스냅샷 수정 시 `UnsupportedOperationException` 발생 | **PASS** (예외 발생 이후에도 기존 사진 10장 상태 그대로 보존) |
| **확장·변경** | 기존 클래스 수정 없이 새 도시 `Busan`과 사진 1장 추가 후 `JsDataFormatter` 실행 | 총 사진 수 31장, `31 Frames Across 6 Places` 문구와 `Busan` 데이터 자동 반영 | **PASS** (기존 포매터·서비스 코드 수정 없이 자동 반영 확인) |

---

## 5. 다른 방법과 비교한 이점 · 비용 · 한계

* **이점:** HTML/JS에 데이터를 직접 작성하는 방식에 비해 컴파일 시점 타입 검사와 객체 내부 가드 조건으로 오타·누락·중복 데이터를 원천 차단할 수 있습니다. 또한 데이터 저장(`Repository`), 규칙 관리(`CityGallery`/`PhotoEntry`), 출력 형식(`Formatter`)이 분리되어 새 출력 형식이나 새 도시를 추가할 때 변경 범위가 최소화됩니다.
* **비용:** 단순 정적 배열 1개로 관리하던 구조보다 클래스·인터페이스 파일 수(11개)가 늘어났고, 사진 데이터를 수정할 때마다 로컬에서 Java 프로그램을 다시 실행해 결과물을 재생성해야 하는 빌드 단계가 추가되었습니다.
* **한계:**
  * 현재 데이터 등록이 `TravelArchiveSeed.java` 코드 내부에 작성되어 있어, 비개발자가 수정하려면 외부 CSV/JSON 파일 로더(예: `FileGalleryRepository`)를 추가로 구현해야 합니다.
  * 정적 GitHub Pages 환경 특성상 브라우저에서 사용자가 직접 새 사진을 실시간으로 등록·저장하는 기능은 포함하지 않았으며, 로컬 생성 후 반영하는 정적 파이프라인으로 동작합니다.

---

## 6. 실행 및 사이트 반영 방법

### 사전 요구사항
* Java 17 이상 (JDK 21 LTS 환경에서 검증 완료)

### 컴파일, 생성 및 테스트 실행
프로젝트 루트(`travel-zip-oop/`)에서 아래 명령어를 순서대로 실행합니다.

```bash
# 1. 컴파일
javac -encoding UTF-8 -d out src/*.java

# 2. 포트폴리오 데이터 생성 (output/gallery-data.js, site/gallery-data.js, output/archive-summary.html)
java -cp out Main

# 3. 확인 사례 4종 자동 검증 테스트 실행
java -cp out VerificationTest
```

### 사이트 반영 및 확인 방법
1. `java -cp out Main` 실행 시 생성된 `gallery-data.js`가 `site/gallery-data.js`에 자동으로 반영됩니다.
2. `site/index.html`을 브라우저에서 열어 기존 포트폴리오 화면과 필터 탭·라이트박스 동작을 확인합니다.
3. GitHub Pages에 배포할 경우 `site/` 폴더 내부 파일들을 그대로 게시하면 됩니다.

---

## 7. 참고 자료 및 출처
* 1차 과제 개인 포트폴리오 원본(`TRAVEL.ZIP`): 본인 작성 ([before/index.html](./before/index.html))
* 폰트: Google Fonts (`Cormorant Garamond`, `Gowun Batang`, `Gowun Dodum`)
* 설계 구조 참고: 객체지향 프로그래밍 수업 자료(CRC 카드, 불변식·실패 원자성, `Repository`/`Formatter`/`Service` 책임 분리 및 Composition Root 패턴)