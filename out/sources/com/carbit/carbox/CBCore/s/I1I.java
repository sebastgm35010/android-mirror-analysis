package com.carbit.carbox.CBCore.s;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.NonNull;
import com.carbit.carbox.CBCore.q.IL;
import com.carbit.carbox.CBCore.x.LlLLL;

/* JADX INFO: loaded from: classes.dex */
public class I1I implements IL, Handler.Callback {

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static String f680o0o0 = "FHChoreographerCallbackProxy";

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.u0.IL f682O8;

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Handler.Callback f681O8oO888 = null;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public I1I f683Ooo = this;

    public I1I(com.carbit.carbox.CBCore.u0.IL il) {
        this.f682O8 = il;
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        return false;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final Handler.Callback m612Ooo(com.carbit.carbox.CBCore.u0.IL il) {
        if (il == null || com.carbit.carbox.CBCore.o0.I1I.m358O8oO888().getInstance(m611O8oO888(il)) == null) {
            return null;
        }
        return com.carbit.carbox.CBCore.o0.I1I.m358O8oO888().getInstance(m611O8oO888(il)).f500O8oO888.m118Ooo();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final Handler m611O8oO888(com.carbit.carbox.CBCore.u0.IL il) {
        if (il != null) {
            return il.f760O8oO888.m118Ooo();
        }
        return null;
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: 〇Ooo */
    public void mo351Ooo() {
        LlLLL.m695O8(f680o0o0, "injectHook: mobj=" + com.carbit.carbox.CBCore.a0.ILil.m79O8oO888(this.f682O8));
        com.carbit.carbox.CBCore.u0.IL il = this.f682O8;
        if (il != null) {
            this.f681O8oO888 = m612Ooo(il);
            LlLLL.m695O8(f680o0o0, "injectHook: mOtherCallback=" + this.f681O8oO888);
            Handler.Callback callback = this.f681O8oO888;
            if (callback != null && (callback == this || callback.getClass().getName().equals(getClass().getName()))) {
                LlLLL.m695O8(f680o0o0, "FAN:VS:[getHCallback][mOtherCallback=" + this.f681O8oO888 + "][002]");
                this.f681O8oO888 = null;
            }
            LlLLL.m695O8(f680o0o0, "FAN:VS:[getHCallback][getH(mobj)=" + m611O8oO888(this.f682O8) + "][003]");
            if (com.carbit.carbox.CBCore.o0.I1I.m358O8oO888().getInstance(m611O8oO888(this.f682O8)) != null) {
                LlLLL.m695O8(f680o0o0, "FAN:VS:[getHCallback][FRHandler.get().getInstance(getH(mObj))=" + com.carbit.carbox.CBCore.o0.I1I.m358O8oO888().getInstance(m611O8oO888(this.f682O8)) + "][004]");
                com.carbit.carbox.CBCore.o0.I1I.m358O8oO888().getInstance(m611O8oO888(this.f682O8)).f500O8oO888.m119Ooo(this);
            }
        }
    }
}
