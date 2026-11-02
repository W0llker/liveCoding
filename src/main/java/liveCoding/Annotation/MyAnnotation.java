package liveCoding.Annotation;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Repeatable( MyAnnotationHelper.class)
@Retention(RetentionPolicy.RUNTIME)
public @interface MyAnnotation {
    String value(); // Элемент аннотации
}
