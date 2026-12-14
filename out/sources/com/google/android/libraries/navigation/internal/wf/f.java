package com.google.android.libraries.navigation.internal.wf;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
final class f extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f38482a;

    public f(g gVar) {
        this.f38482a = gVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        byte b7;
        com.google.android.libraries.navigation.internal.ir.a aVar;
        switch (intent.getAction()) {
            case "com.google.android.libraries.navigation.EVENT_TRACK_STOP_RECORDING":
                b7 = 2;
                break;
            case "com.google.android.libraries.navigation.EVENT_TRACK_START_RECORDING":
                b7 = 1;
                break;
            case "com.google.android.libraries.navigation.EVENT_TRACK_HANDSHAKE_DRIVER":
                b7 = 0;
                break;
            case "com.google.android.libraries.navigation.EVENT_TRACK_COLLECT_DUMP":
                b7 = 3;
                break;
            default:
                b7 = -1;
                break;
        }
        if (b7 == 0) {
            this.f38482a.f38551e = true;
            g gVar = this.f38482a;
            gVar.f38548b.sendBroadcast(gVar.b("com.google.android.libraries.navigation.EVENT_TRACK_HANDSHAKE_NAV"));
            return;
        }
        if (b7 == 1) {
            int intExtra = intent.getIntExtra("RECORDING_LIMIT_EXTRA", 1);
            if (intExtra != 2) {
                aVar = intExtra != 3 ? com.google.android.libraries.navigation.internal.ir.a.DEFAULT : com.google.android.libraries.navigation.internal.ir.a.HUGE;
            } else {
                aVar = com.google.android.libraries.navigation.internal.ir.a.SMALL;
            }
            this.f38482a.f38547a.d(aVar);
            this.f38482a.f38547a.g(3);
            return;
        }
        if (b7 == 2) {
            this.f38482a.f38547a.g(1);
        } else {
            if (b7 != 3) {
                return;
            }
            final g gVar2 = this.f38482a;
            gVar2.f38549c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wf.e
                @Override // java.lang.Runnable
                public final void run() {
                    g gVar3 = gVar2;
                    File fileA = gVar3.f38553g.a(gVar3.f38547a.b());
                    if (fileA == null) {
                        gVar3.f38548b.sendBroadcast(gVar3.b("com.google.android.libraries.navigation.EVENT_TRACK_DUMP_COLLECTED_FAILURE"));
                        return;
                    }
                    Intent intentB = gVar3.b("com.google.android.libraries.navigation.EVENT_TRACK_DUMP_COLLECTED");
                    intentB.putExtra("filePath", fileA.getAbsolutePath());
                    gVar3.f38548b.sendBroadcast(intentB);
                }
            });
        }
    }
}
