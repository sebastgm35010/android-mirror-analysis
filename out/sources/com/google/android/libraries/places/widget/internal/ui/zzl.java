package com.google.android.libraries.places.widget.internal.ui;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.core.content.ContextCompat;
import com.google.android.libraries.places.internal.zzkd;

/* JADX INFO: loaded from: classes3.dex */
final class zzl implements View.OnFocusChangeListener {
    private zzl() {
        throw null;
    }

    /* synthetic */ zzl(zzk zzkVar) {
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z6) throws Throwable {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) ContextCompat.getSystemService(view.getContext(), InputMethodManager.class);
            if (inputMethodManager == null) {
                return;
            }
            if (z6) {
                inputMethodManager.showSoftInput(view, 1);
            } else {
                inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        } catch (Error e7) {
            e = e7;
            zzkd.zzb(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            zzkd.zzb(e);
            throw e;
        }
    }
}
