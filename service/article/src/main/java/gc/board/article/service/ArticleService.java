package gc.board.article.service;

import gc.board.article.entity.Article;
import gc.board.article.repository.ArticleRepository;
import gc.board.article.service.request.ArticleCreateRequest;
import gc.board.article.service.request.ArticleUpdateRequest;
import gc.board.article.service.response.ArticleResponse;
import gc.board.common.snowflake.Snowflake;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor()
public class ArticleService {
    private final Snowflake snowflake = new Snowflake();

    // 스프링이 컨테이너에 있는 레포지토리(빈)를 가져와서 주입시켜줌.
    private final ArticleRepository articleRepository;

    // 생성 비즈니스 로직
    @Transactional
    public ArticleResponse create(ArticleCreateRequest request) {
        Article article = articleRepository.save(Article.create(
                snowflake.nextId(), request.getTitle(), request.getContent(), request.getBoardId(), request.getWriterId()
        ));
        return ArticleResponse.from(article);
    }

    // 수정 비즈니스 로직
    @Transactional
    public ArticleResponse update(Long articleId, ArticleUpdateRequest request) {
        Article article = articleRepository.findById(articleId).orElseThrow();
        article.update(request.getTitle(), request.getContent());
        return ArticleResponse.from(article);
    }

    // 조회 비즈니스 로직
    public ArticleResponse read(Long articleId) {
        Article article = articleRepository.findById(articleId).orElseThrow();
        return ArticleResponse.from(article);
    }

    // 삭제 비즈니스 로직
    @Transactional
    public ArticleResponse delete(Long articleId) {
        articleRepository.deleteById(articleId);
        return null;
    }

}
