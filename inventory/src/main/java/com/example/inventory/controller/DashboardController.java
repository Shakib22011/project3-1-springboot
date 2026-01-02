//package com.example.inventory.controller;
//
//import com.example.inventory.service.DashboardService;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.HashMap;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/api/dashboard")
//public class DashboardController {
//
//    private final DashboardService dashboardService;
//
//    public DashboardController(DashboardService dashboardService) {
//        this.dashboardService = dashboardService;
//    }
//
//    @GetMapping("/overview")
//    public ResponseEntity<Map<String, Object>> getDashboardOverview() {
//        Map<String, Object> response = new HashMap<>();
//        response.put("totalProducts", dashboardService.getTotalProductCount());
//        response.put("totalStock", dashboardService.getTotalStockQuantity());
//        response.put("lowStockProducts", dashboardService.getLowStockProductCount(5)); // threshold = 5
//        return ResponseEntity.ok(response);
//    }
//}
package com.example.inventory.controller;

import com.example.inventory.service.DashboardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/overview")
    public ResponseEntity<Map<String, Object>> getDashboardOverview() {
        Map<String, Object> response = new HashMap<>();
        response.put("totalProducts", dashboardService.getTotalProductCount());
        response.put("totalStock", dashboardService.getTotalStockQuantity());
        response.put("lowStockProducts", dashboardService.getLowStockProductCount(5));
        return ResponseEntity.ok(response);
    }
}
