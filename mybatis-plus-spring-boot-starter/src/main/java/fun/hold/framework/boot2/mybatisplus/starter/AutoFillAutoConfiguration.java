package fun.hold.framework.boot2.mybatisplus.starter;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import fun.holdon.framework.boot2.mybatisplus.autofill.CommonFieldAutoFillMetaObjectHandler;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnMissingBean(MetaObjectHandler.class)
public class AutoFillAutoConfiguration {

    @Bean
    public CommonFieldAutoFillMetaObjectHandler commonFieldAutoFillMetaObjectHandler() {
        return new CommonFieldAutoFillMetaObjectHandler();
    }
}
