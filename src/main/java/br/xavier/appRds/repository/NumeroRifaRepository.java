package br.xavier.appRds.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.xavier.appRds.model.NumeroRifa;

@Repository
public interface NumeroRifaRepository extends JpaRepository<NumeroRifa, Integer> {
}