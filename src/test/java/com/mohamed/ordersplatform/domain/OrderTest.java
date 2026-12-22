package com.mohamed.ordersplatform.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class OrderTest {

    @Test
    void addItemLinksItemToOrderAndRecalculatesTotal() {
        Customer customer = Customer.builder()
                .name("Mohamed")
                .email("mohamed@example.com")
                .build();

        Product keyboard = Product.builder()
                .name("Keyboard")
                .price(new BigDecimal("49.99"))
                .stock(10)
                .build();

        Product mouse = Product.builder()
                .name("Mouse")
                .price(new BigDecimal("24.50"))
                .stock(20)
                .build();

        Order order = Order.builder()
                .customer(customer)
                .build();

        OrderItem keyboardItem = OrderItem.builder()
                .product(keyboard)
                .quantity(2)
                .unitPrice(keyboard.getPrice())
                .build();

        OrderItem mouseItem = OrderItem.builder()
                .product(mouse)
                .quantity(1)
                .unitPrice(mouse.getPrice())
                .build();

        order.addItem(keyboardItem);
        order.addItem(mouseItem);

        assertThat(order.getItems()).containsExactly(keyboardItem, mouseItem);
        assertThat(keyboardItem.getOrder()).isSameAs(order);
        assertThat(mouseItem.getOrder()).isSameAs(order);
        assertThat(order.getTotalAmount())
                .isEqualByComparingTo(new BigDecimal("124.48"));
    }

    @Test
    void builderAppliesDefaultValues() {
        Order order = Order.builder().build();
        Product product = Product.builder().build();
        Customer customer = Customer.builder().build();

        assertThat(order.getStatus()).isEqualTo(OrderStatus.PENDING);
        assertThat(order.getTotalAmount()).isEqualByComparingTo(BigDecimal.ZERO);
        assertThat(order.getItems()).isEmpty();
        assertThat(order.getCreatedAt()).isNotNull();
        assertThat(product.getActive()).isTrue();
        assertThat(customer.getCreatedAt()).isNotNull();
    }
}