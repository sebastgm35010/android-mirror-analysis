package com.google.android.libraries.navigation.internal.hs;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import com.google.android.libraries.navigation.internal.acr.e;
import com.google.android.libraries.navigation.internal.acr.f;
import com.google.android.libraries.navigation.internal.adh.x;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static Intent a(f fVar) {
        Intent intent = new Intent();
        if ((fVar.f14607b & 1) != 0) {
            intent.setAction(fVar.f14608c);
        }
        if ((fVar.f14607b & 2) != 0) {
            intent.setData(Uri.parse(fVar.f14609d));
        }
        if ((fVar.f14607b & 4) != 0) {
            intent.setComponent(ComponentName.unflattenFromString(fVar.f14610e));
        }
        if ((fVar.f14607b & 8) != 0) {
            intent.setFlags(fVar.f14611f);
        }
        if (fVar.f14612g.size() > 0) {
            for (e eVar : fVar.f14612g) {
                int i7 = eVar.f14601b;
                if (i7 == 2) {
                    intent.putExtra(eVar.f14603d, (String) eVar.f14602c);
                } else if (i7 == 3) {
                    intent.putExtra(eVar.f14603d, ((x) eVar.f14602c).B());
                } else if (i7 == 4) {
                    intent.putExtra(eVar.f14603d, ((Integer) eVar.f14602c).intValue());
                } else if (i7 == 5) {
                    intent.putExtra(eVar.f14603d, i7 == 5 ? ((Boolean) eVar.f14602c).booleanValue() : false);
                }
            }
        }
        return intent;
    }
}
