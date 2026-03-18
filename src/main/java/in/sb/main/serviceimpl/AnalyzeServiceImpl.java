package in.sb.main.serviceimpl;

import org.springframework.stereotype.Service;

import in.sb.main.Data.NewsService;
import in.sb.main.ai.AiService;
import in.sb.main.ratelimit.RateLimiter;
import in.sb.main.service.AnalyzeService;
import in.sb.main.session.SessionManager;
import in.sb.main.util.MarkdownGenerator;

@Service
public class AnalyzeServiceImpl implements AnalyzeService {

    @Override
    public String analyze(String sector, String sessionId) {

        // session
        SessionManager.track(sessionId);

        // rate limit
        RateLimiter.check(sessionId);

        // data collection
        String news = NewsService.getNews(sector);

        // AI analysis
        String analysis = AiService.analyze(news);

        // markdown
        return MarkdownGenerator.generate(sector, news, analysis);
    }
}