package ua.opnu.labwork4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.opnu.labwork4.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}