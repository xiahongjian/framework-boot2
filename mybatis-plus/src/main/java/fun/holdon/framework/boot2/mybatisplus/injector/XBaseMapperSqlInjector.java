package fun.holdon.framework.boot2.mybatisplus.injector;

import com.baomidou.mybatisplus.core.injector.AbstractMethod;
import com.baomidou.mybatisplus.core.injector.DefaultSqlInjector;
import com.baomidou.mybatisplus.core.metadata.TableInfo;
import fun.holdon.framework.boot2.mybatisplus.injector.methods.SelectListByPredicates;
import org.apache.ibatis.session.Configuration;

import java.util.List;

public class XBaseMapperSqlInjector extends DefaultSqlInjector {
    @Override
    public List<AbstractMethod> getMethodList(Configuration configuration, Class<?> mapperClass, TableInfo tableInfo) {
        List<AbstractMethod> methodList = super.getMethodList(configuration, mapperClass, tableInfo);
        methodList.add(new SelectListByPredicates());
        return methodList;
    }
}
