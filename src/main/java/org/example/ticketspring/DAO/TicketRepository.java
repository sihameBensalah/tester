package org.example.ticketspring.DAO;


import org.example.ticketspring.Entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findAllByCreatedBy_Id(Long userId);
}
