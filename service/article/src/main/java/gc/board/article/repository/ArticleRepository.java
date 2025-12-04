package gc.board.article.repository;

import gc.board.article.entity.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {
    // 기본적인 생성, 수정, 삭제, 조회 메서드를 jpa가 알아서 만들어준다. 덤으로 SQL까지.. 쩐다..
}
