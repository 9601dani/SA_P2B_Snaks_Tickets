package com.codenbugs.tickes.snacksale.infraestructure.inputadapters.event;

import com.codenbugs.tickes.snacksale.application.inputports.UpdatingStateSnackSaleInputPort;
import com.codenbugs.tickes.snacksale.application.usecases.updatestate.UpdateStateDto;
import com.codenbugs.tickes.snacksale.domain.SnackSaleStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class RevSnackSaleEventListener {
    private final UpdatingStateSnackSaleInputPort changeSnackSaleStatusInputPort;

    @Transactional
    @RabbitListener(queues = "${rabbitmq.queues.revSnackSale_created_notify}")
    public void handleSnackSalePaymentEvent(Map<String, Object> payload) {
        log.info("Evento RevSnackSale recibido: {}", payload);
        log.info("Claves disponibles: {}", payload.keySet());

        try {
            UUID snackSaleId = UUID.fromString(payload.get("snackSaleId").toString());
            String state = payload.get("state").toString();

            log.info("Procesando cambio de estado para snackSaleId: {}, nuevo estado: {}", snackSaleId, state);

            SnackSaleStatus newStatus = SnackSaleStatus.valueOf(state.toUpperCase());
            changeSnackSaleStatusInputPort.updateState(new UpdateStateDto(snackSaleId, newStatus));

            log.info("Estado cambiado exitosamente para snackSaleId: {} a {}", snackSaleId, newStatus);

        } catch (IllegalArgumentException e) {
            log.error("Estado no válido recibido: {}", payload.get("state"));
        } catch (Exception e) {
            log.error("Error al procesar evento de RevSnackSale: {}", e.getMessage(), e);
        }
    }

}
