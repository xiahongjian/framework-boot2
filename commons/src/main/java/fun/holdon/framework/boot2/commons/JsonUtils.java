package fun.holdon.framework.boot2.commons;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.*;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalTimeSerializer;
import fun.holdon.framework.boot2.commons.json.StringIDFieldAnnotationIntrospector;
import fun.holdon.framework.boot2.commons.json.TimestampAndStringFormatInstantDeserializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * JSON工具类（json库使用的是jackson）
 *
 * @author xiahongjian
 * @time 2018-05-25 16:30:51
 */
public class JsonUtils {
    private static final Logger LOGGER = LoggerFactory.getLogger(JsonUtils.class);
    private static final ObjectMapper DEFAULT_MAPPER = createDefaultObjectMapper();

    public static final String DATE_FORMAT = "yyyy-MM-dd";
    public static final String TIME_FORMAT = "HH:mm:ss";
    public static final String DATE_TIME_FORMAT = "yyy-MM-dd HH:mm:ss";

    private JsonUtils() {
    }

    public static ObjectMapper createDefaultObjectMapper() {
        JavaTimeModule javaTimeModule = new JavaTimeModule();
        javaTimeModule.addSerializer(LocalDateTime.class, new LocalDateTimeSerializer(DateTimeFormatter.ofPattern(DATE_TIME_FORMAT)));
        javaTimeModule.addSerializer(LocalDate.class, new LocalDateSerializer(DateTimeFormatter.ofPattern(DATE_FORMAT)));
        javaTimeModule.addSerializer(LocalTime.class, new LocalTimeSerializer(DateTimeFormatter.ofPattern(TIME_FORMAT)));
        javaTimeModule.addDeserializer(LocalDateTime.class, new LocalDateTimeDeserializer(DateTimeFormatter.ofPattern(DATE_TIME_FORMAT)));
        javaTimeModule.addDeserializer(LocalDate.class, new LocalDateDeserializer(DateTimeFormatter.ofPattern(DATE_FORMAT)));
        javaTimeModule.addDeserializer(LocalTime.class, new LocalTimeDeserializer(DateTimeFormatter.ofPattern(TIME_FORMAT)));
        javaTimeModule.addDeserializer(Instant.class, new TimestampAndStringFormatInstantDeserializer());
        ObjectMapper mapper = new ObjectMapper();
        // 处理java8 time API
        mapper.registerModule(javaTimeModule);
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        mapper.setDateFormat(new SimpleDateFormat(DATE_TIME_FORMAT));
        // Instance序列化成时间戳
        mapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, true);
        // 忽略纳秒值
        mapper.configure(SerializationFeature.WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS, false);
        mapper.configure(DeserializationFeature.READ_DATE_TIMESTAMPS_AS_NANOSECONDS, false);
        // 处理StringID注解
        mapper.setAnnotationIntrospector(
                AnnotationIntrospector.pair(mapper.getSerializationConfig().getAnnotationIntrospector(), new StringIDFieldAnnotationIntrospector())
        );
        return mapper;
    }

    public static ObjectMapper defaultMapper() {
        return DEFAULT_MAPPER;
    }

    public static <T> String toJSON(T obj) {
        try {
            return DEFAULT_MAPPER.writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            LOGGER.warn("Failed to serialize the object to JSON.", e);
            throw new RuntimeException(e);
        }
    }

    public static <T> String toJSON(T obj, String dateFormat) {
        try {
            return DEFAULT_MAPPER.writer(new SimpleDateFormat(dateFormat)).writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            LOGGER.warn("Failed to serialize the object to JSON.", e);
            throw new RuntimeException(e);
        }
    }

    public static <T> T toBean(String json, Class<T> clazz) {
        try {
            return DEFAULT_MAPPER.readValue(json, clazz);
        } catch (IOException e) {
            LOGGER.warn("Failed to parse the JSON string to an object, JSON: {}", json, e);
            throw new RuntimeException(e);
        }
    }

    public static <T> T toBean(String json, Class<T> clazz, String dateFormat) {
        try {
            return new ObjectMapper().setDateFormat(new SimpleDateFormat(dateFormat)).readValue(json, clazz);
        } catch (IOException e) {
            LOGGER.warn("Failed to parse the JSON string to an object, JSON: {}", json, e);
            throw new RuntimeException(e);
        }
    }

    public static <T> T toBean(String json, TypeReference<T> typeRef) {
        try {
            return DEFAULT_MAPPER.readValue(json, typeRef);
        } catch (IOException e) {
            LOGGER.warn("Failed to parse the JSON string to an object, JSON: {}", json, e);
            throw new RuntimeException(e);
        }
    }

    public static <T> List<T> toList(String json, Class<T> clazz) {
        JavaType type = DEFAULT_MAPPER.getTypeFactory().constructParametricType(List.class, clazz);
        try {
            return DEFAULT_MAPPER.readValue(json, type);
        } catch (IOException e) {
            LOGGER.warn("Failed to parse the JSON string to a List object, JSON: {}", json, e);
            throw new RuntimeException(e);
        }
    }

    public static <T> List<T> toList(String json, Class<T> clazz, String dateFormat) {
        ObjectMapper mapper = new ObjectMapper().setDateFormat(new SimpleDateFormat(dateFormat));
        JavaType type = mapper.getTypeFactory().constructParametricType(List.class, clazz);
        try {
            return mapper.readValue(json, type);
        } catch (IOException e) {
            LOGGER.warn("Failed to parse the JSON string to a List object, JSON: {}", json, e);
            throw new RuntimeException(e);
        }
    }


    public static <T> Map<String, T> toMap(String json, Class<T> clazz) {
        JavaType type = DEFAULT_MAPPER.getTypeFactory().constructMapLikeType(HashMap.class, String.class, clazz);
        try {
            return DEFAULT_MAPPER.readValue(json, type);
        } catch (IOException e) {
            LOGGER.warn("Failed to parse the JSON string to a Map object, JSON: {}", json, e);
            throw new RuntimeException(e);
        }
    }

    public static <T> Map<String, T> toMap(String json, Class<T> clazz, String dateFormat) {
        ObjectMapper mapper = new ObjectMapper().setDateFormat(new SimpleDateFormat(dateFormat));
        JavaType type = mapper.getTypeFactory().constructMapLikeType(HashMap.class, String.class, clazz);
        try {
            return mapper.readValue(json, type);
        } catch (IOException e) {
            LOGGER.warn("Failed to parse the JSON string to a Map object, JSON: {}", json, e);
            throw new RuntimeException(e);
        }
    }
}
