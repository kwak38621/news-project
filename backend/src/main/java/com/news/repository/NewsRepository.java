package com.news.repository;

import com.news.domain.Category;
import com.news.domain.News;
import com.news.domain.Region;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface NewsRepository extends JpaRepository<News, Long> {

    boolean existsByUrl(String url);

    List<News> findTop5ByOrderByViewCountDesc();

    Page<News> findByCategory(Category category, Pageable pageable);

    Page<News> findByRegion(Region region, Pageable pageable);

    Page<News> findByCategoryAndRegion(Category category, Region region, Pageable pageable);

    @Query("SELECT n FROM News n WHERE " +
           "(:category IS NULL OR n.category = :category) AND " +
           "(:region IS NULL OR n.region = :region) AND " +
           "(:keyword IS NULL OR n.title LIKE %:keyword% OR n.content LIKE %:keyword%)")
    Page<News> search(@Param("category") Category category,
                      @Param("region") Region region,
                      @Param("keyword") String keyword,
                      Pageable pageable);
}
