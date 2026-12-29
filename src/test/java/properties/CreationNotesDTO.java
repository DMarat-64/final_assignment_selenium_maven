package properties;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreationNotesDTO {

    private String name;
    private String content;
    private String color;
    private int priority;
}
