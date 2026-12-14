package com.mapbox.search.base.utils;

import android.app.Application;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/base/utils/AndroidKeyboardLocaleProvider;", "Lcom/mapbox/search/base/utils/KeyboardLocaleProvider;", "app", "Landroid/app/Application;", "(Landroid/app/Application;)V", "provideKeyboardLocale", "Ljava/util/Locale;", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AndroidKeyboardLocaleProvider implements KeyboardLocaleProvider {

    @NotNull
    private final Application app;

    public AndroidKeyboardLocaleProvider(@NotNull Application app) {
        Intrinsics.j(app, "app");
        this.app = app;
    }

    @Override // com.mapbox.search.base.utils.KeyboardLocaleProvider
    @Nullable
    public Locale provideKeyboardLocale() {
        Object systemService = this.app.getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        InputMethodSubtype currentInputMethodSubtype = inputMethodManager == null ? null : inputMethodManager.getCurrentInputMethodSubtype();
        if (currentInputMethodSubtype == null) {
            return null;
        }
        String it = currentInputMethodSubtype.getLanguageTag();
        Intrinsics.i(it, "it");
        if (it.length() <= 0) {
            it = null;
        }
        Locale localeForLanguageTag = it == null ? null : Locale.forLanguageTag(it);
        if (localeForLanguageTag != null) {
            return localeForLanguageTag;
        }
        String it2 = currentInputMethodSubtype.getLocale();
        Intrinsics.i(it2, "it");
        if (it2.length() <= 0) {
            it2 = null;
        }
        return it2 != null ? new Locale(it2) : null;
    }
}
