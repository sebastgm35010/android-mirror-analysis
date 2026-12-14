package net.easyconn.carman.common.base.touchEvent;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes7.dex */
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidTouchAction {
    int value() default 0;
}
