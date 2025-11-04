package com.omniserve.commondblib.repository;

import com.omniserve.commondblib.entity.SupplyInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SupplyInfoRepository extends JpaRepository<SupplyInfo,String> {

    @Query(
            value = """
                    UPDATE supply_info
                    SET order_state = :nextState , check_out_time = :time 
                    WHERE
                        order_id = :orderId and order_state = :currState
                   RETURNING order_id;
                    """,
            nativeQuery = true
    )
    List<String> processOrder(String orderId, String currState, String nextState, LocalDateTime time);
}
