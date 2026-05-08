package sn.edu.isepat.dbe.tic.p6.gestion_pharmacie.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.isepat.dbe.tic.p6.gestion_pharmacie.entities.Pharmacie;

public interface PharmacieRepository  extends JpaRepository <Pharmacie , Integer>  {


      boolean existsByNomAndlocalite(String nom, String localite);

}
