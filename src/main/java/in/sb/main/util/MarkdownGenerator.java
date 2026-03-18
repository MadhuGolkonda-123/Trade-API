package in.sb.main.util;



public class MarkdownGenerator {

    public static String generate(String sector,
                                  String news,
                                  String analysis) {

        StringBuilder sb = new StringBuilder();

        sb.append("# Sector: ").append(sector).append("\n\n");

        sb.append("## News\n");
        sb.append(news).append("\n\n");

        sb.append("## Analysis\n");
        sb.append(analysis).append("\n\n");

        sb.append("## Opportunities\n");
        sb.append("- Investment chance\n");
        sb.append("- Market growth\n");

        return sb.toString();
    }
}
