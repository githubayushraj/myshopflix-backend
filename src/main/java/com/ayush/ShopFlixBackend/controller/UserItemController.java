package com.ayush.ShopFlixBackend.controller;

import com.ayush.ShopFlixBackend.entity.Movie;
import com.ayush.ShopFlixBackend.entity.Products;
import com.ayush.ShopFlixBackend.entity.UserItems;
import com.ayush.ShopFlixBackend.services.UserItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user_items")
public class UserItemController {

    private final UserItemService userItemService;

    public UserItemController(UserItemService userItemService) {
        this.userItemService = userItemService;
    }

    @PostMapping("/add")
    public String addItem(@RequestParam Long userId,
                          @RequestParam Long itemId,
                          @RequestParam UserItems.Category category) {
        userItemService.addUserItems(userId, itemId, category);
        return "Item added successfully!";
    }

    @GetMapping("/cart/{userId}")
    public List<Products> getAllUserItemsById(@PathVariable Long userId,
                                                    @RequestParam UserItems.Category category) {
        return userItemService.getAllProductById(userId, category);
    }

    @GetMapping("/cart/items/{userId}")
    public ResponseEntity<Integer> getAllItemsOfUserInCart(@PathVariable Long userId){
        int count = userItemService.countItemsInCart(userId);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/watchlater/items/{userId}")
    public ResponseEntity<Integer> getAllItemsOfUsersInWatchLater(@PathVariable Long userId){
        int count = userItemService.countIyemsInWatchlater(userId);
        return ResponseEntity.ok(count);
    }


    @GetMapping("/watchlater/{userId}")
    public List<Movie> getAllUserMoviesById(@PathVariable Long userId,
                                            @RequestParam UserItems.Category category) {
        return userItemService.getAllMoviesById(userId, category);
    }

    @DeleteMapping("/items_id/cart/{userId}")
    public String deleteUserItems(
            @PathVariable Long userId,
            @RequestParam("item_id") Long itemId) {

        boolean deleted = userItemService.deleteUsersItems(userId, itemId);
        return deleted
                ? "Item deleted successfully."
                : "Item not found or does not belong to user.";
    }

    @DeleteMapping("/items_id/{userId}")
    public ResponseEntity<?> deleteWatchLaterItem(
            @PathVariable("userId")   Long userId,
            @RequestParam("items_id") Long itemId,
            @RequestParam("category") String category
    ) {
        boolean wasDeleted = userItemService.deleteUserItems(userId, itemId, category);

        if (wasDeleted) {
            // Return 200 OK with a simple message
            return ResponseEntity.ok("Deleted all matching watch-later rows");
        } else {
            // If nothing was deleted, return 404 Not Found
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No watch-later entry found for userId="
                            + userId + ", items_id=" + itemId
                            + ", category=" + category);
        }
    }



}
