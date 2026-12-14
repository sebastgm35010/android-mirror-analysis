package com.google.android.libraries.navigation.internal.kz;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes4.dex */
public abstract class w implements DialogInterface.OnClickListener {
    protected abstract void a();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i7) {
        try {
            a();
        } catch (ActivityNotFoundException unused) {
        } finally {
            dialogInterface.dismiss();
        }
    }
}
