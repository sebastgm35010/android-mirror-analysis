package com.google.android.libraries.navigation.internal.mk;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
final class i implements TextWatcher, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f28876c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    TextWatcher f28877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f28878b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ck f28879d;

    public i(ck ckVar) {
        this.f28879d = ckVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        TextWatcher textWatcher;
        if (!this.f28878b || this.f28879d.f28824j == null || (textWatcher = this.f28877a) == null) {
            return;
        }
        textWatcher.afterTextChanged(editable);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        TextWatcher textWatcher;
        if (!this.f28878b || this.f28879d.f28824j == null || (textWatcher = this.f28877a) == null) {
            return;
        }
        textWatcher.beforeTextChanged(charSequence, i7, i8, i9);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        TextWatcher textWatcher;
        if (!this.f28878b || this.f28879d.f28824j == null || (textWatcher = this.f28877a) == null) {
            return;
        }
        textWatcher.onTextChanged(charSequence, i7, i8, i9);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f28878b = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f28878b = false;
    }
}
