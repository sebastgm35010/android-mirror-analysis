package net.easyconn.carman.common.entity;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.bluetooth.bean.IErrorEvent;

/* JADX INFO: loaded from: classes7.dex */
public class ErrorEvent {
    public int code;
    public String message;

    public ErrorEvent(@Nullable IErrorEvent iErrorEvent) {
        if (iErrorEvent != null) {
            this.code = iErrorEvent.f53962b;
            this.message = iErrorEvent.f53963f0;
        }
    }

    @NonNull
    public String toString() {
        return "{code=" + this.code + ", message='" + this.message + "'}";
    }
}
