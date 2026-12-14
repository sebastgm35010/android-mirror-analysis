package net.easyconn.carman.utils;

import net.easyconn.server.PackageService;

/* JADX INFO: loaded from: classes8.dex */
public class GoogleMapNaviPresentation implements d3.c {
    private static final int ICON_INDEX_UNDEFINED = 0;
    private static final int ICON_MAX_152 = 152;
    private static final int ICON_MAX_161 = 161;
    private static final int ICON_MAX_20 = 20;
    private static final int ICON_MAX_80 = 80;
    private static final int ICON_MAX_BLE = 19;
    private static final int ICON_MAX_PXC = 19;
    private static final String TAG = "GoogleMapNaviPresentation";
    public static boolean canStartSendBleHudInfo = false;
    public static c3.a googleMapNaviInfo = null;
    private static GoogleMapNaviPresentation instance = null;
    public static int maxNaviIconBle = 19;
    private boolean isSendPxcNavIfo = false;
    private boolean isSendBleNavIfo = false;
    private final int CHANNEL_TYPE_BLE = 1;
    private final int CHANNEL_TYPE_PXC = 2;

    private GoogleMapNaviPresentation() {
    }

    public static q3.k createNaviInfo(c3.a aVar) {
        q3.k kVar = new q3.k();
        int i7 = maxNaviIconBle;
        if (i7 >= 161) {
            kVar.i(getNaviIconType(aVar.f1827b, 161));
        } else if (i7 >= 152) {
            kVar.i(getNaviIconType(aVar.f1827b, 152));
        } else if (i7 >= 80) {
            kVar.i(getNaviIconType(aVar.f1827b, 80));
        } else {
            kVar.i(getNaviIconType(aVar.f1827b, 20));
        }
        kVar.j(aVar.f1828c);
        kVar.n(aVar.f1829d);
        kVar.l(aVar.f1830e);
        kVar.m(aVar.f1831f);
        L.e(TAG, "sendNaviInfo :   naviInfo = " + GsonUtils.toJson(kVar));
        return kVar;
    }

