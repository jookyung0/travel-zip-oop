import java.util.Locale;
import java.util.Set;

public record PhotoEntry(
        String city,
        String badgeClass,
        String file,
        String place,
        String note
) {
    private static final Set<String> ALLOWED_EXTENSIONS = Set.of(".jpg", ".jpeg", ".png", ".webp");

    public PhotoEntry {
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("도시 이름은 비어 있을 수 없습니다.");
        }
        if (badgeClass == null || !badgeClass.matches("^[a-z][a-z0-9-]{0,19}$")) {
            throw new IllegalArgumentException("badgeClass 형식이 올바르지 않습니다: " + badgeClass);
        }
        if (file == null || file.isBlank() || !hasAllowedExtension(file)) {
            throw new IllegalArgumentException("지원하지 않는 이미지 파일 형식입니다: " + file);
        }
        if (place == null || place.isBlank()) {
            throw new IllegalArgumentException("장소 이름(place)은 비어 있을 수 없습니다.");
        }
        if (note == null || note.isBlank()) {
            throw new IllegalArgumentException("사진 설명(note)은 비어 있을 수 없습니다.");
        }
        city = city.trim();
        file = file.trim();
        place = place.trim();
        note = note.trim();
    }

    private static boolean hasAllowedExtension(String fileName) {
        String lower = fileName.trim().toLowerCase(Locale.ROOT);
        for (String ext : ALLOWED_EXTENSIONS) {
            if (lower.endsWith(ext)) {
                return true;
            }
        }
        return false;
    }
}