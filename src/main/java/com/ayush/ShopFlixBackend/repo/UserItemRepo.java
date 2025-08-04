package com.ayush.ShopFlixBackend.repo;

import com.ayush.ShopFlixBackend.entity.UserItems;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserItemRepo extends JpaRepository<UserItems, Long> {

    List<UserItems> findAllByUserIdAndCategory(Long userId, UserItems.Category category); // Fixed method name

    Optional<UserItems> findByUserIdAndItemId(Long userId, Long itemId);

    int countByUserIdAndCategory(Long userId, UserItems.Category category);

    int deleteByUserIdAndItemIdAndCategory(
            Long userId,
            Long itemId,
            UserItems.Category category
    );

}
