package br.sapucaians.services;


import br.sapucaians.dto.OrderDetailDTO;
import br.sapucaians.enums.OrderStatus;
import br.sapucaians.exception.causable.ErrDataTransfer;
import br.sapucaians.model.Order;
import br.sapucaians.repository.AmountRepository;
import br.sapucaians.repository.OrderRepository;
import br.sapucaians.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.TimeZone;

@Service
public class OrderService{

    @Autowired
    private OrderRepository repository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private AmountRepository amountRepository;

    private final ModelMapper mapper = new ModelMapper();

    @Autowired
    private SimpMessagingTemplate messagingTemplate;


    public Order create(Order o) {
        o.setStatus(OrderStatus.CREATED);
        o.setDateCreation(LocalDateTime.now(TimeZone.getTimeZone("America/Sao_Paulo").toZoneId()));

        Order o_ = repository.save(o);

        messagingTemplate.convertAndSend("/topic/order/add", o_);
        return o_;
    }

    public Order update(Long id, Order order) {
        Optional<Order> pedido_ = repository.findById(id);

        if (pedido_.isPresent()) {
            Order pedido = Order.builder()
                    .id(pedido_.get().getId())
                    .dateCreation(pedido_.get().getDateCreation())
                    .profile(order.getProfile())
                    .amounts(order.getAmounts())
                    .payment(order.getPayment())
                    .address(order.getAddress())
                    .status(Optional.ofNullable(order.getStatus()).orElse(pedido_.get().getStatus())).build();

            var o_ = repository.save(pedido);

            System.out.println(o_);

            messagingTemplate.convertAndSend("/topic/order/add", o_);

            return o_;
        }

        throw new ErrDataTransfer("Pedido de ID: %d não encontrado!".formatted(id), HttpStatus.NOT_FOUND);
    }


    public void delete(Long id) {
        Optional<Order> pedido_ = repository.findById(id);

        if (pedido_.isPresent()) {
            repository.deleteById(id);
            return;
        }

        throw new ErrDataTransfer("Pedido de ID: %d não encontrado!".formatted(id), HttpStatus.NOT_FOUND);
    }


    public Order get(Long id) {
        Optional<Order> pedido_ = repository.findById(id);

        if (pedido_.isPresent()) {
            return pedido_.get();
        }

        throw new ErrDataTransfer("Pedido de ID: %d não encontrado!".formatted(id), HttpStatus.NOT_FOUND);
    }


    public List<OrderDetailDTO> getAll() {
        List<Order> pedidos_ = repository.findAll();

        if (pedidos_.isEmpty()) {
            throw new ErrDataTransfer("Lista de pedidos vazia", HttpStatus.NO_CONTENT);
        }
        return pedidos_.stream().map(o -> mapper.map(o, OrderDetailDTO.class)).toList();
    }

    public List<Date> getDates() {
        return repository.getDates();
    }

    @Transactional
    public List<OrderDetailDTO> getAllByDate(String date) {
        return repository.getAllByDate(date).stream().map(o -> mapper.map(o, OrderDetailDTO.class)).toList();
    }

    public Object getAllByIdIn(List<Long> ids) {
        return repository.findAllById(ids);
    }
}
