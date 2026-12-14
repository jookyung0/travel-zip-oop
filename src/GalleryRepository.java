import java.util.List;

public interface GalleryRepository {
    void save(CityGallery gallery);
    CityGallery findByName(String cityName);
    List<CityGallery> findAll();
}