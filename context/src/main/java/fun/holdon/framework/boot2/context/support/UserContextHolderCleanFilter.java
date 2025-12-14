package fun.holdon.framework.boot2.context.support;

import fun.holdon.framework.boot2.context.UserContextHolder;

import javax.servlet.*;
import java.io.IOException;

public class UserContextHolderCleanFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {

    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        try {
            filterChain.doFilter(servletRequest, servletResponse);
        } finally {
            UserContextHolder.removeUserContext();
        }
    }

    @Override
    public void destroy() {

    }
}
