# Sports Betting Settlement Service

A Spring Boot backend application that simulates sports betting event outcome handling and bet settlement using mock
implementations of Kafka and RocketMQ messaging systems via Spring Events.

## Overview

This service implements a complete event-driven architecture for processing sports event outcomes and settling bets. The
implementation uses **Spring's ApplicationEventPublisher** to simulate Kafka and RocketMQ messaging, making it a
self-contained application with no external dependencies.

**Event Processing Flow:**

1. **API Endpoint** - Receives event outcomes via REST API
2. **Mock Kafka Producer** - Publishes to simulated `event-outcomes` topic (Spring Events)
3. **Mock Kafka Consumer** - Consumes event outcomes and identifies unsettled bets
4. **Mock RocketMQ Producer** - Publishes bet settlements to simulated `bet-settlements` topic
5. **Mock RocketMQ Consumer** - Processes and settles bets in the repository

## Architecture Flow

```
POST /api/events/outcomes
    ↓
MockKafkaTemplate publishes EventOutcomeRequest
    ↓ (Spring ApplicationEventPublisher)
    ↓
EventOutcomeProcessor listens and consumes
    ↓ (Queries InMemoryBetRepository for unsettled bets)
    ↓
Creates BetSettlement records
    ↓
MockRocketMqTemplate publishes BetSettlementEvent
    ↓ (Spring ApplicationEventPublisher)
    ↓
BetSettlementProcessor listens and updates bets
    ↓
InMemoryBetRepository persists settled bets
```

## Tech Stack

- **Java 25** - Programming language
- **Spring Boot 4.0.5** - Application framework
- **Spring Web MVC** - REST API endpoints
- **Spring Events** - Event-driven messaging (simulates Kafka/RocketMQ)
- **Spring Validation** - Request validation
- **Lombok** - Code generation (@Slf4j, @RequiredArgsConstructor)
- **In-Memory Repository** - ConcurrentHashMap for thread-safe storage
- **Gradle** - Build tool

## Prerequisites

- Java 25 or higher
- Gradle 8.x (or use the included Gradle wrapper)

**No external dependencies required**

## Quick Start

### 1. Build the Application

```bash
./gradlew clean build
```

### 2. Run the Application

```bash
./gradlew bootRun
```

The application will start on `http://localhost:8080`

That's it! The application is fully self-contained and ready to use.

## Implementation Notes

This is a **mock/simulation** implementation designed to meet the home assignment requirements:

- **Mock Messaging**: Both Kafka and RocketMQ are simulated using Spring's `ApplicationEventPublisher`
- **In-Memory Storage**: Uses `ConcurrentHashMap` for thread-safe bet storage (no database required)
- **Event-Driven**: Asynchronous processing between components via Spring Events
- **No External Services**: Runs standalone without Kafka, RocketMQ, or Docker

## API Usage

### Publish Event Outcome

**Endpoint:** `POST /api/events/outcomes`

**Description:** Publishes a sports event outcome to trigger bet settlement processing.

**Request Body:**

```json
{
  "eventId": "123e4567-e89b-12d3-a456-426614174000",
  "eventName": "Manchester United vs Liverpool",
  "eventWinnerId": "789e0123-e89b-12d3-a456-426614174001"
}
```

**Fields:**

- `eventId` (required): UUID of the sports event
- `eventName` (required): Name/description of the event
- `eventWinnerId` (required): UUID of the winning outcome

**Response:** `202 Accepted`

**Example cURL:**

```bash
curl -X POST http://localhost:8080/api/events/outcomes \
  -H "Content-Type: application/json" \
  -d '{
    "eventId": "123e4567-e89b-12d3-a456-426614174000",
    "eventName": "Manchester United vs Liverpool",
    "eventWinnerId": "789e0123-e89b-12d3-a456-426614174001"
  }'
```

## How It Works

When you submit an event outcome via the API:

1. **SportsEventResource** receives the REST request and validates it
2. **MockKafkaTemplate** publishes the event as a Spring `ApplicationEvent`
3. **EventOutcomeProcessor** listens for the event and:
    - Queries the repository for all unsettled bets matching the `eventId`
    - Creates `BetSettlement` records mapping bet IDs to the event winner
4. **MockRocketMqTemplate** publishes bet settlements as Spring `ApplicationEvent`
5. **BetSettlementProcessor** listens for settlement events and:
    - Updates each bet's `eventWinnerId` with the winner
    - Saves the settled bets back to the repository

All processing happens **asynchronously** via Spring's event system, simulating the behavior of distributed messaging
systems.
