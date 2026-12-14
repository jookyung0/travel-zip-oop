import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class InMemoryGalleryRepository implements GalleryRepository {
    private final Map<String, CityGallery> store = new LinkedHashMap<>();

    @Override
    public void save(CityGallery gallery) {
        if (gallery == null) {
            throw new IllegalArgumentException("저장할 CityGallery는 null일 수 없습니다.");
        }
        if (store.containsKey(gallery.name())) {
            throw new IllegalStateException("이미 등록된 도시입니다: " + gallery.name());
        }
        store.put(gallery.name(), gallery);
    }

    @Override
    public CityGallery findByName(String cityName) {
        if (cityName == null || cityName.isBlank()) {
            throw new IllegalArgumentException("조회할 도시 이름은 비어 있을 수 없습니다.");
        }
        CityGallery found = store.get(cityName.trim());
        if (found == null) {
            throw new IllegalArgumentException("등록되지 않은 도시입니다: " + cityName);
        }
        return found;
    }

    @Override
    public List<CityGallery> findAll() {
        return List.copyOf(store.values());
    }
}