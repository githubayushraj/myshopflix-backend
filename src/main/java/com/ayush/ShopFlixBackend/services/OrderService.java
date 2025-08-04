package com.ayush.ShopFlixBackend.services;

import com.ayush.ShopFlixBackend.repo.*;
import com.ayush.ShopFlixBackend.dto.OrderItemDTO;
import com.ayush.ShopFlixBackend.dto.OrderRequestDTO;
import com.ayush.ShopFlixBackend.dto.OrderResponseDTO;
import com.ayush.ShopFlixBackend.entity.*;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepo   orderRepository;
    private final usersRepo   usersRepository;
    private final AddressRepo addressRepository;
    private final ProductsRepo productRepository;
    private final MovieRepo movieReposistory;

    @Autowired
    public OrderService(OrderRepo orderRepository,
                        usersRepo usersRepository,
                        AddressRepo addressRepository,
                        ProductsRepo productRepository, MovieRepo movieReposistory) {
        this.orderRepository   = orderRepository;
        this.usersRepository   = usersRepository;
        this.addressRepository = addressRepository;
        this.productRepository = productRepository;
        this.movieReposistory = movieReposistory;
    }

    @Transactional
    public Order placeOrder(OrderRequestDTO dto) {
        // -------- look up user & address (now using the repository) --------
        Users user = usersRepository.findById(dto.getUserId())
                .orElseThrow(() -> {
                    return new IllegalArgumentException(
                            "Invalid user ID: " + dto.getUserId());
                });

        Address address = addressRepository.findById(dto.getAddressId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Invalid address ID: " + dto.getAddressId()));

        // -------- build and save the order --------
        Order order = new Order();
        order.setUser(user);
        order.setShippingAddress(address);
        order.setOrderDate(LocalDateTime.now());
        order.setDeliveryDate(LocalDateTime.now().plusDays(5));
        order.setStatus(OrderStatus.SHIPPED);  // or add PLACED to your enum
        order.setPaymentMethod(
                PaymentMethod.valueOf(dto.getPaymentMethod().toUpperCase())
        );
        order.setPaymentStatus(PaymentStatus.COMPLETED);

        BigDecimal totalAmount = BigDecimal.ZERO;
        for (OrderItemDTO itemDto : dto.getItems()) {
            Products product = productRepository.findById(itemDto.getProductId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Invalid product ID: " + itemDto.getProductId()));

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(itemDto.getQuantity());
            orderItem.setUnitPrice(itemDto.getUnitPrice());
            BigDecimal subtotal = itemDto.getUnitPrice()
                    .multiply(BigDecimal.valueOf(itemDto.getQuantity()));
            orderItem.setSubtotal(subtotal);

            order.getItems().add(orderItem);
            totalAmount = totalAmount.add(subtotal);
        }
        order.setTotalAmount(totalAmount);

        return orderRepository.save(order);
    }


    public Optional<Order> findById(Long userId){
        Optional<Order> list = orderRepository.findById(userId);
        return list;
    }


    public int tolatUsersOrder(Long userId){
        long count  = orderRepository.countByUser_Id(userId);
        return (int) count;
    }

    // for admin
    public int totalOrder(){
        long count = orderRepository.count();
        return (int)count;
    }

    //for admin
    public OrderResponseDTO getOrderById(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new EntityNotFoundException("Order not found: " + orderId));
        return new OrderResponseDTO(order);
    }

    public Optional<Products> ProductDetail(Long Id){
        return productRepository.findById(Id);
    }

    public Optional<Movie> getMovieDetail(Long id){
        return movieReposistory.findById(id);
    }

    public Optional<String> getImageOfProduct(Long productId) {
        return productRepository
                .findById(productId)
                .map(Products::getImage);
    }


    @Transactional
    public void updateStatus(Long orderId, OrderStatus status) {
        Order o = orderRepository.findById(orderId)
                .orElseThrow(() -> new EntityNotFoundException("Order not found"));
        o.setStatus(status);
        // JPA will auto‑flush on transaction commit
    }

    public boolean cancelOrderIfAllowed(Long orderId) {
        Optional<Order> optionalOrder = orderRepository.findById(orderId);
        if (optionalOrder.isEmpty()) {
            return false;
        }

        Order order = optionalOrder.get();

        // Cannot cancel if already cancelled or delivered
        if (order.getStatus() == OrderStatus.CANCELLED || order.getStatus() == OrderStatus.DELIVERED) {
            return false;
        }

        // If deliveryDate is in the past, do not allow cancel
        if (order.getDeliveryDate() != null && order.getDeliveryDate().isBefore(LocalDate.now().atStartOfDay())) {
            return false;
        }

        // Proceed with cancellation
        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);
        return true;
    }

}
