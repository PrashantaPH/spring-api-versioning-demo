package com.demo.apiversioning.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/message")
public class MessageController {

    /* --- With path segment "/{version}" — Recommended for Public APIs --- */

    @GetMapping(value = "/{version}", version = "1")
    public ResponseEntity<String> getMessageV1ByPath() {
        return ResponseEntity.ok("Executed - Version 1 (via path)");
    }

    @GetMapping(value = "/{version}", version = "2")
    public ResponseEntity<String> getMessageV2ByPath() {
        return ResponseEntity.ok("Executed - Version 2 (via path)");
    }

    /* --- With query param "?version={version}" — Recommended for Quick MVP --- */

    @GetMapping(params = "version=1")
    public ResponseEntity<String> getMessageV1ByParam() {
        return ResponseEntity.ok("Executed - Version 1 (via query parameter)");
    }

    @GetMapping(params = "version=2")
    public ResponseEntity<String> getMessageV2ByParam() {
        return ResponseEntity.ok("Executed - Version 2 (via query parameter)");
    }

    /* --- With header X-API-Version={version} — Recommended for Internal APIs --- */

    @GetMapping(version = "1")
    public ResponseEntity<String> getMessageV1ByHeader() {
        return ResponseEntity.ok("Executed - Version 1 (via header)");
    }

    @GetMapping(version = "2")
    public ResponseEntity<String> getMessageV2ByHeader() {
        return ResponseEntity.ok("Executed - Version 2 (via header)");
    }
}