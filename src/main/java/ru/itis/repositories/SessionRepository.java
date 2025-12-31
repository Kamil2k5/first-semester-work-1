package ru.itis.repositories;

import ru.itis.models.Session;

import java.time.LocalDateTime;

public interface SessionRepository {
    void addSession(Long userId, String sessionId, LocalDateTime expireAt);
    Session getSessionById(String sessionId);
}