package com.dio.kanbanboard.exception;

public class CardLocked extends RuntimeException{
  public CardLocked(String message) {
    super(message);
  }
}
