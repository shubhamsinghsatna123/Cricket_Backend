package com.example.demo.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.entity.UserData;
@Repository
public interface UserRepo extends JpaRepository<UserData, String> {

	Optional<UserData> findByEmailIgnoreCase(String username);

	Optional<UserData> findByMobile(long mobile);

	@Query(value = "SELECT * FROM SHUBHAM_CUSTOMER WHERE role = 'CAPTAIN'", nativeQuery = true)
	List<UserData> findAllByRole_Captain();

	@Modifying
    @Transactional
    @Query(value = "DELETE FROM SHUBHAM_CUSTOMER u WHERE u.mobile = :mobile", nativeQuery = true)
    int deleteByMobile(@Param("mobile") Long mobile);



}
