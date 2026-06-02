package com.ex05.controller;

import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/games")
public class GameController {

    @GetMapping
    public String getAllGames() {
        return "Danh sách game công khai.";
    }

    @PostMapping("/{gameId}/play")
    @PreAuthorize("hasAnyRole('PLAYER', 'GAME_MODERATOR', 'ADMIN')")
    public String playGame(@PathVariable Long gameId) {
        return "Người dùng đang chơi game: " + gameId;
    }

    @PutMapping("/{gameId}")
    @Secured({"ROLE_GAME_MODERATOR", "ROLE_ADMIN"})
    public String updateGame(@PathVariable Long gameId) {
        return "Game " + gameId + " đã được cập nhật.";
    }

    @DeleteMapping("/{gameId}")
    @Secured({"ROLE_GAME_MODERATOR", "ROLE_ADMIN"})
    public String deleteGame(@PathVariable Long gameId) {
        return "Game " + gameId + " đã được xóa.";
    }

    @PostMapping("/{gameId}/comments")
    @PreAuthorize("hasAnyRole('PLAYER', 'GAME_MODERATOR', 'ADMIN')")
    public String commentGame(@PathVariable Long gameId) {
        return "Đã gửi bình luận cho game: " + gameId;
    }

    @DeleteMapping("/comments/{commentId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('GAME_MODERATOR') or @commentService.isOwner(#commentId, authentication.name)")
    public String deleteComment(@PathVariable Long commentId) {
        return "Bình luận " + commentId + " đã được xóa.";
    }
}