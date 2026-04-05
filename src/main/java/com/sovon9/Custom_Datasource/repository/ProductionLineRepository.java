package com.sovon9.Custom_Datasource.repository;

import com.sovon9.Custom_Datasource.entity.graphql.ProductionLine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductionLineRepository extends JpaRepository<ProductionLine, String> {
}
