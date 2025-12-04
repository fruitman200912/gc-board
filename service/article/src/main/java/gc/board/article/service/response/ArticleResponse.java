package gc.board.article.service.response;

import gc.board.article.entity.Article;
import lombok.Getter;
import lombok.ToString;
import org.springframework.beans.BeanUtils;

import java.time.LocalDateTime;

@Getter
@ToString
public class ArticleResponse {
    private Long articleId;
    private String title;
    private String content;
    private Long boardId;
    private Long writerId;
    private LocalDateTime createdAt;
    private LocalDateTime modifiedAt;

    // 팩토리메서드(엔티티를 DTO로 변환하기 위함)
    public static ArticleResponse from(Article article) {
        ArticleResponse articleResponse = new ArticleResponse();
        BeanUtils.copyProperties(article, articleResponse);
        return articleResponse;
    }
}
