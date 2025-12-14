package fun.holdon.framework.boot2.commons.json;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

import java.io.IOException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class TimestampAndStringFormatInstantDeserializer extends JsonDeserializer<Instant> {
    private static final String DATE_TIME_PATTERN = "\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}";
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public Instant deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException, JacksonException {
        String valueAsString = jsonParser.getValueAsString();
        if (valueAsString == null) {
            return null;
        }

        if (valueAsString.matches(DATE_TIME_PATTERN)) {
            return LocalDateTime.parse(valueAsString, DATE_TIME_FORMATTER)
                    .atZone(ZoneId.systemDefault())
                    .toInstant();
        }
        return Instant.ofEpochMilli(Long.parseLong(valueAsString));
    }
}
