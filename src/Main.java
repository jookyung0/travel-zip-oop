import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {
        // 1. 객체 조립 (Composition Root)
        GalleryRepository repository = new InMemoryGalleryRepository();
        PortfolioBuildService service = new PortfolioBuildService(repository);

        // 2. 검증된 TRAVEL.ZIP 데이터 등록
        TravelArchiveSeed.load(service);

        // 3. 하나의 서비스 객체로 서로 다른 포매터 2개 실행 (다형성 + 호출 시점 의존)
        String jsOutput = service.build(new JsDataFormatter());
        String htmlOutput = service.build(new HtmlSummaryFormatter());

        // 4. 결과 파일 저장 (output/ 및 site/에 동시 반영)
        Path outputDir = Path.of("output");
        Path siteDir = Path.of("site");
        Files.createDirectories(outputDir);
        Files.createDirectories(siteDir);

        Files.writeString(outputDir.resolve("gallery-data.js"), jsOutput, StandardCharsets.UTF_8);
        Files.writeString(siteDir.resolve("gallery-data.js"), jsOutput, StandardCharsets.UTF_8);
        Files.writeString(outputDir.resolve("archive-summary.html"), htmlOutput, StandardCharsets.UTF_8);

        System.out.println("생성 완료! 총 사진 수: " + service.totalPhotoCount() + "장");
        System.out.println("- output/gallery-data.js");
        System.out.println("- site/gallery-data.js");
        System.out.println("- output/archive-summary.html");
    }
}