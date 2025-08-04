package com.ayush.ShopFlixBackend.services;

import com.ayush.ShopFlixBackend.repo.ProductsRepo;
import com.ayush.ShopFlixBackend.repo.UserItemRepo;
import com.ayush.ShopFlixBackend.repo.MovieRepo;
import com.ayush.ShopFlixBackend.entity.Movie;
import com.ayush.ShopFlixBackend.entity.Products;
import com.ayush.ShopFlixBackend.entity.UserItems;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserItemService {

    private final UserItemRepo userItemRepo;
    private final ProductsRepo productRepo;
    private final MovieRepo movieRepo;

    public UserItemService(UserItemRepo userItemRepo, ProductsRepo productRepo, MovieRepo movieRepo) {
        this.userItemRepo = userItemRepo;
        this.productRepo = productRepo;
        this.movieRepo = movieRepo;
    }

    public UserItems addUserItems(Long userId, Long itemId, UserItems.Category category) {
        UserItems items = new UserItems();
        items.setUserId(userId);
        items.setItemId(itemId);
        items.setCategory(category);
        return userItemRepo.save(items);
    }

    public List<UserItems> getAllUserProductByIdAndCategory(Long userId, UserItems.Category category) {
        return userItemRepo.findAllByUserIdAndCategory(userId, category);
    }


    // Fetch KitchenStorage items based on userId and category (CART)
    public List<Products> getAllProductById(Long userId, UserItems.Category category) {
        List<UserItems> userItems = userItemRepo.findAllByUserIdAndCategory(userId, category);

        List<Long> itemIds = userItems.stream()
                .map(UserItems::getItemId)
                .collect(Collectors.toList());

        if (itemIds.isEmpty()) {
            return List.of();
        }
        return productRepo.findAllById(itemIds);
    }

    // Fetch Movie items based on userId and category (WATCHLATER)
    public List<Movie> getAllMoviesById(Long userId, UserItems.Category category) {
        List<UserItems> userItems = userItemRepo.findAllByUserIdAndCategory(userId, category);

        List<Long> itemIds = userItems.stream()
                .map(UserItems::getItemId)
                .collect(Collectors.toList());

        if (itemIds.isEmpty()) {
            return List.of();
        }
        return movieRepo.findAllById(itemIds);
    }


    // delete user items from Cart
    @Transactional
    public boolean deleteUsersItems(Long userId, Long itemId) {
        return userItemRepo.findByUserIdAndItemId(userId, itemId)
                .map(row -> {
                    userItemRepo.delete(row);
                    return true;
                })
                .orElse(false);
    }


    @Transactional
    public boolean deleteUserItems(Long userId, Long itemId, String category) {
        // Convert the incoming string to the enum; will throw IllegalArgumentException if not a valid enum name
        UserItems.Category catEnum = UserItems.Category.valueOf(category.toUpperCase());

        int deletedCount = userItemRepo.deleteByUserIdAndItemIdAndCategory(userId, itemId, catEnum);
        return deletedCount > 0;
    }




    public int countItemsInCart(Long userId){
        return userItemRepo.countByUserIdAndCategory(userId,UserItems.Category.CART);
    }

    public int countIyemsInWatchlater(Long userId){
        return userItemRepo.countByUserIdAndCategory(userId, UserItems.Category.WATCHLATER);
    }
}
