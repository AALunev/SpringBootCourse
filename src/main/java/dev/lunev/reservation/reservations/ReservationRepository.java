package dev.lunev.reservation.reservations;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;


public interface ReservationRepository extends JpaRepository<ReservationEntity, Long> {

//    @Query("select r from ReservationEntity r where r.status = :status") //JPQL
//    @Query(value = "select * from reservations r where r.status = :status", nativeQuery = true) // native SQL
//    List<ReservationEntity> findAllByStatusIs (ReservationStatus status);
//
//    @Query("select r from ReservationEntity r where r.roomId = :roomId") //JPQL
//    List<ReservationEntity> findAllByRoomId (@Param("roomId") Long roomId);
//
//    @Transactional
//    @Modifying
//    @Query("""
//            update ReservationEntity r
//            set r.userId = :userId,
//                r.roomId = :roomId,
//                r.startDate = :startDate,
//                r.endDate = :endDate,
//                r.status = :status
//            where r.id = :id
//            """) //JPQL
//    int updateAllFields(
//            @Param("id") Long id,
//            @Param("userId") Long userId,
//            @Param("roomId") Long roomId,
//            @Param("startDate")LocalDate startDate,
//            @Param("endDate") LocalDate endDate,
//            @Param("status") ReservationStatus status
//
//            );

    @Modifying
    @Query("""
            update ReservationEntity r 
            set r.status = :status
            where r.id = :id
            """)
    void setStatus(
            @Param("id") Long id,
            @Param("status") ReservationStatus reservationStatus
    );

    @Query("""
            SELECT r.id from ReservationEntity r
                WHERE r.roomId = :roomId
                and :startDate < r.endDate
                and r.startDate < :endDate
                and r.status = :status
            """)
    List<Long> findConflictReservationIds(
            @Param("roomId") Long roomId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            @Param("status") ReservationStatus status
    );

    @Query("""
            SELECT r from ReservationEntity r
                WHERE (:roomId IS NULL OR r.roomId = :roomId)
                and (:userId IS NULL OR r.userId = :userId)
            """)
    List<ReservationEntity> searchAllByFilter(
            @Param("roomId") Long roomId,
            @Param("userId") Long userId,
            Pageable pageable
    );

}
