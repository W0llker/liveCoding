package liveCoding.Annotation;

import java.lang.annotation.*;

@Inherited
@Target({ElementType.METHOD,ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface Description {
    String value() default "";
}
