package com.example.study.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List; // List 추가

/**
 * 공지사항 게시글 데이터를 관리하는 엔티티 클래스.
 * 제목, 내용, 작성자, 조회수 등 게시글의 기본 정보를 저장합니다.
 */
@Entity
@Table(name = "notice")
@Getter
@Setter
@NoArgsConstructor
public class Notice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "작성자를 입력하세요.")
    @Size(max = 100, message = "작성자는 100자 이하여야 합니다.")
    @Column(nullable = false, length = 100)
    private String author;


    @Column(name = "author_id")
    private Long authorId;

    @NotBlank(message = "제목을 입력하세요.")
    @Size(max = 200, message = "제목은 200자 이하여야 합니다.")
    @Column(nullable = false, length = 200)
    private String title;

    @NotBlank(message = "내용을 입력하세요.")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    @Column(name = "view_count", nullable = false)
    private long viewCount;

    // --- NoticeImage와의 연관 관계 추가 ---
    @OneToMany(mappedBy = "notice", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<NoticeImage> images = new ArrayList<>();
    // ------------------------------------

    // --- NoticeLike와의 연관 관계 추가 ---
    @OneToMany(mappedBy = "notice", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<NoticeLike> likes = new ArrayList<>();
    // ------------------------------------

    public Notice(String author, String title, String content) {
        this.author = author;
        this.title = title;
        this.content = content;
    }

    @PrePersist
    public void prePersist() {
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
    }

    public void update(String author, String title, String content) {
        this.author = author;
        this.title = title;
        this.content = content;
    }

    public void increaseViewCount() {
        this.viewCount++;
    }

    public String getViewCountText() {
        if (viewCount >= 1000) {
            return String.format("%.1fk", viewCount / 1000.0);
        }
        return String.valueOf(viewCount);
    }

    // --- NoticeImage 편의 메서드 ---
    public void addImage(NoticeImage image) {
        this.images.add(image);
        if (image.getNotice() != this) { // 무한 루프 방지
            image.setNotice(this);
        }
    }

    public void removeImage(NoticeImage image) {

        this.images.remove(image);
        if (image.getNotice() == this) { // 무한 루프 방지
            image.setNotice(null);
        }
    }
    // -------------------------------------------------

    // --- NoticeLike 편의 메서드 ---
    public void addLike(NoticeLike noticeLike) {
        this.likes.add(noticeLike);
        if (noticeLike.getNotice() != this) { // 무한 루프 방지
            noticeLike.setNotice(this);
        }
    }

    public void removeLike(NoticeLike noticeLike) {
        this.likes.remove(noticeLike);
        if (noticeLike.getNotice() == this) { // 무한 루프 방지
            noticeLike.setNotice(null);
        }
    }
    // -------------------------------------------------
}
