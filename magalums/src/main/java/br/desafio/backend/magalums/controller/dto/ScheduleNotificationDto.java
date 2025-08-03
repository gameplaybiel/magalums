package br.desafio.backend.magalums.controller.dto;

import br.desafio.backend.magalums.entity.Channel;
import br.desafio.backend.magalums.entity.Notification;
import br.desafio.backend.magalums.entity.Status;

import java.time.LocalDateTime;

public record ScheduleNotificationDto(LocalDateTime dateTime,
                                      String destination,
                                      String message,
                                      Channel.Values channel) {
    public Notification toNotification(){
        return new Notification(
                dateTime,
                destination,
                message,
                channel.toChannel(),
                Status.Values.PENDING.toStatus()
        );
    }
}
