package com.google.android.libraries.navigation.internal.ye;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class m extends ac {
    public m(Class cls) {
        super("group_by", cls, true);
    }

    @Override // com.google.android.libraries.navigation.internal.ye.ac
    public final void a(Iterator it, ab abVar) {
        if (it.hasNext()) {
            Object next = it.next();
            if (!it.hasNext()) {
                abVar.a(this.f40244a, next);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            sb.append(next);
            do {
                sb.append(',');
                sb.append(it.next());
            } while (it.hasNext());
            String str = this.f40244a;
            sb.append(']');
            abVar.a(str, sb.toString());
        }
    }
}
