package org.checkerframework.checker.signature.qual;

import d6.c;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.checkerframework.framework.qual.DefaultFor;
import org.checkerframework.framework.qual.SubtypeOf;
import org.checkerframework.framework.qual.TargetLocations;

/* JADX INFO: loaded from: classes8.dex */
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@TargetLocations({c.EXPLICIT_LOWER_BOUND, c.EXPLICIT_UPPER_BOUND})
@DefaultFor({c.LOWER_BOUND})
@Documented
@Retention(RetentionPolicy.RUNTIME)
@SubtypeOf({FieldDescriptorForPrimitive.class, PrimitiveType.class, CanonicalNameAndBinaryName.class, MethodDescriptor.class})
public @interface SignatureBottom {
}
