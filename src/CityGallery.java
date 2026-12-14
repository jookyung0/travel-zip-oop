import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CityGallery {
    private final String name;
    private final String badgeClass;
    private final String title;
    private final String description;
    private final double latitude;
    private final double longitude;
    private final List<PhotoEntry> photos = new ArrayList<>();

    public CityGallery(
            String name,
            String badgeClass,
            String title,
            String description,
            double latitude,
            double longitude
    ) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("도시 이름은 필수입니다.");
        }
        if (badgeClass == null || !badgeClass.matches("^[a-z][a-z0-9-]{0,19}$")) {
            throw new IllegalArgumentException("유효하지 않은 badgeClass입니다: " + badgeClass);
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("챕터 제목은 필수입니다.");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("챕터 설명은 필수입니다.");
        }
        if (latitude < -90.0 || latitude > 90.0) {
            throw new IllegalArgumentException("위도는 -90.0 ~ 90.0 범위여야 합니다: " + latitude);
        }
        if (longitude < -180.0 || longitude > 180.0) {
            throw new IllegalArgumentException("경도는 -180.0 ~ 180.0 범위여야 합니다: " + longitude);
        }

        this.name = name.trim();
        this.badgeClass = badgeClass;
        this.title = title.trim();
        this.description = description.trim();
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // Check -> Commit: 규칙 위반 시 예외를 던져 기존 상태를 보존 (실패 원자성)
    public void addPhoto(PhotoEntry photo) {
        if (photo == null) {
            throw new IllegalArgumentException("추가할 사진 객체는 null일 수 없습니다.");
        }
        if (!photo.city().equals(this.name)) {
            throw new IllegalStateException(
                    "도시 불일치: '" + this.name + "' 갤러리에 '" + photo.city() + "' 사진을 추가할 수 없습니다."
            );
        }
        if (!photo.badgeClass().equals(this.badgeClass)) {
            throw new IllegalStateException(
                    "배지 클래스 불일치: 기대값=" + this.badgeClass + ", 입력값=" + photo.badgeClass()
            );
        }
        for (PhotoEntry existing : photos) {
            if (existing.file().equalsIgnoreCase(photo.file())) {
                throw new IllegalStateException("중복된 이미지 파일입니다: " + photo.file());
            }
        }
        photos.add(photo);
    }

    public String name() {
        return name;
    }

    public String badgeClass() {
        return badgeClass;
    }

    public String title() {
        return title;
    }

    public String description() {
        return description;
    }

    public String formattedCoordinate() {
        String latDir = latitude >= 0 ? "N" : "S";
        String lonDir = longitude >= 0 ? "E" : "W";
        return String.format(
                Locale.US,
                "%.4f° %s, %.4f° %s",
                Math.abs(latitude), latDir,
                Math.abs(longitude), lonDir
        );
    }

    public int photoCount() {
        return photos.size();
    }

    // Snapshot Out: 내부 리스트 참조를 직접 노출하지 않고 불변 복사본 반환
    public List<PhotoEntry> photos() {
        return List.copyOf(photos);
    }
}