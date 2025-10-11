package com.ihis.repository;

import java.security.cert.PKIXRevocationChecker.Option;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ihis.models.Caseworker;



@Repository
public interface CaseworkerRepository extends JpaRepository<Caseworker, Integer>
{
	Optional<Caseworker> findByEmail(String email);
	Optional <Caseworker> findByPassword (String password);

}
