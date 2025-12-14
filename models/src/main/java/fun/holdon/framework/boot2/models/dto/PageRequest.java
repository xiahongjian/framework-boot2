package fun.holdon.framework.boot2.models.dto;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PageRequest {
    private int page = 1;
    private int pageSize = 10;

    public <T> Page<T> toPage() {
        return Page.of(page, pageSize);
    }
}
