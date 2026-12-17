package mvc.model.entities;


import lombok.Builder;
import lombok.Value;


@Builder
@Value
public class Studio {
    Integer id;
    String name;

    @Override
    public String toString() {
        return """
            id: %d
            name: %s"""
                .formatted(getId(), getName());

    }
}

