package exo2;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderControllerTest {

    @Mock
    private OrderService orderService;

    @Mock
    private OrderDao orderDao;

    private OrderController orderController;

    @BeforeEach
    void setUp() {

        OrderService realService = new OrderService(orderDao);
        orderController = new OrderController(realService);
    }

    @Test
    void createOrder_devraitAppelerServiceEtDao() {
        Order order = new Order(1, "Laptop", 2);

        orderController.createOrder(order);

        verify(orderDao, times(1)).saveOrder(order);
    }

    @Test
    void createOrder_avecMockService_verifieAppel() {
        OrderController ctrl = new OrderController(orderService);
        Order order = new Order(2, "Phone", 1);

        ctrl.createOrder(order);

        verify(orderService, times(1)).createOrder(order);
    }
}