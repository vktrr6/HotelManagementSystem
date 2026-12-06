package storage;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import model.Reservation;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ReservationStorage {

    private final ObjectMapper mapper;
    private final File file;

    public ReservationStorage() {
        this.mapper = JsonMapper.createMapper();
        this.file = new File("data/reservations.json");
    }

    public List<Reservation> getReservations() {

        try {
            if (!file.exists() || file.length() == 0) {
                return new ArrayList<>();
            }

            return mapper.readValue(file, new TypeReference<List<Reservation>>() {});

        } catch (IOException e) {
            throw new RuntimeException("Could not load reservations", e);
        }
    }

    public void save(List<Reservation> reservations) {

        try {
            File parent = file.getParentFile();

            if (!parent.exists() && !parent.mkdirs()) {
                throw new RuntimeException("Could not create data directory.");
            }

            mapper.writeValue(file, reservations);

        } catch (IOException e) {
            throw new RuntimeException("Could not save reservations", e);
        }
    }
}