package com.api_food.Algaworks_Food.api.controller;

import com.api_food.Algaworks_Food.api.dto.output.DailySalesOutput;
import com.api_food.Algaworks_Food.domain.filter.DailySalesFilter;
import com.api_food.Algaworks_Food.domain.service.SaleReportService;
import com.api_food.Algaworks_Food.infra.service.query.SalesQueryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Tag(name = "Statistics", description = "Manage statistics")
@RestController
@RequestMapping("/statistics")
@RequiredArgsConstructor
public class StatisticsController {
    private final SalesQueryService salesQueryService;
    private final SaleReportService saleReportService;

    @Operation(summary = "Daily sales (JSON)")
    @GetMapping(path = "/daily-sales", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<DailySalesOutput>>searchDailySales(@ParameterObject DailySalesFilter filter,
                                                   @RequestParam (required = false, defaultValue = "+00:00")
                                                   String timeZone){
        List<DailySalesOutput> sales = salesQueryService.searchDailySales(filter, timeZone);

        return ResponseEntity.ok()
                .cacheControl(CacheControl.maxAge(5, TimeUnit.MINUTES).cachePrivate())
                .body(sales);
    }

    @Operation(summary = "Daily sales report (PDF)")
    @GetMapping(path = "/daily-sales", produces = MediaType.APPLICATION_PDF_VALUE)
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<byte[]> searchDailySalesPdf(@ParameterObject DailySalesFilter filter,
                                              @RequestParam (required = false, defaultValue = "+00:00")
                                                   String timeZone){

        byte[] bytesPdf = saleReportService.generateDailySalesReport(filter, timeZone);

        var headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=daily-sales.pdf");
        return ResponseEntity.ok().contentType(MediaType.APPLICATION_PDF)
                .headers(headers)
                .body(bytesPdf);
    }

}
