package com.app.javanotes.repository;

import com.app.javanotes.model.Theme;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ThemeRepository extends JpaRepository<Theme, Long> {

    Page<Theme> findByTopicId(Long topicId, Pageable pageable);

    Page<Theme> findByTopicIdAndTitleContainingIgnoreCase(
            Long topicId,
            String keyword,
            Pageable pageable
    );

}
