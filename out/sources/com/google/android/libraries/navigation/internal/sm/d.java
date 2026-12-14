package com.google.android.libraries.navigation.internal.sm;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.media.AudioManager;
import android.os.Build;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.libraries.navigation.internal.abb.ln;
import com.google.android.libraries.navigation.internal.aef.bc;
import com.google.android.libraries.navigation.internal.sh.ak;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.yv.aw;
import com.google.android.libraries.navigation.internal.yv.ay;
import com.google.android.libraries.navigation.internal.yv.ba;
import com.google.android.libraries.navigation.internal.yv.bd;
import com.google.android.libraries.navigation.internal.yv.cv;
import com.google.android.libraries.navigation.internal.yv.cx;

/* JADX INFO: loaded from: classes4.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.d f35719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gc.d f35720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f35721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rp.k f35722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.au.k f35723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gk.q f35724f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final an f35725g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final aw f35726h = (aw) bd.f41503a.q();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ay.c f35727i;

    public d(com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.gc.d dVar2, Context context, com.google.android.libraries.navigation.internal.rp.k kVar, com.google.android.libraries.navigation.internal.au.k kVar2, com.google.android.libraries.navigation.internal.ay.c cVar, com.google.android.libraries.navigation.internal.gk.q qVar, an anVar) {
        this.f35719a = dVar;
        this.f35720b = dVar2;
        this.f35721c = context;
        this.f35722d = kVar;
        this.f35723e = kVar2;
        this.f35727i = cVar;
        this.f35724f = qVar;
        this.f35725g = anVar;
    }

    private static int b(int i7) {
        com.google.android.libraries.navigation.internal.rp.l lVar = com.google.android.libraries.navigation.internal.rp.l.UNMUTED;
        if (i7 == 0) {
            throw null;
        }
        int i8 = i7 - 1;
        if (i8 == 0) {
            return ay.f41482a;
        }
        if (i8 == 1) {
            return ay.f41483b;
        }
        if (i8 == 2) {
            return ay.f41484c;
        }
        if (i8 != 3) {
            return i8 != 4 ? ay.f41482a : ay.f41486e;
        }
        return ay.f41485d;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:103:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:106:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:10:0x002f  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    /* JADX WARN: Code duplicated, block: B:15:0x004c  */
    /* JADX WARN: Code duplicated, block: B:169:0x030e  */
    /* JADX WARN: Code duplicated, block: B:171:0x0316  */
    /* JADX WARN: Code duplicated, block: B:174:0x0321  */
    /* JADX WARN: Code duplicated, block: B:176:0x0333  */
    /* JADX WARN: Code duplicated, block: B:179:0x033c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0055  */
    /* JADX WARN: Code duplicated, block: B:194:0x0379  */
    /* JADX WARN: Code duplicated, block: B:196:0x0381  */
    /* JADX WARN: Code duplicated, block: B:199:0x038c  */
    /* JADX WARN: Code duplicated, block: B:201:0x039e  */
    /* JADX WARN: Code duplicated, block: B:204:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:264:0x0522  */
    /* JADX WARN: Code duplicated, block: B:265:0x0523  */
    /* JADX WARN: Code duplicated, block: B:266:0x0524  */
    /* JADX WARN: Code duplicated, block: B:267:0x0525  */
    /* JADX WARN: Code duplicated, block: B:268:0x0526  */
    /* JADX WARN: Code duplicated, block: B:269:0x0527  */
    /* JADX WARN: Code duplicated, block: B:270:0x0528  */
    /* JADX WARN: Code duplicated, block: B:271:0x0529  */
    /* JADX WARN: Code duplicated, block: B:272:0x052a  */
    /* JADX WARN: Code duplicated, block: B:273:0x052b  */
    /* JADX WARN: Code duplicated, block: B:274:0x052c  */
    /* JADX WARN: Code duplicated, block: B:275:0x052d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0083  */
    /* JADX WARN: Code duplicated, block: B:30:0x008e  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:73:0x014c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0154  */
    /* JADX WARN: Code duplicated, block: B:78:0x015f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0170  */
    /* JADX WARN: Code duplicated, block: B:83:0x0179  */
    /* JADX WARN: Code duplicated, block: B:84:0x0181  */
    /* JADX WARN: Code duplicated, block: B:85:0x0182  */
    /* JADX WARN: Code duplicated, block: B:8:0x0027  */
    final cv a(com.google.android.libraries.navigation.internal.dd.c cVar) {
        bd bdVar;
        int i7;
        aw awVar;
        bd bdVar2;
        bd bdVar3;
        int i8;
        aw awVar2;
        bd bdVar4;
        bd bdVar5;
        int i9;
        aw awVar3;
        bd bdVar6;
        int i10;
        bd bdVar7;
        int i11;
        aw awVar4;
        bd bdVar8;
        int i12;
        bd bdVar9;
        int i13;
        aw awVar5;
        bd bdVar10;
        int i14;
        bd bdVar11;
        int i15;
        aw awVar6;
        bd bdVar12;
        int i16;
        bd bdVar13;
        int i17;
        aw awVar7;
        bd bdVar14;
        bd bdVar15 = bd.f41503a;
        aw awVar8 = (aw) bdVar15.q();
        int iB = b(cVar.f22428a);
        bd bdVar16 = (bd) this.f35726h.f15117b;
        if ((bdVar16.f41505b & 64) == 0) {
            if (!awVar8.f15117b.G()) {
                awVar8.x();
            }
            bdVar = (bd) awVar8.f15117b;
            i7 = iB - 1;
            if (iB != 0) {
                throw null;
            }
            bdVar.f41512i = i7;
            bdVar.f41505b |= 64;
            awVar = this.f35726h;
            if (!awVar.f15117b.G()) {
                awVar.x();
            }
            bdVar2 = (bd) awVar.f15117b;
            if (iB != 0) {
                throw null;
            }
            bdVar2.f41512i = i7;
            bdVar2.f41505b |= 64;
        } else {
            int iA = ay.a(bdVar16.f41512i);
            if (iA == 0) {
                iA = ay.f41482a;
            }
            if (iA != iB) {
                if (!awVar8.f15117b.G()) {
                    awVar8.x();
                }
                bdVar = (bd) awVar8.f15117b;
                i7 = iB - 1;
                if (iB != 0) {
                    throw null;
                }
                bdVar.f41512i = i7;
                bdVar.f41505b |= 64;
                awVar = this.f35726h;
                if (!awVar.f15117b.G()) {
                    awVar.x();
                }
                bdVar2 = (bd) awVar.f15117b;
                if (iB != 0) {
                    throw null;
                }
                bdVar2.f41512i = i7;
                bdVar2.f41505b |= 64;
            }
        }
        int iB2 = b(cVar.f22429b);
        bd bdVar17 = (bd) this.f35726h.f15117b;
        if ((bdVar17.f41505b & 128) == 0) {
            if (!awVar8.f15117b.G()) {
                awVar8.x();
            }
            bdVar3 = (bd) awVar8.f15117b;
            i8 = iB2 - 1;
            if (iB2 != 0) {
                throw null;
            }
            bdVar3.f41513j = i8;
            bdVar3.f41505b |= 128;
            awVar2 = this.f35726h;
            if (!awVar2.f15117b.G()) {
                awVar2.x();
            }
            bdVar4 = (bd) awVar2.f15117b;
            if (iB2 != 0) {
                throw null;
            }
            bdVar4.f41513j = i8;
            bdVar4.f41505b |= 128;
        } else {
            int iA2 = ay.a(bdVar17.f41513j);
            if (iA2 == 0) {
                iA2 = ay.f41482a;
            }
            if (iA2 != iB2) {
                if (!awVar8.f15117b.G()) {
                    awVar8.x();
                }
                bdVar3 = (bd) awVar8.f15117b;
                i8 = iB2 - 1;
                if (iB2 != 0) {
                    throw null;
                }
                bdVar3.f41513j = i8;
                bdVar3.f41505b |= 128;
                awVar2 = this.f35726h;
                if (!awVar2.f15117b.G()) {
                    awVar2.x();
                }
                bdVar4 = (bd) awVar2.f15117b;
                if (iB2 != 0) {
                    throw null;
                }
                bdVar4.f41513j = i8;
                bdVar4.f41505b |= 128;
            }
        }
        int iB3 = b(cVar.f22430c);
        bd bdVar18 = (bd) this.f35726h.f15117b;
        if ((bdVar18.f41505b & 256) == 0) {
            if (!awVar8.f15117b.G()) {
                awVar8.x();
            }
            bdVar5 = (bd) awVar8.f15117b;
            i9 = iB3 - 1;
            if (iB3 != 0) {
                throw null;
            }
            bdVar5.f41514k = i9;
            bdVar5.f41505b |= 256;
            awVar3 = this.f35726h;
            if (!awVar3.f15117b.G()) {
                awVar3.x();
            }
            bdVar6 = (bd) awVar3.f15117b;
            if (iB3 != 0) {
                throw null;
            }
            bdVar6.f41514k = i9;
            bdVar6.f41505b |= 256;
        } else {
            int iA3 = ay.a(bdVar18.f41514k);
            if (iA3 == 0) {
                iA3 = ay.f41482a;
            }
            if (iA3 != iB3) {
                if (!awVar8.f15117b.G()) {
                    awVar8.x();
                }
                bdVar5 = (bd) awVar8.f15117b;
                i9 = iB3 - 1;
                if (iB3 != 0) {
                    throw null;
                }
                bdVar5.f41514k = i9;
                bdVar5.f41505b |= 256;
                awVar3 = this.f35726h;
                if (!awVar3.f15117b.G()) {
                    awVar3.x();
                }
                bdVar6 = (bd) awVar3.f15117b;
                if (iB3 != 0) {
                    throw null;
                }
                bdVar6.f41514k = i9;
                bdVar6.f41505b |= 256;
            }
        }
        Intent intentA = com.google.android.libraries.navigation.internal.gc.a.a(this.f35721c);
        if (intentA != null) {
            int intExtra = intentA.getIntExtra("plugged", -1);
            if (intExtra == 1) {
                i16 = bc.f16457b;
            } else if (intExtra == 2) {
                i16 = bc.f16458c;
            } else if (intExtra != 4) {
                i16 = (Build.VERSION.SDK_INT < 33 || intExtra != 8) ? bc.f16456a : bc.f16460e;
            } else {
                i16 = bc.f16459d;
            }
            bd bdVar19 = (bd) this.f35726h.f15117b;
            if ((bdVar19.f41505b & 1) == 0) {
                if (!awVar8.f15117b.G()) {
                    awVar8.x();
                }
                bdVar13 = (bd) awVar8.f15117b;
                i17 = i16 - 1;
                if (i16 != 0) {
                    throw null;
                }
                bdVar13.f41506c = i17;
                bdVar13.f41505b |= 1;
                awVar7 = this.f35726h;
                if (!awVar7.f15117b.G()) {
                    awVar7.x();
                }
                bdVar14 = (bd) awVar7.f15117b;
                if (i16 != 0) {
                    throw null;
                }
                bdVar14.f41506c = i17;
                bdVar14.f41505b |= 1;
            } else {
                int iA4 = bc.a(bdVar19.f41506c);
                if (iA4 == 0) {
                    iA4 = bc.f16456a;
                }
                if (iA4 != i16) {
                    if (!awVar8.f15117b.G()) {
                        awVar8.x();
                    }
                    bdVar13 = (bd) awVar8.f15117b;
                    i17 = i16 - 1;
                    if (i16 != 0) {
                        throw null;
                    }
                    bdVar13.f41506c = i17;
                    bdVar13.f41505b |= 1;
                    awVar7 = this.f35726h;
                    if (!awVar7.f15117b.G()) {
                        awVar7.x();
                    }
                    bdVar14 = (bd) awVar7.f15117b;
                    if (i16 != 0) {
                        throw null;
                    }
                    bdVar14.f41506c = i17;
                    bdVar14.f41505b |= 1;
                }
            }
        }
        if (this.f35720b.d()) {
            com.google.android.libraries.navigation.internal.gc.c cVarA = this.f35720b.a();
            if (cVarA == null || (i10 = cVarA.f24730b) == 0) {
                i10 = ln.f9338a;
            }
        } else {
            i10 = ln.f9339b;
        }
        bd bdVar20 = (bd) this.f35726h.f15117b;
        if ((bdVar20.f41505b & 2) == 0) {
            if (!awVar8.f15117b.G()) {
                awVar8.x();
            }
            bdVar7 = (bd) awVar8.f15117b;
            i11 = i10 - 1;
            if (i10 != 0) {
                throw null;
            }
            bdVar7.f41507d = i11;
            bdVar7.f41505b |= 2;
            awVar4 = this.f35726h;
            if (!awVar4.f15117b.G()) {
                awVar4.x();
            }
            bdVar8 = (bd) awVar4.f15117b;
            if (i10 != 0) {
                throw null;
            }
            bdVar8.f41507d = i11;
            bdVar8.f41505b |= 2;
        } else {
            int iB4 = ln.b(bdVar20.f41507d);
            if (iB4 == 0) {
                iB4 = ln.f9338a;
            }
            if (iB4 != i10) {
                if (!awVar8.f15117b.G()) {
                    awVar8.x();
                }
                bdVar7 = (bd) awVar8.f15117b;
                i11 = i10 - 1;
                if (i10 != 0) {
                    throw null;
                }
                bdVar7.f41507d = i11;
                bdVar7.f41505b |= 2;
                awVar4 = this.f35726h;
                if (!awVar4.f15117b.G()) {
                    awVar4.x();
                }
                bdVar8 = (bd) awVar4.f15117b;
                if (i10 != 0) {
                    throw null;
                }
                bdVar8.f41507d = i11;
                bdVar8.f41505b |= 2;
            }
        }
        AudioManager audioManager = (AudioManager) this.f35721c.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        if (streamMaxVolume > 0) {
            int streamVolume = audioManager.getStreamVolume(3) * 100;
            bd bdVar21 = (bd) this.f35726h.f15117b;
            int i18 = streamVolume / streamMaxVolume;
            if ((bdVar21.f41505b & 4) == 0 || bdVar21.f41508e != i18) {
                if (!awVar8.f15117b.G()) {
                    awVar8.x();
                }
                bd bdVar22 = (bd) awVar8.f15117b;
                bdVar22.f41505b |= 4;
                bdVar22.f41508e = i18;
                aw awVar9 = this.f35726h;
                if (!awVar9.f15117b.G()) {
                    awVar9.x();
                }
                bd bdVar23 = (bd) awVar9.f15117b;
                bdVar23.f41505b = 4 | bdVar23.f41505b;
                bdVar23.f41508e = i18;
            }
        }
        boolean zIsWiredHeadsetOn = audioManager.isWiredHeadsetOn();
        bd bdVar24 = (bd) this.f35726h.f15117b;
        if ((bdVar24.f41505b & 8) == 0 || bdVar24.f41509f != zIsWiredHeadsetOn) {
            if (!awVar8.f15117b.G()) {
                awVar8.x();
            }
            bd bdVar25 = (bd) awVar8.f15117b;
            bdVar25.f41505b |= 8;
            bdVar25.f41509f = zIsWiredHeadsetOn;
            aw awVar10 = this.f35726h;
            if (!awVar10.f15117b.G()) {
                awVar10.x();
            }
            bd bdVar26 = (bd) awVar10.f15117b;
            bdVar26.f41505b = 8 | bdVar26.f41505b;
            bdVar26.f41509f = zIsWiredHeadsetOn;
        }
        boolean z6 = audioManager.isBluetoothScoOn() || audioManager.isBluetoothA2dpOn();
        bd bdVar27 = (bd) this.f35726h.f15117b;
        if ((bdVar27.f41505b & 16) == 0 || bdVar27.f41510g != z6) {
            if (!awVar8.f15117b.G()) {
                awVar8.x();
            }
            bd bdVar28 = (bd) awVar8.f15117b;
            bdVar28.f41505b |= 16;
            bdVar28.f41510g = z6;
            aw awVar11 = this.f35726h;
            if (!awVar11.f15117b.G()) {
                awVar11.x();
            }
            bd bdVar29 = (bd) awVar11.f15117b;
            bdVar29.f41505b |= 16;
            bdVar29.f41510g = z6;
        }
        Configuration configuration = this.f35721c.getResources().getConfiguration();
        if (configuration.smallestScreenWidthDp >= 600) {
            i12 = configuration.screenWidthDp > configuration.screenHeightDp ? com.google.android.libraries.navigation.internal.yv.bc.f41501e : com.google.android.libraries.navigation.internal.yv.bc.f41500d;
        } else {
            i12 = configuration.screenWidthDp > configuration.screenHeightDp ? com.google.android.libraries.navigation.internal.yv.bc.f41499c : com.google.android.libraries.navigation.internal.yv.bc.f41498b;
        }
        bd bdVar30 = (bd) this.f35726h.f15117b;
        if ((bdVar30.f41505b & 32) == 0) {
            if (!awVar8.f15117b.G()) {
                awVar8.x();
            }
            bdVar9 = (bd) awVar8.f15117b;
            i13 = i12 - 1;
            if (i12 != 0) {
                throw null;
            }
            bdVar9.f41511h = i13;
            bdVar9.f41505b |= 32;
            awVar5 = this.f35726h;
            if (!awVar5.f15117b.G()) {
                awVar5.x();
            }
            bdVar10 = (bd) awVar5.f15117b;
            if (i12 != 0) {
                throw null;
            }
            bdVar10.f41511h = i13;
            bdVar10.f41505b |= 32;
        } else {
            int iA5 = com.google.android.libraries.navigation.internal.yv.bc.a(bdVar30.f41511h);
            if (iA5 == 0) {
                iA5 = com.google.android.libraries.navigation.internal.yv.bc.f41497a;
            }
            if (iA5 != i12) {
                if (!awVar8.f15117b.G()) {
                    awVar8.x();
                }
                bdVar9 = (bd) awVar8.f15117b;
                i13 = i12 - 1;
                if (i12 != 0) {
                    throw null;
                }
                bdVar9.f41511h = i13;
                bdVar9.f41505b |= 32;
                awVar5 = this.f35726h;
                if (!awVar5.f15117b.G()) {
                    awVar5.x();
                }
                bdVar10 = (bd) awVar5.f15117b;
                if (i12 != 0) {
                    throw null;
                }
                bdVar10.f41511h = i13;
                bdVar10.f41505b |= 32;
            }
        }
        com.google.android.libraries.navigation.internal.rp.l lVarA = this.f35722d.a();
        com.google.android.libraries.navigation.internal.rp.l lVar = com.google.android.libraries.navigation.internal.rp.l.UNMUTED;
        int iOrdinal = lVarA.ordinal();
        if (iOrdinal == 0) {
            i14 = ba.f41492b;
        } else if (iOrdinal != 1) {
            i14 = iOrdinal != 2 ? ba.f41491a : ba.f41494d;
        } else {
            i14 = ba.f41493c;
        }
        bd bdVar31 = (bd) this.f35726h.f15117b;
        if ((bdVar31.f41505b & 512) == 0) {
            if (!awVar8.f15117b.G()) {
                awVar8.x();
            }
            bdVar11 = (bd) awVar8.f15117b;
            i15 = i14 - 1;
            if (i14 != 0) {
                throw null;
            }
            bdVar11.f41515l = i15;
            bdVar11.f41505b |= 512;
            awVar6 = this.f35726h;
            if (!awVar6.f15117b.G()) {
                awVar6.x();
            }
            bdVar12 = (bd) awVar6.f15117b;
            if (i14 != 0) {
                throw null;
            }
            bdVar12.f41515l = i15;
            bdVar12.f41505b |= 512;
        } else {
            int iA6 = ba.a(bdVar31.f41515l);
            if (iA6 == 0) {
                iA6 = ba.f41491a;
            }
            if (iA6 != i14) {
                if (!awVar8.f15117b.G()) {
                    awVar8.x();
                }
                bdVar11 = (bd) awVar8.f15117b;
                i15 = i14 - 1;
                if (i14 != 0) {
                    throw null;
                }
                bdVar11.f41515l = i15;
                bdVar11.f41505b |= 512;
                awVar6 = this.f35726h;
                if (!awVar6.f15117b.G()) {
                    awVar6.x();
                }
                bdVar12 = (bd) awVar6.f15117b;
                if (i14 != 0) {
                    throw null;
                }
                bdVar12.f41515l = i15;
                bdVar12.f41505b |= 512;
            }
        }
        boolean zX = this.f35719a.x(com.google.android.libraries.navigation.internal.hi.y.aa, false);
        bd bdVar32 = (bd) this.f35726h.f15117b;
        if ((bdVar32.f41505b & 1024) == 0 || bdVar32.f41516m != zX) {
            if (!awVar8.f15117b.G()) {
                awVar8.x();
            }
            bd bdVar33 = (bd) awVar8.f15117b;
            bdVar33.f41505b |= 1024;
            bdVar33.f41516m = zX;
            aw awVar12 = this.f35726h;
            if (!awVar12.f15117b.G()) {
                awVar12.x();
            }
            bd bdVar34 = (bd) awVar12.f15117b;
            bdVar34.f41505b |= 1024;
            bdVar34.f41516m = zX;
        }
        boolean zA = this.f35723e.a().a();
        bd bdVar35 = (bd) this.f35726h.f15117b;
        if ((bdVar35.f41505b & 2048) == 0 || bdVar35.f41517n != zA) {
            if (!awVar8.f15117b.G()) {
                awVar8.x();
            }
            bd bdVar36 = (bd) awVar8.f15117b;
            bdVar36.f41505b |= 2048;
            bdVar36.f41517n = zA;
            aw awVar13 = this.f35726h;
            if (!awVar13.f15117b.G()) {
                awVar13.x();
            }
            bd bdVar37 = (bd) awVar13.f15117b;
            bdVar37.f41505b |= 2048;
            bdVar37.f41517n = zA;
            if (zA && this.f35724f.H()) {
                an anVarA = com.google.android.libraries.navigation.internal.ay.c.a();
                com.google.android.libraries.navigation.internal.yu.j jVar = (com.google.android.libraries.navigation.internal.yu.j) com.google.android.libraries.navigation.internal.yu.m.f41402a.q();
                int iA7 = com.google.android.libraries.navigation.internal.yu.l.a(((com.google.android.libraries.navigation.internal.yu.m) anVarA.c()).f41405c);
                if (iA7 == 0) {
                    iA7 = com.google.android.libraries.navigation.internal.yu.l.f41394a;
                }
                if (!jVar.f15117b.G()) {
                    jVar.x();
                }
                com.google.android.libraries.navigation.internal.yu.m mVar = (com.google.android.libraries.navigation.internal.yu.m) jVar.f15117b;
                int i19 = iA7 - 1;
                if (iA7 == 0) {
                    throw null;
                }
                mVar.f41405c = i19;
                mVar.f41404b |= 1;
                if (!awVar8.f15117b.G()) {
                    awVar8.x();
                }
                bd bdVar38 = (bd) awVar8.f15117b;
                com.google.android.libraries.navigation.internal.yu.m mVar2 = (com.google.android.libraries.navigation.internal.yu.m) jVar.v();
                mVar2.getClass();
                bdVar38.f41518o = mVar2;
                bdVar38.f41505b |= 4096;
            }
        }
        if (this.f35725g.g()) {
            boolean zA2 = ((ak) this.f35725g.c()).a();
            bd bdVar39 = (bd) this.f35726h.f15117b;
            if ((bdVar39.f41505b & 8192) == 0 || bdVar39.f41519p != zA2) {
                if (!awVar8.f15117b.G()) {
                    awVar8.x();
                }
                bd bdVar40 = (bd) awVar8.f15117b;
                bdVar40.f41505b |= 8192;
                bdVar40.f41519p = zA2;
                aw awVar14 = this.f35726h;
                if (!awVar14.f15117b.G()) {
                    awVar14.x();
                }
                bd bdVar41 = (bd) awVar14.f15117b;
                bdVar41.f41505b |= 8192;
                bdVar41.f41519p = zA2;
            }
        }
        bd bdVar42 = (bd) awVar8.v();
        if (bdVar42.equals(bdVar15)) {
            return null;
        }
        cv cvVar = (cv) cx.f41661a.q();
        if (!cvVar.f15117b.G()) {
            cvVar.x();
        }
        cx cxVar = (cx) cvVar.f15117b;
        cxVar.f41665d = bdVar42;
        cxVar.f41664c = 18;
        return cvVar;
    }
}
