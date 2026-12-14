package com.huawei.hms.scankit;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.RemoteException;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.hmsscankit.DetailRect;
import com.huawei.hms.hmsscankit.api.IRemoteCreator;
import com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate;
import com.huawei.hms.hmsscankit.api.IRemoteHmsDecoderDelegate;
import com.huawei.hms.hmsscankit.api.IRemoteViewDelegate;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes5.dex */
public class Creator extends IRemoteCreator.Stub {
    private static final String TAG = "Creator";
    private BinderC0661r iRemoteViewDelegate = null;
    private s iRemoteDecoderDelegate = null;
    private u iRemoteHmsDecoderDelegate = null;

    @Override // com.huawei.hms.hmsscankit.api.IRemoteCreator
    public IRemoteDecoderDelegate newRemoteDecoderDelegate() throws RemoteException {
        com.huawei.hms.scankit.util.a.c(TAG, "newRemoteDecoderDelegate()");
        s sVarA = s.a();
        this.iRemoteDecoderDelegate = sVarA;
        return sVarA;
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteCreator
    public IRemoteHmsDecoderDelegate newRemoteHmsDecoderDelegate() throws RemoteException {
        com.huawei.hms.scankit.util.a.c(TAG, "newRemoteHmsDecoderDelegate()");
        u uVarA = u.a();
        this.iRemoteHmsDecoderDelegate = uVarA;
        return uVarA;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009b  */
    /* JADX WARN: Code duplicated, block: B:32:0x009f  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c5  */
    @Override // com.huawei.hms.hmsscankit.api.IRemoteCreator
    public IRemoteViewDelegate newRemoteViewDelegate(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) throws RemoteException {
        Parcelable parcelable;
        boolean z6;
        boolean z7;
        int i7;
        boolean z8;
        int i8;
        if (iObjectWrapper == null) {
            com.huawei.hms.scankit.util.a.b("ScankitRemoteS", "Context is null");
            return null;
        }
        Object objUnwrap = ObjectWrapper.unwrap(iObjectWrapper);
        boolean z9 = false;
        if (iObjectWrapper2 != null) {
            Object objUnwrap2 = ObjectWrapper.unwrap(iObjectWrapper2);
            if (objUnwrap2 instanceof Bundle) {
                Bundle bundle = (Bundle) objUnwrap2;
                boolean z10 = bundle.getBoolean(DetailRect.CUSTOMED_FLAG, false);
                int iB = bundle.getInt(DetailRect.FORMAT_FLAG, 0);
                Parcelable parcelable2 = bundle.getParcelable(DetailRect.RECT_FLAG);
                int i9 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getInt(DetailRect.TYPE_TRANS, 0);
                DetailRect.HMSSCAN_SDK_VALUE = i9;
                boolean z11 = i9 >= 2;
                if (z11) {
                    iB = com.huawei.hms.scankit.util.b.b(iB);
                }
                boolean z12 = bundle.getBoolean(DetailRect.RETURN_BITMAP, false);
                z8 = bundle.getBoolean(DetailRect.SCAN_NEW_UI, false);
                int i10 = bundle.getInt(DetailRect.SCAN_VIEWTYPE_FLAG, 0);
                if (z8 && (objUnwrap instanceof Context)) {
                    try {
                        com.huawei.hms.hmsscankit.j.a((Context) objUnwrap);
                    } catch (ClassNotFoundException unused) {
                        com.huawei.hms.scankit.util.a.a(TAG, "ClassNotFoundException");
                    } catch (IllegalAccessException unused2) {
                        com.huawei.hms.scankit.util.a.a(TAG, "IllegalAccessException");
                    } catch (NoSuchMethodException unused3) {
                        com.huawei.hms.scankit.util.a.a(TAG, "NoSuchMethodException");
                    } catch (InvocationTargetException unused4) {
                        com.huawei.hms.scankit.util.a.a(TAG, "InvocationTargetException");
                    }
                }
                i8 = i10;
                z6 = z11;
                z9 = z10;
                parcelable = parcelable2;
                z7 = z12;
                i7 = iB;
            }
            if (z9) {
                if (objUnwrap instanceof Context) {
                    this.iRemoteViewDelegate = new BinderC0661r((Context) objUnwrap, i7, parcelable, iObjectWrapper2, z6, z7, !z8);
                }
            } else if (objUnwrap instanceof Context) {
                if (z8) {
                    this.iRemoteViewDelegate = new v((Context) objUnwrap, i7, iObjectWrapper2, z6, false, i8);
                } else {
                    this.iRemoteViewDelegate = new y((Context) objUnwrap, i7, iObjectWrapper2, z6, true);
                }
            }
            return this.iRemoteViewDelegate;
        }
        iObjectWrapper2 = ObjectWrapper.wrap(new Bundle());
        parcelable = null;
        z6 = false;
        z7 = false;
        i7 = 0;
        z8 = false;
        i8 = 0;
        if (z9) {
            if (objUnwrap instanceof Context) {
                this.iRemoteViewDelegate = new BinderC0661r((Context) objUnwrap, i7, parcelable, iObjectWrapper2, z6, z7, !z8);
            }
        } else if (objUnwrap instanceof Context) {
            if (z8) {
                this.iRemoteViewDelegate = new v((Context) objUnwrap, i7, iObjectWrapper2, z6, false, i8);
            } else {
                this.iRemoteViewDelegate = new y((Context) objUnwrap, i7, iObjectWrapper2, z6, true);
            }
        }
        return this.iRemoteViewDelegate;
    }
}
