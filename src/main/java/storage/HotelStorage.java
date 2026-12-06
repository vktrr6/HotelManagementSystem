
package storage;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import model.Hotel;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class HotelStorage {

    private final ObjectMapper mapper;
    private final File file;

    public HotelStorage() {
        this.mapper = JsonMapper.createMapper();
        this.file = new File("data/hotels.json");
    }

    public List<Hotel> load() {

        try {
            if (!file.exists() || file.length() == 0) {
                return new ArrayList<>();
            }

            return mapper.readValue(file, new TypeReference<List<Hotel>>() {});

        } catch (IOException e) {
            throw new RuntimeException("Could not load hotels.", e);
        }
    }

    public void save(List<Hotel> hotels) {

        try {
            File parent = file.getParentFile();

            if (!parent.exists() && !parent.mkdirs()) {
                throw new RuntimeException("Could not create data directory.");
            }

            mapper.writeValue(file, hotels);

        } catch (IOException e) {
            throw new RuntimeException("Could not save hotels.", e);
        }
    }
}