package mvc.model.entities;


import lombok.Builder;
import lombok.Value;


@Builder
@Value
public class Anime {
    Integer id;
    String name;
    Integer studioId;

    @Override
    public String toString() {
        return """
            id: %d
            name: %s
            studioId: %d"""
                .formatted(getId(), getName(), getStudioId());

    }



}
