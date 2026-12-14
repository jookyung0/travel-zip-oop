import java.util.List;

public class HtmlSummaryFormatter implements PortfolioFormatter {

    @Override
    public String format(List<CityGallery> galleries) {
        int totalPhotos = 0;
        for (CityGallery gallery : galleries) {
            totalPhotos += gallery.photoCount();
        }

        StringBuilder sb = new StringBuilder();
        sb.append("<!DOCTYPE html>\n<html lang=\"ko\">\n<head>\n");
        sb.append("  <meta charset=\"UTF-8\" />\n");
        sb.append("  <title>TRAVEL.ZIP — Archive Summary</title>\n");
        sb.append("  <style>body{font-family:sans-serif;max-width:840px;margin:40px auto;line-height:1.6;} section{margin-bottom:28px;border-bottom:1px solid #ddd;padding-bottom:16px;}</style>\n");
        sb.append("</head>\n<body>\n");
        sb.append("  <h1>TRAVEL.ZIP Archive Summary (")
          .append(galleries.size()).append(" Cities, ")
          .append(totalPhotos).append(" Photos)</h1>\n");

        for (CityGallery g : galleries) {
            sb.append("  <section class=\"city-summary\">\n");
            sb.append("    <h2>").append(escapeHtml(g.name()))
              .append(" (").append(g.photoCount()).append(")</h2>\n");
            sb.append("    <p><strong>").append(escapeHtml(g.title())).append("</strong> — ")
              .append(escapeHtml(g.formattedCoordinate())).append("</p>\n");
            sb.append("    <p>").append(escapeHtml(g.description())).append("</p>\n");
            sb.append("    <ul>\n");
            for (PhotoEntry p : g.photos()) {
                sb.append("      <li><strong>").append(escapeHtml(p.place()))
                  .append("</strong> (").append(escapeHtml(p.file())).append("): ")
                  .append(escapeHtml(p.note())).append("</li>\n");
            }
            sb.append("    </ul>\n");
            sb.append("  </section>\n");
        }

        sb.append("</body>\n</html>\n");
        return sb.toString();
    }

    private String escapeHtml(String text) {
        return text.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;")
                   .replace("\"", "&quot;");
    }
}