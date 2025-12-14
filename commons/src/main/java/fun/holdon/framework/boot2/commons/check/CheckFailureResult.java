package fun.holdon.framework.boot2.commons.check;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class CheckFailureResult {
    private List<String> subject = new ArrayList<>();
    private String code;
    private String message;

    public CheckFailureResult() {
    }

    public CheckFailureResult(String code, List<String> subject, String message) {
        this.code = code;
        this.subject = subject;
        this.message = message;
    }

    public CheckFailureResult(List<String> subject, String message) {
        this.subject = subject;
        this.message = message;
    }

    public CheckFailureResult(String subject, String message) {
        this.subject = List.of(subject);
        this.message = message;
    }
}
