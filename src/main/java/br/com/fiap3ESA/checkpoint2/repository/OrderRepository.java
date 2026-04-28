package br.com.fiap3ESA.checkpoint2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.fiap3ESA.checkpoint2.model.OrderModel;

public interface OrderRepository extends JpaRepository<OrderModel, Long> {
}
