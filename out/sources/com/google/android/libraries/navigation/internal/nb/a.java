package com.google.android.libraries.navigation.internal.nb;

import java.util.logging.Level;
import kotlin.jvm.JvmField;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends Level {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @JvmField
    public static final a f29224a = new a(Level.SEVERE.intValue() + 100);

    private a(int i7) {
        super("DEBUG_FATAL", i7);
    }
}
