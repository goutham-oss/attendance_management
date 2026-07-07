package com.attendance.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.attendance.dto.CreateSessionRequest;
import com.attendance.dto.SessionResponse;
import com.attendance.service.SessionService;
import java.util.List;
import com.attendance.entity.Session;

@RestController
@RequestMapping("/api/sessions")
public class SessionController {

    private final SessionService sessionService;

    public SessionController(
            SessionService sessionService) {

        this.sessionService =
                sessionService;
    }

    @PostMapping("/create")
    public ResponseEntity<SessionResponse>
    createSession(
            @RequestBody
            CreateSessionRequest request) {
    	
    	System.out.println("Name = " + request.getSessionName());
    	System.out.println("Batch = " + request.getBatchNo());
    	System.out.println("Type = " + request.getSessionType());

        return ResponseEntity.ok(
                sessionService
                        .createSession(
                                request));
    }
    
    @GetMapping("/all")
    public ResponseEntity<List<Session>>
    getAllSessions() {

        return ResponseEntity.ok(
                sessionService.getAllSessions()
        );
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<SessionResponse>
    getSessionById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                sessionService.getSessionById(id)
        );
    }
    
    
}