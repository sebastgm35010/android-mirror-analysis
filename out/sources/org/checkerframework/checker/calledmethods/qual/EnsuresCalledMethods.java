package org.checkerframework.checker.calledmethods.qual;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.checkerframework.framework.qual.PostconditionAnnotation;
import org.checkerframework.framework.qual.QualifierArgument;

/* JADX INFO: loaded from: classes8.dex */
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
@PostconditionAnnotation(qualifier = CalledMethods.class)
public @interface EnsuresCalledMethods {
    @QualifierArgument(EasyDriveProp.VALUE)
    String[] methods();

    String[] value();
}
