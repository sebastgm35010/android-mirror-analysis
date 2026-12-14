package net.easyconn.carman.ec;

import android.content.Context;
import androidx.activity.result.ActivityResult;
import net.easyconn.carman.permission.c;
import net.easyconn.carman.permission.f;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PermissionCheck;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(c cVar, a.d dVar, boolean z6) {
        ActivityResult activityResultH = cVar.H();
        L.d("ProjectionPermissionRequestUtil", "isRequestOk = " + z6 + ", resultCode = " + activityResultH);
        if (!z6 || activityResultH == null) {
            dVar.onError(null);
        } else {
            dVar.a(activityResultH.getResultCode(), activityResultH.getData());
        }
    }

    public static void c(Context context, final a.d dVar) {
        final c cVar = (c) f.d(context, 20);
        cVar.K(false);
        PermissionCheck.checkEasyConnPermissions(cVar, new PermissionCheck.RequestResultListener() { // from class: q2.r0
            @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
            public final void onResult(boolean z6) {
                net.easyconn.carman.ec.b.b(cVar, dVar, z6);
            }
        });
    }
}
