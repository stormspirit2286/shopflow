package com.shopflow.shopflowbackend.repository;

import com.shopflow.shopflowbackend.entity.Category;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CategoryRepository extends JpaRepository<Category, UUID>, JpaSpecificationExecutor<Category> {

    boolean existsByName(String name);

    boolean existsBySlug(String slug);

    List<Category> findAllByParentIsNull(Pageable pageable);

    List<Category> findAllByParentIsNull();
}
