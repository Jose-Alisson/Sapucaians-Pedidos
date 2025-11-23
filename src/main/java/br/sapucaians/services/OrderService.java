package br.sapucaians.services;


import br.sapucaians.dto.OrderDetailDTO;
import br.sapucaians.enums.OrderStatus;
import br.sapucaians.exception.causable.ErrDataTransfer;
import br.sapucaians.model.Amount;
import br.sapucaians.model.Attributes;
import br.sapucaians.model.Order;
import br.sapucaians.model.Payment;
import br.sapucaians.repository.AmountRepository;
import br.sapucaians.repository.OrderRepository;
import br.sapucaians.repository.ProductRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.TimeZone;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private AmountRepository amountRepository;

    @Autowired
    private AccountService accountService;

    private final ModelMapper mapper = new ModelMapper();

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Autowired
    private SimpMessagingTemplate messagingTemplate;


    public OrderDetailDTO create(Order o) {
        o.setStatus(OrderStatus.CREATED);
        o.setDateCreation(OffsetDateTime.now(TimeZone.getTimeZone("America/Sao_Paulo").toZoneId()));

        Payment pay_ = o.getPayment();

        Payment payment = Payment.builder()
                .method(pay_.getMethod())
                .build();


        Order o_ = repository.save(o);

        messagingTemplate.convertAndSend("/topic/orders/add", o_);

        return mapper.map(o_, OrderDetailDTO.class);
    }

    public OrderDetailDTO update(Long id, Order order) {
        Optional<Order> pedidoOptional = repository.findById(id);

        if (pedidoOptional.isEmpty()) {
            throw new ErrDataTransfer("Pedido de ID: %d não encontrado!".formatted(id), HttpStatus.NOT_FOUND);
        }

        Order pedidoOriginal = pedidoOptional.get();

        Order pedidoAtualizado = Order.builder()
                .id(pedidoOriginal.getId())
                .dateCreation(pedidoOriginal.getDateCreation())
                .profile(order.getProfile())
                .amounts(order.getAmounts())
                .payment(order.getPayment())
                .address(order.getAddress())
                .status(Optional.ofNullable(order.getStatus()).orElse(pedidoOriginal.getStatus()))
                .build();

        Order pedidoSalvo = repository.save(pedidoAtualizado);
        messagingTemplate.convertAndSend("/topic/orders/add", pedidoSalvo);

        return mapper.map(pedidoSalvo, OrderDetailDTO.class);
    }

    private double getAmountValue(Amount amount){
        return  (amount.getProduct().getPrice() + amount.getAtributes().stream().mapToDouble(Attributes::getPrice).sum()) * amount.getQuantity();
    }

    public void delete(Long id) {
        Optional<Order> pedido_ = repository.findById(id);

        if (pedido_.isPresent()) {
            repository.deleteById(id);
            return;
        }

        throw new ErrDataTransfer("Pedido de ID: %d não encontrado!".formatted(id), HttpStatus.NOT_FOUND);
    }


    public OrderDetailDTO get(Long id) {
        Optional<Order> pedido_ = repository.findById(id);

        if (pedido_.isPresent()) {
            return mapper.map(pedido_.get(), OrderDetailDTO.class);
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
        return repository.findAllById(ids).stream().map(o -> mapper.map(o, OrderDetailDTO.class));
    }
}
