package com.google.android.libraries.navigation.internal.ku;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.kz.ba;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Dialog f27862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DialogInterface.OnCancelListener f27863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private Dialog f27864c;

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f27863b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    @NonNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialog = this.f27862a;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f27864c == null) {
            Activity activity = getActivity();
            ba.j(activity);
            this.f27864c = new AlertDialog.Builder(activity).create();
        }
        return this.f27864c;
    }
}
