import java.util.List;

public class VerificationTest {
    private static int passed = 0;

    public static void main(String[] args) {
        testNormalGeneration();
        testBoundaryAndInvalidInputs();
        testStatePreservationAndSnapshot();
        testExtensibilityWithNewCity();

        System.out.println("\n========================================");
        System.out.println("ALL VERIFICATION CASES PASSED: " + passed + " cases");
        System.out.println("========================================");
    }

    // 1. 정상 동작 확인
    private static void testNormalGeneration() {
        GalleryRepository repo = new InMemoryGalleryRepository();
        PortfolioBuildService service = new PortfolioBuildService(repo);
        TravelArchiveSeed.load(service);

        assertEquals(30, service.totalPhotoCount(), "전체 사진 수는 30장이어야 함");
        assertEquals(10, repo.findByName("Hong Kong").photoCount(), "홍콩 사진 수는 10장이어야 함");
        assertEquals("22.3193° N, 114.1694° E", repo.findByName("Hong Kong").formattedCoordinate(), "좌표 형식 검증");

        String js = service.build(new JsDataFormatter());
        assertTrue(js.contains("30 Frames Across 5 Places"), "JS 출력에 자동 합산 문구 포함");

        String html = service.build(new HtmlSummaryFormatter());
        assertTrue(html.contains("5 Cities, 30 Photos"), "HTML 요약에 도시/사진 수 포함");
        pass("1. 정상 동작: 5개 도시·30장 등록 및 JS/HTML 포맷 생성 확인");
    }

    // 2. 경계·예외 상황 확인
    private static void testBoundaryAndInvalidInputs() {
        assertThrows(IllegalArgumentException.class,
                () -> new PhotoEntry("Hong Kong", "hk", "a.jpg", "   ", "설명"),
                "공백 장소명 거부");

        assertThrows(IllegalArgumentException.class,
                () -> new PhotoEntry("Hong Kong", "hk", "memo.txt", "장소", "설명"),
                "지원하지 않는 확장자(.txt) 거부");

        assertThrows(IllegalArgumentException.class,
                () -> new CityGallery("Test", "ts", "Title", "Desc", 90.1, 127.0),
                "위도 경계값 초과(90.1) 거부");

        GalleryRepository repo = new InMemoryGalleryRepository();
        PortfolioBuildService service = new PortfolioBuildService(repo);
        TravelArchiveSeed.load(service);

        assertThrows(IllegalStateException.class,
                () -> service.addPhotoToCity("Hong Kong",
                        new PhotoEntry("Tokyo", "ty", "new_tokyo.jpg", "도쿄", "도시 불일치")),
                "다른 도시 사진 등록 거부");

        assertThrows(IllegalArgumentException.class,
                () -> repo.findByName("Paris"),
                "존재하지 않는 도시 조회 거부");

        pass("2. 경계·예외 상황: 공백/확장자/위도경계/도시불일치/미등록도시 예외 발생 확인");
    }

    // 3. 상태 유지 (실패 원자성 & 스냅샷 보호) 확인
    private static void testStatePreservationAndSnapshot() {
        GalleryRepository repo = new InMemoryGalleryRepository();
        PortfolioBuildService service = new PortfolioBuildService(repo);
        TravelArchiveSeed.load(service);

        CityGallery hk = repo.findByName("Hong Kong");
        int beforeCount = hk.photoCount();

        // 중복 파일 추가 시도 -> 예외 발생
        assertThrows(IllegalStateException.class,
                () -> hk.addPhoto(new PhotoEntry("Hong Kong", "hk", "KakaoTalk_20261130_000328540_09.jpg", "중복", "중복 테스트")),
                "중복 이미지 파일 등록 거부");

        // 실패 후에도 기존 유효 상태(10장) 유지 확인
        assertEquals(beforeCount, hk.photoCount(), "예외 발생 후 기존 사진 개수 유지(실패 원자성)");

        // 스냅샷 외부 수정 차단 확인
        List<PhotoEntry> snapshot = hk.photos();
        assertThrows(UnsupportedOperationException.class, snapshot::clear, "스냅샷 리스트 외부 수정 차단");
        assertEquals(beforeCount, hk.photoCount(), "스냅샷 수정 시도 후 내부 상태 유지");

        pass("3. 상태 유지: 실패 원자성 및 스냅샷 외부 수정 차단 확인");
    }

    // 4. 확장·변경 확인
    private static void testExtensibilityWithNewCity() {
        GalleryRepository repo = new InMemoryGalleryRepository();
        PortfolioBuildService service = new PortfolioBuildService(repo);
        TravelArchiveSeed.load(service);

        // 기존 클래스 수정 없이 새 도시 'Busan'과 사진 1장 추가
        service.registerCity(new CityGallery(
                "Busan", "bs",
                "Busan — Sea Breeze & Coastal Train",
                "해운대 바다와 청사포 철길의 파란 기록.",
                35.1796, 129.0756
        ));
        service.addPhotoToCity("Busan", new PhotoEntry("Busan", "bs", "busan_01.jpg", "📍 부산 청사포", "바다 빛깔이 선명했던 오후."));

        assertEquals(31, service.totalPhotoCount(), "확장 후 총 사진 수 31장");
        String js = service.build(new JsDataFormatter());
        assertTrue(js.contains("31 Frames Across 6 Places"), "JS 출력 자동 갱신 확인");
        assertTrue(js.contains("Busan"), "새 도시 Busan 반영 확인");

        pass("4. 확장·변경: 새 도시(Busan)·사진 추가 시 기존 코드 수정 없이 31장/6개 도시 자동 반영 확인");
    }

    private static void assertEquals(Object expected, Object actual, String message) {
        if (!expected.equals(actual)) {
            throw new AssertionError(message + " | expected=" + expected + ", actual=" + actual);
        }
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void assertThrows(Class<? extends Throwable> expectedType, Runnable action, String message) {
        try {
            action.run();
        } catch (Throwable t) {
            if (expectedType.isInstance(t)) {
                return;
            }
            throw new AssertionError(message + " | unexpected exception: " + t.getClass().getSimpleName());
        }
        throw new AssertionError(message + " | expected exception " + expectedType.getSimpleName() + " was not thrown");
    }

    private static void pass(String label) {
        passed++;
        System.out.println("[PASS] " + label);
    }
}