package com.cricketverse.common.event;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlayerTransferEvent {
    private String eventId;
    private String playerId;
    private String playerName;
    private String fromTeamId;
    private String fromTeamName;
    private String toTeamId;
    private String toTeamName;
    private String transferType;
    private BigDecimal transferFee;
    private LocalDateTime timestamp;
}
