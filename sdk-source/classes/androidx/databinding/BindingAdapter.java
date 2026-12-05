package androidx.databinding;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes.dex */
@Target({ElementType.METHOD})
public @interface BindingAdapter {
    boolean requireAll() default true;

    String[] value();
}
