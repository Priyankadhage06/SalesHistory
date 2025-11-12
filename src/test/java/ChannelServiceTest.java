import com.saleshistory.entity.Channel;
import com.saleshistory.repository.ChannelRepository;
import com.saleshistory.serviceDao.ChannelServiceDao;
import com.saleshistory.serviceImpl.ChannelsServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(SpringExtension.class)
public class ChannelServiceTest {
    @Mock
    private ChannelRepository channelRepository;
    private ChannelServiceDao channelService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
        channelService = new ChannelsServiceImpl(channelRepository);
    }

    @Test
    void getAll_shouldReturnListOfChannels() {
        // Arrange
        List<Channel> expectedChannels = new ArrayList<>();
        expectedChannels.add(new Channel(1, "Channel 1", "Class A", 1, "Total A", 101, null, null));
        expectedChannels.add(new Channel(2, "Channel 2", "Class B", 2, "Total B", 102, null, null));

        when(channelRepository.findAll()).thenReturn(expectedChannels);

        // Act
        List<Channel> actualChannels = channelService.getAll();

        // Assert
        assertEquals(expectedChannels.size(), actualChannels.size());
        assertEquals(expectedChannels, actualChannels);
    }

    @Test
    void getAll_shouldFailWhenRepositoryReturnsEmptyList() {
        // Arrange
        when(channelRepository.findAll()).thenReturn(Collections.emptyList());

        // Act and Assert
        assertThrows(AssertionError.class, () -> {
            List<Channel> actualChannels = channelService.getAll();
            assertEquals(2, actualChannels.size());  // Expecting a different size than what is actually returned
        });
    }

    @Test
    void saveChannel_shouldSaveChannel() {
        // Arrange
        Channel channelToSave = new Channel(1, "Channel 1", "Class A", 1, "Total A", 101, null, null);
        when(channelRepository.save(any(Channel.class))).thenReturn(channelToSave);

        // Act
        Channel savedChannel = channelService.saveChannel(channelToSave);

        // Assert
        assertNotNull(savedChannel);
        assertEquals(channelToSave.getChannelId(), savedChannel.getChannelId());
    }

    @Test
    void saveChannel_shouldFailWhenRepositoryReturnsNull() {
        // Arrange

        // Act and Assert
        assertThrows(AssertionError.class, () -> {
            Channel savedChannel = channelService.saveChannel(new Channel(1, "Test Channel", "Class", 3, "Total", 103, null, null));
            assertNotNull(savedChannel);  // Expecting a non-null saved channel
        });
    }

    @Test
    void updateChannel_shouldUpdateChannel() {
        // Arrange
        Channel existingChannel = new Channel(1, "Channel 1", "Class A", 1, "Total A", 101, null, null);
        when(channelRepository.save(any(Channel.class))).thenReturn(existingChannel);

        // Act
        Channel updatedChannel = channelService.updateChannel(existingChannel);

        // Assert
        assertNotNull(updatedChannel);
        assertEquals(existingChannel.getChannelId(), updatedChannel.getChannelId());
    }

    @Test
    void updateChannel_shouldFailWhenRepositoryReturnsNull() {
        // Arrange
        when(channelRepository.save(any(Channel.class))).thenReturn(null);

        // Act and Assert
        assertThrows(AssertionError.class, () -> {
            Channel updatedChannel = channelService.updateChannel(new Channel(1, "Updated Channel", "Class", 3, "Total", 103, null, null));
            assertNotNull(updatedChannel);  // Expecting a non-null updated channel
        });
    }


    @Test
    void deleteChannel_shouldDeleteChannel() {
        // Arrange
        int channelIdToDelete = 1;
        // Act
        assertDoesNotThrow(() -> channelService.deleteChannel(channelIdToDelete));
        // Assert
        verify(channelRepository, times(1)).deleteById(channelIdToDelete);
    }



}