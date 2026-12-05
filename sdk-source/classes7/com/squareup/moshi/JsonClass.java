package com.squareup.moshi;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface JsonClass {
    boolean generateAdapter();

    String generator() default "";
}
