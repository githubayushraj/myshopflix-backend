package com.ayush.ShopFlixBackend.controller;

import com.ayush.ShopFlixBackend.repo.OrderRepo;
import com.ayush.ShopFlixBackend.repo.MovieRepo;
import com.ayush.ShopFlixBackend.dto.OrderRequestDTO;
import com.ayush.ShopFlixBackend.dto.OrderResponseDTO;
import com.ayush.ShopFlixBackend.entity.Movie;
import com.ayush.ShopFlixBackend.entity.Order;
import com.ayush.ShopFlixBackend.entity.OrderStatus;
import com.ayush.ShopFlixBackend.entity.Products;
import com.ayush.ShopFlixBackend.services.OrderService;
import com.ayush.ShopFlixBackend.services.ProductsServices;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(
        origins = {
                "http://localhost:5173",
                "https://myshopflix.in",
                "https://www.myshopflix.in"
        },
        allowCredentials = "true"
)
public class OrderController {

    private final OrderService orderService;
    private final OrderRepo orderRepo;
    private final MovieRepo movieRepo;
    private final ProductsServices productsServices;

    @Autowired
    public OrderController(OrderService orderService, OrderRepo orderRepo, MovieRepo movieRepo, ProductsServices productsServices) {
        this.orderService = orderService;
        this.orderRepo = orderRepo;
        this.movieRepo = movieRepo;
        this.productsServices = productsServices;
    }

    @PostMapping
    public ResponseEntity<Order> placeOrder(@Valid @RequestBody OrderRequestDTO orderRequestDTO) {
        Order created = orderService.placeOrder(orderRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OrderResponseDTO>> getOrdersByUserId(@PathVariable Long userId) {
        List<Order> orders = orderRepo.findByUser_Id(userId);
        List<OrderResponseDTO> response = orders.stream().map(OrderResponseDTO::new).toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/count/{userId}")
    public ResponseEntity<Integer> totalOrdersOfUser(@PathVariable Long userId) {
        int total = orderService.tolatUsersOrder(userId);
        return ResponseEntity.ok(total);
    }

    @GetMapping("/product/image/{productId}")
    public ResponseEntity<String> getImageOfProduct(@PathVariable Long productId) {
        Optional<String> image = orderService.getImageOfProduct(productId);
        return image.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/count")
    public ResponseEntity<Integer> totalOrder() {
        long count = orderRepo.count();
        return ResponseEntity.ok((int) count);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponseDTO> getOrder(@PathVariable Long id) {
        OrderResponseDTO dto = orderService.getOrderById(id);  // EntityNotFoundException will be handled globally
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/products/{productId}")
    public ResponseEntity<Products> detailOfProduct(@PathVariable Long productId) {
        Optional<Products> product = orderService.ProductDetail(productId);
        return product.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/movies/{movieId}")
    public ResponseEntity<Movie> movieDetail(@PathVariable Long movieId) {
        Optional<Movie> movie = orderService.getMovieDetail(movieId);
        return movie.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/status/{orderId}")
    public ResponseEntity<?> updateStatus(@PathVariable Long orderId, @RequestBody Map<String, String> body) {
        String newStatus = body.get("status");
        orderService.updateStatus(orderId, OrderStatus.valueOf(newStatus)); // IllegalArgumentException handled globally
        return ResponseEntity.ok().build();
    }

    @PostMapping("/cancel/{orderId}")
    public ResponseEntity<?> cancelOrder(@PathVariable Long orderId) {
        Optional<Order> optionalOrder = orderRepo.findById(orderId);
        if (optionalOrder.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Order not found");
        }

        Order order = optionalOrder.get();

        // Prevent cancel if already delivered or cancelled
        if (order.getStatus().equals("DELIVERED") || order.getStatus().equals("CANCELLED")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Cannot cancel this order");
        }

        order.setStatus(OrderStatus.valueOf("CANCELLED"));
        orderRepo.save(order);

        return ResponseEntity.ok("Order cancelled successfully");
    }


}
