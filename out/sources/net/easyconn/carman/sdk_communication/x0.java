package net.easyconn.carman.sdk_communication;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public abstract class x0 {
    public static final String TAG = "SendCmdProcessor";

    @NonNull
    protected i mCmdBaseReq = new i();

    @NonNull
    protected i mCmdResp = new i();
    protected Context mContext;

    public enum a {
        None,
        SyncExecute,
        AsyncExecute
    }

    public x0(Context context) {
        this.mContext = context;
    }

    public abstract int getCMD();

    public final int getResponseCMD() {
        return getCMD() + 1;
    }

    public int getResponseCmdType() {
        return this.mCmdResp.e();
    }

    @NonNull
    public a getResponseProcessType() {
        int cmd = getCMD();
        return (cmd == 262160 || cmd == 196656 || cmd == 196640 || cmd == 196672 || cmd == 17170464 || cmd == 17170480 || cmd == 1610612816 || cmd == 17367072 || (cmd & ViewCompat.MEASURED_STATE_MASK) == 1610612736) ? a.None : a.SyncExecute;
    }

    @Nullable
    public Runnable getResponseRunnable() {
        return null;
    }

    public void onError(Throwable th) {
        L.e(TAG, th);
    }

    public void onRemove() {
        L.d(TAG, "remove:" + this);
    }

    public int onResponse() {
        if (this.mCmdResp.d() > 0 && this.mCmdResp.c() != null) {
            String str = new String(this.mCmdResp.c(), 0, this.mCmdResp.d(), StandardCharsets.UTF_8);
            L.d(TAG, "receive:" + str);
        }
        return 0;
    }

    public void onResponseError() {
        String str;
        if (this.mCmdResp.d() <= 0 || this.mCmdResp.c() == null) {
            str = null;
        } else {
            str = new String(this.mCmdResp.c(), 0, this.mCmdResp.d(), StandardCharsets.UTF_8);
            L.d(TAG, "receive:" + str);
        }
        onError(new Exception(str));
    }

    protected int preRequest() throws Exception {
        return 0;
    }

    public int sendCmd(@NonNull OutputStream outputStream) throws Exception {
        this.mCmdBaseReq.n(outputStream);
        this.mCmdBaseReq.k(getCMD());
        preRequest();
        this.mCmdBaseReq.o();
        return 0;
    }

    @NonNull
    public String toString() {
        return String.format("0x%08X:%s", Integer.valueOf(getCMD()), getClass().getSimpleName());
    }

    public void unsupported() {
        L.d(TAG, "unsupported:" + this);
    }

    @NonNull
    public final a1 waitResponse(@NonNull InputStream inputStream) {
        this.mCmdResp.l(inputStream);
        return getResponseProcessType() != a.None ? this.mCmdResp.h() : a1.OK;
    }
}
