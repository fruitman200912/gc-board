package gc.board.article.api;

import gc.board.article.service.request.ArticleCreateRequest;
import gc.board.article.service.response.ArticleResponse;
import org.junit.jupiter.api.Test;
import org.springframework.web.client.RestClient;

public class ArticleApiTest {
    RestClient restClient = RestClient.create("http://localhost:9000");

    // 생성 테스트
    @Test
    void createTest() {
        ArticleResponse response = create(
                new ArticleCreateRequest("hi", "my content", 1L, 1L)
        );
    }

    ArticleResponse create(ArticleCreateRequest request) {
        return restClient.post()
                .uri("/v1/articles")
                .body(request)
                .retrieve()
                .body(ArticleResponse.class);
    }

    // 조회 테스트

    // 수정 테스트

    // 삭제 테스트

}
