package org.wlf.filedownloader.base;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class FailReason extends Exception {
    private String mType;
    public static final String TYPE_UNKNOWN = FailReason.class.getName() + "_TYPE_UNKNOWN";
    public static final String TYPE_NULL_POINTER = FailReason.class.getName() + "_TYPE_NULL_POINTER";

    public FailReason(String str) {
        this.mType = str;
        if (isTypeInit()) {
            return;
        }
        initType(this);
    }

    @Nullable
    private Throwable getOriginalCauseInternal(@Nullable Throwable th) {
        if (th == null) {
            return null;
        }
        Throwable cause = th.getCause();
        return cause instanceof FailReason ? getOriginalCauseInternal(cause) : cause;
    }

    private void initType(@Nullable Throwable th) {
        if (th == null) {
            return;
        }
        onInitTypeWithThrowable(th);
        if (th == th.getCause() || isTypeInit()) {
            return;
        }
        initType(th.getCause());
    }

    private void onInitTypeWithFailReasonInternal(@Nullable FailReason failReason) {
        if (failReason == null) {
            return;
        }
        onInitTypeWithFailReason(failReason);
        if (isTypeInit()) {
            return;
        }
        Throwable cause = failReason.getCause();
        if (cause instanceof FailReason) {
            onInitTypeWithFailReasonInternal((FailReason) cause);
        }
    }

    @Nullable
    public Throwable getOriginalCause() {
        return getOriginalCauseInternal(this);
    }

    public String getType() {
        return this.mType;
    }

    protected final boolean isTypeInit() {
        return (TYPE_UNKNOWN.equals(this.mType) || TextUtils.isEmpty(this.mType)) ? false : true;
    }

    protected void onInitTypeWithFailReason(FailReason failReason) {
    }

    protected void onInitTypeWithOriginalThrowable(@Nullable Throwable th) {
        if (th == null) {
            return;
        }
        String name = th.getClass().getName();
        if (!TextUtils.isEmpty(name) && name.equals(NullPointerException.class.getName())) {
            this.mType = TYPE_NULL_POINTER;
        }
    }

    protected void onInitTypeWithThrowable(@Nullable Throwable th) {
        if (isTypeInit() || th == null) {
            return;
        }
        if (!(th instanceof FailReason)) {
            onInitTypeWithOriginalThrowable(th);
            return;
        }
        FailReason failReason = (FailReason) th;
        onInitTypeWithOriginalThrowable(failReason.getOriginalCause());
        if (isTypeInit()) {
            return;
        }
        onInitTypeWithFailReasonInternal(failReason);
    }

    protected final void setType(String str) {
        this.mType = str;
    }

    public FailReason(String str, String str2) {
        super(str);
        this.mType = str2;
        if (isTypeInit()) {
            return;
        }
        initType(this);
    }

    public FailReason(String str, Throwable th, String str2) {
        super(str, th);
        this.mType = str2;
        if (isTypeInit()) {
            return;
        }
        initType(th);
    }

    public FailReason(Throwable th, String str) {
        super(th);
        this.mType = str;
        if (isTypeInit()) {
            return;
        }
        initType(th);
    }

    public FailReason(String str, Throwable th) {
        super(str, th);
        this.mType = TYPE_UNKNOWN;
        initType(th);
    }

    public FailReason(Throwable th) {
        super(th);
        this.mType = TYPE_UNKNOWN;
        initType(th);
    }
}
