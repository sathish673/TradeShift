package com.tradeshift.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tradeshift.backend.model.Asset;

public interface AssetRepository extends JpaRepository<Asset, Long> {
}