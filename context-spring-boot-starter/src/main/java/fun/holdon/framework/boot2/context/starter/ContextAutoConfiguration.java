package fun.holdon.framework.boot2.context.starter;

import fun.holdon.framework.boot2.context.support.RequestScopeCacheCleanFilter;
import fun.holdon.framework.boot2.context.support.UserContextHolderCleanFilter;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnWebApplication
public class ContextAutoConfiguration {

    @Bean
    public FilterRegistrationBean<RequestScopeCacheCleanFilter> requestScopeCacheCleanFilter() {
        FilterRegistrationBean<RequestScopeCacheCleanFilter> filterRegistrationBean = new FilterRegistrationBean<>();
        filterRegistrationBean.setFilter(new RequestScopeCacheCleanFilter());
        filterRegistrationBean.addUrlPatterns("/*");
        return filterRegistrationBean;
    }

    @Bean
    public FilterRegistrationBean<UserContextHolderCleanFilter> userContextHolderCleanFilter() {
        FilterRegistrationBean<UserContextHolderCleanFilter> filterRegistrationBean = new FilterRegistrationBean<>();
        filterRegistrationBean.setFilter(new UserContextHolderCleanFilter());
        filterRegistrationBean.addUrlPatterns("/*");
        return filterRegistrationBean;
    }
}
