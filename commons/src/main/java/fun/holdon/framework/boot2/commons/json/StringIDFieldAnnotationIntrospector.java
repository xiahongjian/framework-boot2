package fun.holdon.framework.boot2.commons.json;

import com.fasterxml.jackson.databind.introspect.Annotated;
import com.fasterxml.jackson.databind.introspect.NopAnnotationIntrospector;
import fun.holdon.framework.boot2.models.annotation.StringID;

public class StringIDFieldAnnotationIntrospector extends NopAnnotationIntrospector {
    @Override
    public Object findSerializer(Annotated am) {
        StringID annotation = am.getAnnotation(StringID.class);
        return annotation == null ? super.findSerializer(am) : Long2StringIDFieldSerializer.class;
    }
}
