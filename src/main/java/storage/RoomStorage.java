
package storage;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import model.Room;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class RoomStorage {

    private final ObjectMapper mapper;
    private final File file;

    public RoomStorage() {
        this.mapper = JsonMapper.createMapper();
        this.file = new File("data/rooms.json");
    }

    public List<Room> getRooms() {

        try {
            if (!file.exists() || file.length() == 0) {
                return new ArrayList<>();
            }

            return mapper.readValue(file, new TypeReference<List<Room>>() {});

        } catch (IOException e) {
            throw new RuntimeException("Could not load rooms.", e);
        }
    }

    public void save(List<Room> rooms) {

        try {
            File parent = file.getParentFile();

            if (!parent.exists() && !parent.mkdirs()) {
                throw new RuntimeException("Could not create data directory.");
            }

            mapper.writeValue(file, rooms);

        } catch (IOException e) {
            throw new RuntimeException("Could not save rooms.", e);
        }
    }
}