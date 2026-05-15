package data;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResponseSchema {
    private String response;

    public ResponseSchema() {
    }

    public ResponseSchema(String response) {
        this.response = response;
    }
}
