package fun.holdon.framework.boot2.context.support;


import fun.holdon.framework.boot2.context.RequestScopedCache;

import javax.servlet.*;
import java.io.IOException;

public class RequestScopeCacheCleanFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {

    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        try {
            filterChain.doFilter(servletRequest, servletResponse);
        } finally {
            RequestScopedCache.clean();
        }
    }

    @Override
    public void destroy() {

    }
}
