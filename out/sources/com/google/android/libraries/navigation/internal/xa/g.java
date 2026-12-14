package com.google.android.libraries.navigation.internal.xa;

import android.accounts.Account;
import com.spotify.android.appremote.api.ContentApi;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f39157a = Pattern.compile("[a-z]+(_[a-z]+)*");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Account f39158b = a.f39143a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set f39159c = Collections.unmodifiableSet(new HashSet(Arrays.asList(ContentApi.ContentType.DEFAULT, "unused", "special", "reserved", "shared", "virtual", "managed")));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set f39160d = Collections.unmodifiableSet(new HashSet(Arrays.asList("files", "cache", "managed", "directboot-files", "directboot-cache", "external")));
}
