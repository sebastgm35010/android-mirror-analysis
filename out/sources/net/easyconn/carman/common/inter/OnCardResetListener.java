package net.easyconn.carman.common.inter;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes7.dex */
public interface OnCardResetListener {

    @Retention(RetentionPolicy.SOURCE)
    public @interface ResetType {
    }

    void d(int i7);
}