    public static GoogleMapNaviPresentation getInstance() {
        if (instance == null) {
            synchronized (GoogleMapNaviPresentation.class) {
                try {
                    if (instance == null) {
                        instance = new GoogleMapNaviPresentation();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }

    private int getMaxNaviInt(int i7) {
        if (i7 >= 161) {
            return 161;
        }
        if (i7 >= 152) {
            return 152;
        }
        return i7 >= 80 ? 80 : 20;
    }

    /* JADX WARN: Code duplicated, block: B:165:0x0107 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:167:0x010c A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x010e A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x0110 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:170:0x0111 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:171:0x0112 A[RETURN] */
    public static int getNaviIconType(int i7, int i8) {
        if (i8 == 161) {
            switch (i7) {
                case 0:
                case 1:
                    return 61;
                case 2:
                case 3:
                case 4:
                    return 15;
                case 5:
                case 21:
                case 32:
                case 65:
                    return 9;
                case 6:
                case 22:
                    return 2;
                case 7:
                case 23:
                    return 3;
                case 8:
                case 19:
                case 24:
                case 35:
                    return 51;
                case 9:
                case 20:
                case 25:
                case 36:
                    return 52;
                case 10:
                case 26:
                case 37:
                    return 4;
                case 11:
                case 27:
                case 38:
                    return 5;
                case 12:
                case 28:
                case 39:
                    return 6;
                case 13:
                case 29:
                case 40:
                    return 7;
                case 14:
                case 30:
                case 41:
                    return 60;
                case 15:
                case 31:
                case 42:
                    return 8;
                case 16:
                    return 157;
                case 17:
                case 33:
                    return 114;
                case 18:
                case 34:
                    return 120;
                case 43:
                    return 58;
                case 44:
                    return 158;
                case 45:
                    return 64;
                case 46:
                    return 56;
                case 47:
                    return 62;
                case 48:
                    return 54;
                case 49:
                    return 63;
                case 50:
                    return 55;
                case 51:
                    return 156;
                case 52:
                    return 79;
                case 53:
                    return 153;
                case 54:
                    return 80;
                case 55:
                    return 154;
                case 56:
                    return 77;
                case 57:
                    return 155;
                case 58:
                    return 78;
                case 59:
                    return 65;
                case 60:
                    return 57;
                case 61:
                    return 159;
                case 62:
                    return 160;
                case 63:
                    return 28;
                case 64:
                    return 161;
                default:
                    return 0;
            }
        }
        if (i8 == 152) {
            switch (i7) {
                case 0:
                case 1:
                    return 61;
                case 2:
                case 3:
                case 4:
                    return 15;
                case 5:
                case 21:
                case 32:
                case 65:
                    return 9;
                case 6:
                case 22:
                    return 2;
                case 7:
                case 23:
                    return 3;
                case 8:
                case 19:
                case 24:
                case 35:
                    return 51;
                case 9:
                case 20:
                case 25:
                case 36:
                    return 52;
                case 10:
                case 26:
                case 37:
                    return 4;
                case 11:
                case 27:
                case 38:
                    return 5;
                case 12:
                case 28:
                case 39:
                    return 6;
                case 13:
                case 29:
                case 40:
                    return 7;
                case 14:
                case 30:
                case 41:
                    return 60;
                case 15:
                case 31:
                case 42:
                    return 8;
                case 16:
                case 44:
                case 51:
                case 53:
                case 55:
                case 57:
                case 61:
                case 62:
                case 64:
                default:
                    return 0;
                case 17:
                case 33:
                    return 114;
                case 18:
                case 34:
                    return 120;
                case 43:
                    return 58;
                case 45:
                    return 64;
                case 46:
                    return 56;
                case 47:
                    return 62;
                case 48:
                    return 54;
                case 49:
                    return 63;
                case 50:
                    return 55;
                case 52:
                    return 79;
                case 54:
                    return 80;
                case 56:
                    return 77;
                case 58:
                    return 78;
                case 59:
                    return 65;
                case 60:
                    return 57;
                case 63:
                    return 28;
            }
        }
        if (i8 == 80) {
            switch (i7) {
                case 0:
                case 1:
                    return 61;
                case 2:
                case 3:
                case 4:
                    return 15;
                case 5:
                case 21:
                case 32:
                case 65:
                    return 9;
                case 6:
                case 22:
                    return 2;
                case 7:
                case 23:
                    return 3;
                case 8:
                case 17:
                case 19:
                case 24:
                case 33:
                case 35:
                    return 51;
                case 9:
                case 18:
                case 20:
                case 25:
                case 34:
                case 36:
                    return 52;
                case 10:
                case 26:
                case 37:
                    return 4;
                case 11:
                case 27:
                case 38:
                    return 5;
                case 12:
                case 28:
                case 39:
                    return 6;
                case 13:
                case 29:
                case 40:
                    return 7;
                case 14:
                case 30:
                case 41:
                    return 60;
                case 15:
                case 31:
                case 42:
                    return 8;
                case 16:
                case 51:
                case 53:
                case 55:
                case 57:
                case 61:
                case 64:
                default:
                    return 0;
                case 43:
                    return 58;
                case 44:
                    return 11;
                case 45:
                    return 64;
                case 46:
                    return 56;
                case 47:
                    return 62;
                case 48:
                    return 54;
                case 49:
                    return 63;
                case 50:
                    return 55;
                case 52:
                    return 79;
                case 54:
                    return 80;
                case 56:
                    return 77;
                case 58:
                    return 78;
                case 59:
                    return 65;
                case 60:
                    return 57;
                case 62:
                    return 12;
                case 63:
                    return 28;
            }
        }
        if (i7 != 15 && i7 != 42) {
            if (i7 == 44) {
                return 11;
            }
            if (i7 == 62) {
                return 12;
            }
            if (i7 == 65) {
                return 9;
            }
            switch (i7) {
                case 0:
                case 1:
                case 5:
                    return 9;
                case 2:
                case 3:
                case 4:
                    return 15;
                case 6:
                    return 2;
                case 7:
                    return 3;
                case 8:
                case 10:
                    return 4;
                case 9:
                case 11:
                    return 5;
                case 12:
                    return 6;
                case 13:
                    return 7;
                default:
                    switch (i7) {
                        case 17:
                        case 19:
                        case 24:
                        case 26:
                            return 4;
                        case 18:
                        case 20:
                        case 25:
                        case 27:
                            return 5;
                        case 21:
                            return 9;
                        case 22:
                            return 2;
                        case 23:
                            return 3;
                        case 28:
                            return 6;
                        case 29:
                            return 7;
                        default:
                            switch (i7) {
                                case 31:
                                    break;
                                case 32:
                                    return 9;
                                case 33:
                                case 35:
                                case 37:
                                    return 4;
                                case 34:
                                case 36:
                                case 38:
                                    return 5;
                                case 39:
                                    return 6;
                                case 40:
                                    return 7;
                                default:
                                    return 0;
                            }
                            break;
                    }
                    break;
            }
        }
        return 8;
    }

    private void sendHudByPxc(c3.a aVar) {
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
        int iR = b0VarM.R();
        if (!b0VarM.n() || aVar == null) {
            return;
        }
        L.d(TAG, "sendHudByPxc: navigationInfo = " + aVar.f1827b + "   maxNaviIconPXC:" + iR);
        j4.a0 a0Var = new j4.a0(net.easyconn.carman.common.base.x.a());
        j4.a0.a aVar2 = new j4.a0.a();
        aVar2.u(0);
        aVar2.r(getNaviIconType(aVar.f1827b, getMaxNaviInt(iR)));
        String str = aVar.f1829d;
        if (str != null) {
            if (str.getBytes().length > 94) {
                aVar2.s(aVar.f1829d.substring(0, 31));
            } else {
                aVar2.s(aVar.f1829d);
            }
        }
        aVar2.s(aVar.f1829d);
        aVar2.t(aVar.f1828c);
        aVar2.p(aVar.f1830e);
        aVar2.q(aVar.f1831f);
        a0Var.b(aVar2);
        if (a0Var.a()) {
            b0VarM.e(a0Var);
        }
    }

    public void initNavInfoInterface(boolean z6) {
        if (z6) {
            f3.b.j().e(this);
        } else {
            f3.b.j().x(this);
        }
    }

    public void isSendBleNavIfo(boolean z6) {
        this.isSendBleNavIfo = z6;
    }

    public void isSendPxcNavIfo(boolean z6) {
        this.isSendPxcNavIfo = z6;
    }

    @Override // d3.c
    public void onArrival() {
    }

    @Override // d3.c
    public void onNaviStart() {
        L.d(TAG, "onNaviStart: ");
    }

    @Override // d3.c
    public void onReceiveNavInfo(c3.a aVar) {
        if (aVar == null || !f3.b.j().n()) {
            L.d(TAG, "googleMapNaviInfo IS NULL || Navigation is not started");
            return;
        }
        googleMapNaviInfo = aVar;
        if (k1.b.c0().j0() && canStartSendBleHudInfo && net.easyconn.carman.h.c().d() == null) {
            net.easyconn.carman.h.c().t(createNaviInfo(aVar));
        }
        if (net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().n()) {
            sendHudByPxc(aVar);
        }
    }

    public void sendGPS() {
        if (h3.d.f47790k0 != 0.0d) {
            net.easyconn.carman.h.c().p(h3.d.f47792m0, h3.d.f47790k0, h3.d.f47791l0, PackageService.u0(net.easyconn.carman.common.base.x.a(), h3.d.f47790k0, h3.d.f47791l0));
        }
    }

    public void sendNaviEnd() {
        L.d(TAG, "sendNaviEnd: ");
        if (canStartSendBleHudInfo) {
            net.easyconn.carman.h.c().s();
        }
        sendHudByPxc(null);
    }

    public void sendNavigationStatus2Car(boolean z6) {
        L.d(TAG, "sendNavigationStatus2Car() isNavigation =" + z6);
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
        j4.v vVar = new j4.v(net.easyconn.carman.common.base.x.a());
        vVar.a(z6);
        b0VarM.e(vVar);
    }

    public void setCanStartSendBleHudInfo(boolean z6) {
        canStartSendBleHudInfo = z6;
    }

    public void setMaxNaviIconBle(int i7) {
        maxNaviIconBle = i7;
    }
}
