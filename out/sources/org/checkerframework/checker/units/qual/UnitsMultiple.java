package org.checkerframework.checker.units.qual;

import c6.a;
import java.lang.annotation.Annotation;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes8.dex */
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface UnitsMultiple {
    a prefix() default a.one;

    Class<? extends Annotation> quantity();
}
