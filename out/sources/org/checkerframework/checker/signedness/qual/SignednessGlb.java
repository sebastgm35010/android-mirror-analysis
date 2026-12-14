package org.checkerframework.checker.signedness.qual;

import d6.a;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.checkerframework.framework.qual.QualifierForLiterals;
import org.checkerframework.framework.qual.SubtypeOf;

/* JADX INFO: loaded from: classes8.dex */
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@QualifierForLiterals({a.INT, a.LONG, a.CHAR})
@Documented
@Retention(RetentionPolicy.RUNTIME)
@SubtypeOf({Unsigned.class, Signed.class})
public @interface SignednessGlb {
}
