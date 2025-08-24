package com.dio.kanbanboard.dto;

public record BoardColumnDTO(Long id, String name, BoardKind kind, int cardsAmounted) {
}
