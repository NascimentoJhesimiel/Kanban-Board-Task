package com.dio.kanbanboard.exception;

public class CardFinished extends RuntimeException {
  public CardFinished(String message) {
    super(message);
  }
}
