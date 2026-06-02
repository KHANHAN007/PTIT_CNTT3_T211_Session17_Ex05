package com.ex05.controller;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @GetMapping("/profile/{username}")
    @PreAuthorize("#username == authentication.name or hasRole('ADMIN')")
    public String viewProfile(@PathVariable String username) {
        return "Thông tin hồ sơ của: " + username;
    }

    @PostMapping("/items/buy/{itemId}")
    @PreAuthorize("hasAnyRole('PLAYER', 'GAME_MODERATOR', 'ADMIN')")
    public String buyItem(@PathVariable Long itemId) {
        return "Đã mua vật phẩm: " + itemId;
    }

    @GetMapping("/admin/accounts")
    @Secured("ROLE_ADMIN")
    public String manageAccounts() {
        return "ADMIN đang quản lý tài khoản người dùng.";
    }

    @GetMapping("/admin/statistics")
    @Secured("ROLE_ADMIN")
    public String viewStatistics() {
        return "ADMIN đang xem thống kê hệ thống.";
    }
}