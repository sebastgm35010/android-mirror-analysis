package com.google.android.libraries.gmm.fileobserver;

import android.system.OsConstants;
import com.google.android.libraries.navigation.UsedByNative;

/* JADX INFO: loaded from: classes4.dex */
@UsedByNative
public class ErrnoRuntimeException extends RuntimeException {
    @UsedByNative
    ErrnoRuntimeException(String str, int i7) {
        super(OsConstants.errnoName(i7) + " from " + str);
    }
}
