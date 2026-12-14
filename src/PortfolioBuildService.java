import java.util.List;

public class PortfolioBuildService {
    // Association: 서비스 수명 동안 저장소를 필드로 보유 (생성자 주입)
    private final GalleryRepository repository;

    public PortfolioBuildService(GalleryRepository repository) {
        if (repository == null) {
            throw new IllegalArgumentException("GalleryRepository는 null일 수 없습니다.");
        }
        this.repository = repository;
    }

    public void registerCity(CityGallery gallery) {
        repository.save(gallery);
    }

    public void addPhotoToCity(String cityName, PhotoEntry photo) {
        CityGallery gallery = repository.findByName(cityName);
        gallery.addPhoto(photo);
    }

    public int totalPhotoCount() {
        int total = 0;
        for (CityGallery gallery : repository.findAll()) {
            total += gallery.photoCount();
        }
        return total;
    }

    // Dependency: 출력 형식(PortfolioFormatter)은 호출 시점 매개변수로 받아 유연하게 교체
    public String build(PortfolioFormatter formatter) {
        if (formatter == null) {
            throw new IllegalArgumentException("PortfolioFormatter는 null일 수 없습니다.");
        }
        List<CityGallery> galleries = repository.findAll();
        return formatter.format(galleries);
    }
}