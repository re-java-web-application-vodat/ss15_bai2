package com.ss15_01.repository;


import com.ss15_01.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    @Transactional
    @Modifying
    @Query("UPDATE Order o SET o.status = 'CANCELLED' WHERE o.id = :orderId")
    void cancelFraudulentOrder(@Param("orderId") Long orderId);
}

//Phần 1 - Phân tích logic
//
//Đoạn code hiện tại:
//
//@Query("UPDATE Order o SET o.status = 'CANCELLED' WHERE o.id = :orderId")
//void cancelFraudulentOrder(@Param("orderId") Long orderId);
//
//bị lỗi logic vì:
//
//@Query mặc định được Spring Data JPA hiểu là câu lệnh SELECT
//Nhưng đây lại là câu lệnh UPDATE (thay đổi dữ liệu)
//
//Do thiếu annotation:
//
//@Modifying
//
//nên Spring không thực thi update xuống database.
//
//Ngoài ra còn thiếu:
//
//@Transactional
//
//để đảm bảo transaction được commit xuống CSDL.