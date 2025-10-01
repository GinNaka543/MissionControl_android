# Phase 1: Chat Feature Specification

## Purpose

Enable real-time messaging between Mission Control (mobile app) and Ground Player.

---

## System Architecture

```
Mission Control App (Mobile)
         ↕ WebSocket
    API Server (EC2)
         ↕ WebSocket
    Ground Player
```

---

## Functional Requirements

### Mission Control App (Mobile)
1. Send messages
2. Receive messages (real-time)
3. Display chat history

### API Server (EC2)
1. Manage WebSocket connections
2. Distribute messages
3. Connect two players

---

## API Specification

### WebSocket Connection

**Endpoint**
```
ws://[EC2 IP]:3000/game/{gameId}
```

**Connection Parameters**
```javascript
{
  "gameId": "game123",
  "playerId": "mission_control" or "ground_player"
}
```

### Send Message

**Format**
```json
{
  "type": "message",
  "from": "mission_control",
  "content": "Message text",
  "timestamp": "2025-10-01T12:00:00Z"
}
```

### Receive Message

**Format**
```json
{
  "type": "message",
  "from": "ground_player",
  "content": "Message text",
  "timestamp": "2025-10-01T12:00:05Z"
}
```

---

## Tech Stack

### Mobile App (iOS)
- Swift + SwiftUI
- Starscream (WebSocket library)

### Server
- Node.js + Express + Socket.io
- AWS EC2

---

## Data Flow

1. Launch Mission Control app
2. Connect to server via WebSocket
3. Join room with `gameId`
4. Send message → Server → Delivered to Ground Player
5. Receive messages from Ground Player

---

## Implementation Tasks

### Server Side
- [ ] Create EC2 instance
- [ ] Set up Node.js + Socket.io
- [ ] Implement WebSocket connection handling
- [ ] Implement message distribution logic

### App Side (iOS/Swift)
- [ ] Create Xcode project
- [ ] Add Starscream library (Swift Package Manager)
- [ ] Build chat screen UI (SwiftUI)
- [ ] Implement WebSocket connection
- [ ] Implement message send/receive functionality

---

## Screen Mockup

```
┌─────────────────────────┐
│  Mission Control        │
├─────────────────────────┤
│                         │
│  Ground: Found resource │  ← Received message
│                         │
│  MC: Go north           │  ← Sent message
│                         │
│  Ground: Copy that      │
│                         │
├─────────────────────────┤
│ [Message input______]   │
│              [Send]     │
└─────────────────────────┘
```

---

## Setup Instructions

### 1. Server
```bash
# After SSH into EC2 instance
git clone [repository]
cd server
npm install
npm start
```

### 2. Mobile App (iOS)
```bash
# Open project in Xcode
open MissionControl.xcodeproj

# Add dependencies via Swift Package Manager
# Starscream: https://github.com/daltoniam/Starscream
```

---

## Environment Configuration

### Server (.env)
```
PORT=3000
```

### App (Config.swift)
```swift
struct Config {
    static let apiURL = "ws://[EC2 IP]:3000"
}
```