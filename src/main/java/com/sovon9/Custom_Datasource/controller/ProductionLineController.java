package com.sovon9.Custom_Datasource.controller;

import com.sovon9.Custom_Datasource.entity.graphql.ProductionLine;
import com.sovon9.Custom_Datasource.repository.ProductionLineRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductionLineController {

    private ProductionLineRepository productionLineRepository;

    public ProductionLineController(ProductionLineRepository productionLineRepository) {
        this.productionLineRepository = productionLineRepository;
    }

    @GetMapping("/production-lines")
    public List<ProductionLine> getAllProductionLines() {
        return productionLineRepository.findAll();
    }

}
