package com.google.android.libraries.navigation.internal.xa;

import android.accounts.Account;
import android.content.Context;
import android.net.Uri;
import com.google.android.libraries.navigation.internal.yc.em;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f39152b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f39151a = "files";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f39153c = "common";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Account f39154d = g.f39158b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f39155e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final em f39156f = new em();

    public f(Context context) {
        com.google.android.libraries.navigation.internal.xd.f.a(context != null, "Context cannot be null", new Object[0]);
        this.f39152b = context.getPackageName();
    }

    public final Uri a() {
        String str;
        String str2 = this.f39151a;
        String str3 = this.f39153c;
        Account account = this.f39154d;
        Account account2 = a.f39143a;
        com.google.android.libraries.navigation.internal.xd.f.a(account.type.indexOf(58) == -1, "Account type contains ':'.", new Object[0]);
        com.google.android.libraries.navigation.internal.xd.f.a(account.type.indexOf(47) == -1, "Account type contains '/'.", new Object[0]);
        com.google.android.libraries.navigation.internal.xd.f.a(account.name.indexOf(47) == -1, "Account name contains '/'.", new Object[0]);
        if (a.a(account)) {
            str = "shared";
        } else {
            str = account.type + ":" + account.name;
        }
        return new Uri.Builder().scheme("android").authority(this.f39152b).path("/" + str2 + "/" + str3 + "/" + str + "/" + this.f39155e).encodedFragment(com.google.android.libraries.navigation.internal.xd.e.a(this.f39156f.g())).build();
    }

    public final void b(String str) {
        com.google.android.libraries.navigation.internal.xd.f.a(g.f39157a.matcher(str).matches(), "Module must match [a-z]+(_[a-z]+)*: %s", str);
        com.google.android.libraries.navigation.internal.xd.f.a(!g.f39159c.contains(str), "Module name is reserved and cannot be used: %s", str);
        this.f39153c = str;
    }

    public final void c(String str) {
        if (str.startsWith("/")) {
            str = str.substring(1);
        }
        Pattern pattern = g.f39157a;
        this.f39155e = str;
    }
}
