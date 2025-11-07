package com.codenbugs.tickes.snacks.application.usecase.create;

import com.codenbugs.tickes.snacks.application.ports.output.SaveSnackOutputPort;
import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class CreateSnackUseCaseTest {
    private SaveSnackOutputPort saveSnackOutputPort;
    private CreateSnackUseCase createSnackUseCase;

    @BeforeEach
    void setUp() {
        saveSnackOutputPort = mock(SaveSnackOutputPort.class);
        createSnackUseCase = new CreateSnackUseCase(saveSnackOutputPort);
    }

    @Test
    void shouldCallSaveWithMappedDomainEntity() {
        // Arrange
        CreateSnackCase snackCase = new CreateSnackCase(
                UUID.randomUUID(),
                "https://example.com/image.jpg",
                "Popcorn",
                "Delicious butter popcorn",
                BigDecimal.valueOf(5.50),
                BigDecimal.valueOf(2.00)
        );

        // Act
        createSnackUseCase.create(snackCase);

        // Assert
        verify(saveSnackOutputPort, times(1)).save(any(SnackDomainEntity.class));
    }

    @Test
    void shouldConvertToDomainCorrectlyAndPassToSave() {
        // Arrange
        UUID cinemaId = UUID.randomUUID();
        String imageUrl = "https://example.com/snack.png";
        String name = "Nachos";
        String description = "Cheesy nachos";
        BigDecimal price = BigDecimal.valueOf(8.00);
        BigDecimal cost = BigDecimal.valueOf(3.50);

        CreateSnackCase snackCase = new CreateSnackCase(
                cinemaId, imageUrl, name, description, price, cost
        );

        // Act
        createSnackUseCase.create(snackCase);

        // Assert
        verify(saveSnackOutputPort).save(argThat(domain ->
                domain.getCinemaId().equals(cinemaId)
                        && domain.getImageUrl().equals(imageUrl)
                        && domain.getName().equals(name)
                        && domain.getDescription().equals(description)
                        && domain.getPrice().equals(price)
                        && domain.getCost().equals(cost)
        ));
    }

    @Test
    void shouldNotThrowExceptionWhenSavingSnack() {
        // Arrange
        CreateSnackCase snackCase = new CreateSnackCase(
                UUID.randomUUID(),
                "https://example.com/image.jpg",
                "Hotdog",
                "Classic hotdog with ketchup",
                BigDecimal.valueOf(6.00),
                BigDecimal.valueOf(2.50)
        );

        // Act + Assert
        createSnackUseCase.create(snackCase);
        verify(saveSnackOutputPort, times(1)).save(any(SnackDomainEntity.class));
    }
}
