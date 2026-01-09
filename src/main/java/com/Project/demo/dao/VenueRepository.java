package com.Project.demo.dao;

import com.Project.demo.Entities.VenueEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VenueRepository extends JpaRepository<VenueEntity, Long> {

    List<VenueEntity> findBySportId(Long sportId);
}

