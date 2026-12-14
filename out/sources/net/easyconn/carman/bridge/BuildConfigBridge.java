package net.easyconn.carman.bridge;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.common.base.h1;
import net.easyconn.carman.utils.Base64Encoder;

/* JADX INFO: loaded from: classes7.dex */
public class BuildConfigBridge implements BuildConfigBridgeInterface {
    private static final String ONLINE = "jT4R9N4R9N4R9N4R9yKH9N4R9N4R9N4R9N4R9N4R9NOmuzWn96aR5NEH9N4R9N4R9N4R9N4R9N4R9NOv0=ENUT4N6y9m0yrsFFxo0YB8W/0kW=nmF=21Tk+iTTGKjT4R9N4R9N4R9N4R9N4R9N4NJzOKe/C+TM2196aR9=omJy4sFFxm4u9d6MP86Mp86UnCW/V8W/xCF=289TEH9N4R9N4R9N4R9N4R9N4R9NOv0=3h6UnCW/xhJy2E96aR9=omJy4sFFxm4u9E6Yx84k+DuMviTF+iT/m8W/pNFRaR9N4R9N4R9N4R9N4R9N4R9u5kTnxmWM3D6M5hWzWc96aR9=omJyWdUTV1JYCo0YB8W/0kW=nmF=21Tk+iTTGKjT4R9N4R9N4R9N4R9N4R9N4NJzOKeU9oTYCc4kGs9NOaJy9E0la1FU9oTYCc4k+iWzON6zw8W/xCF=289TEH9N4R9N4R9N4R9N4R9N4R9NOv0=3h6YnmWM3D6MZNUT4N6y9m0ia1F/ocJY0K6/nnF=2o0=OcJN+iT/m8W/pNFRaR9N4R9N4R9N4R9N4R9N4R9u5kTnxiTzrNUT4N6y9m0yrsFFxiTzr8W/0kW=nmF=21Tk+iTTGKjT4R9N4R9N4R9N4R9N4R9N4NJzOKe/xmWkGs9NOaJy9E0la1F/0E6MxmWk+iWzON6zw8W/xCF=289TEH9N4R9N4R9N4R9N4R9N4R9NOv0=3h0Y0y4kGs9NOaJy9E0la1F/m8W/0kW=nmF=21Tk+iTTGKjT4R9N4R9N4R9N4R9N4R9N4NJzOKe/RveU9oTYCc4kGs9NOaJy9E0la1F/RvJY0K6/nnF=2o0=OcJN+iT/m8W/pNFRaR9N4R9N4R9N4R9N4R9N4R9u5kTnxaZkGs9NOaJy9E0la1F/RvF=2o0=OcJN+iT/m8W/pNFRaR9N4R9N4R9N4R9N4R9N4R9u5kTnxEWzBNUT4N6y9m0yrsFFxo0YnEWzB8W/0kW=nmF=21Tk+iTTxo0YBNFRaR9N4R9N4R9N4R9N4R9N4R9u5kTnxpTM3+eUOn4Ynk4M2m96aR9=omJy4sFFxo0YB8W/0kW=nmF=21Tk+iTTx8TU9c4uB1uYnCWM3ouMJNFRaR9N4R9N4R9N4R9N4R9N4R9u5kTnxa4M3E96aR9=omJy4sFFxCT/OcTYZ8W/0kW=nmF=21Tk+iTTGKjT4R9N4R9N4R9N4R9N4R9N4NJzOKe/co0YBNUT4N6y9m0yrsFFxbWzWcF=2o0=OcJN+iTTGKjT4R9N4R9N4R9N4R9N4R9N4NJzOKe/cE0/pNUT4N6y9m0yrsFFxE0/p8W/0kW=nmF=28F/0E6kGKjT4R9N4R9N4R9N4R9N4R9N4NJzOKe/vo0YO1uNGs9NOaJy9E0la1F/vo0YO1uN+iWzON6zw8W/pNFRaR9N4R9N4R9N4R9N4R9N4R9u5kTnxoWU9cJ=0m4kGs9NOaJy9E0la1FUPpTYn86F+d6M+oWzWEF=21TkGKjT4R9N4R9N4R9N4R9N4R9N4NJzOKe/Xk4M5hWM2m6zXoJYZNUT4N6y9m0yrsFFxi4N+iWzON6zw8W/xCF=2894aR9N4R9N4R9N4R9NWxjT4R9N4R9N4R";
    private static final String PRE_ONLINE = "jT4R9N4R9N4R9N4R9yKH9N4R9N4R9N4R9N4R9N4R9NOmuzWn96aR5kEH9N4R9N4R9N4R9N4R9N4R9NOv0=ENUT4N6y9m0yrsFFxE0=5o0YB8W/0kW=nmF=21Tk+iTTGKjT4R9N4R9N4R9N4R9N4R9N4NJzOKe/C+TM2196aR9=omJy4sFFxm4u9d6MP86Mp86UnCW/V8W/xCF=289TEH9N4R9N4R9N4R9N4R9N4R9NOv0=3h6UnCW/xhJy2E96aR9=omJy4sFFxm4u9E6Yx84k+DuMviTF+iT/m8W/pNFRaR9N4R9N4R9N4R9N4R9N4R9u5kTnxmWM3D6M5hWzWc96aR9=omJyWdUTV1JYCo0YB8W/0kW=nmF=21Tk+iTTGKjT4R9N4R9N4R9N4R9N4R9N4NJzOKeU9oTYCc4kGs9NOaJy9E0la1FU9oTYCc4k+iWzON6zw8W/xCF=289TEH9N4R9N4R9N4R9N4R9N4R9NOv0=3h6YnmWM3D6MZNUT4N6y9m0ia1F/ocJY0K6/nnF=2o0=OcJN+iT/m8W/pNFRaR9N4R9N4R9N4R9N4R9N4R9u5kTnxiTzrNUT4N6y9m0yrsFFxE0=5iTzr8W/0kW=nmF=21Tk+iTTGKjT4R9N4R9N4R9N4R9N4R9N4NJzOKe/xmWkGs9NOaJy9E0la1FUWk4M0E6MxmWk+iWzON6zw8W/xCF=289TEH9N4R9N4R9N4R9N4R9N4R9NOv0=3h0Y0y4kGs9NOaJy9E0la1FUWk4Mm8W/0kW=nmF=21Tk+iTTGKjT4R9N4R9N4R9N4R9N4R9N4NJzOKe/RveU9oTYCc4kGs9NOaJy9E0la1FUWk4MRvJY0K6/nnF=2o0=OcJN+iT/m8W/pNFRaR9N4R9N4R9N4R9N4R9N4R9u5kTnxaZkGs9NOaJy9E0la1FUWk4MRvF=2o0=OcJN+iT/m8W/pNFRaR9N4R9N4R9N4R9N4R9N4R9u5kTnxEWzBNUT4N6y9m0yrsFFxE0=5o0YnEWzB8W/0kW=nmF=21Tk+iTTxo0YBNFRaR9N4R9N4R9N4R9N4R9N4R9u5kTnxpTM3+eUOn4Ynk4M2m96aR9=omJy4sFFxo0YB8W/0kW=nmF=21Tk+iTTx8TU9c4uB1uYnCWM3ouMJNFRaR9N4R9N4R9N4R9N4R9N4R9u5kTnxa4M3E96aR9=omJy4sFFxE0=5CT/OcTYZ8W/0kW=nmF=21Tk+iTTGKjT4R9N4R9N4R9N4R9N4R9N4NJzOKe/co0YBNUT4N6y9m0yrsFFxE0=5bWzWcF=2o0=OcJN+iTTGKjT4R9N4R9N4R9N4R9N4R9N4NJzOKe/cE0/pNUT4N6y9m0yrsFFxE0=5E0/p8W/0kW=nmF=28F/0E6kGKjT4R9N4R9N4R9N4R9N4R9N4NJzOKe/vo0YO1uNGs9NOaJy9E0la1FUWk4Mvo0YO1uN+iWzON6zw8W/pNFRaR9N4R9N4R9N4R9N4R9N4R9u5kTnxoWU9cJ=0m4kGs9NOaJy9E0la1FUPpTYn86F+d6M+oWzWEF=21TkGKjT4R9N4R9N4R9N4R9N4R9N4NJzOKe/Xk4M5hWM2m6zXoJYZNUT4N6y9m0yrsFFxi4N+iWzON6zw8W/xCF=2894aR9N4R9N4R9N4R9NWxjT4R9N4R9N4R";
    private static final String SANDBOX = "jT4R9N4R9N4R9N4R9yKH9N4R9N4R9N4R9N4R9N4R9NOmuzWn96aR5TEH9N4R9N4R9N4R9N4R9N4R9NOv0=ENUT4N6y9m0ia1FU2o0YB8W/0kW=nmF=21Tk+iTTGKjT4R9N4R9N4R9N4R9N4R9N4NJzOKe/C+TM2196aR9=omJy4sFFxd6UnCW/xo0YB8W/0kW=nmF=289TEH9N4R9N4R9N4R9N4R9N4R9NOv0=3h6UnCW/xhJy2E96aR9=omJy4sFFxd6UnCW/xm0UWo0YB8W/0kW=nmF=289TEH9N4R9N4R9N4R9N4R9N4R9NOv0=3hJY0K6/nne/0E6kGs9NOaJy9EUTV10U9DWzWcF=2o0=OcJN+iT/m8W/pNFRaR9N4R9N4R9N4R9N4R9N4R9u5kTnxmWM3D6MZNUT4N6y9m0ia1FU2mWM3D6MZ8W/0kW=nmF=21Tk+iTTGKjT4R9N4R9N4R9N4R9N4R9N4NJzOKe/ocJY0K6/nn96aR9=omJy4sFFxd6YnmWM3D6MZ8W/0kW=nmF=21Tk+iTTGKjT4R9N4R9N4R9N4R9N4R9N4NJzOKe/2C0FGs9NOaJy9EUTV10/2C0F+iWzON6zw8W/xCF=289TEH9N4R9N4R9N4R9N4R9N4R9NOv0=3hTU9o96aR9=omJy4sFFxdWzWcTU9oF=2o0=OcJN+iT/m8W/pNFRaR9N4R9N4R9N4R9N4R9N4R9u5kTnxEWMPn96aR9=omJy4sFFxdTMxN6M3nF=2o0=OcJN+iT/m8W/pNFRaR9N4R9N4R9N4R9N4R9N4R9u5kTnxaZvxmWM3D6MZNUT4N6y9m0ia1FU2aZz9oTYCc4k+iWzON6zw8W/xCF=289TEH9N4R9N4R9N4R9N4R9N4R9NOv0=3h6iZNUT4N6y9m0ia1FU2aZk+iWzON6zw8W/xCF=289TEH9N4R9N4R9N4R9N4R9N4R9NOv0=3h0Y0+96aR9=omJy4sFFxdWzWc0Y0+F=2o0=OcJN+iT/m8W/p1WzWc9TEH9N4R9N4R9N4R9N4R9N4R9NOv0=3huYvKuvxk4M9c0=5iJNGs9NOaJy9EUTV10/0E6k+iWzON6zw8W/xCF=28F/+1JYnYukxp6MvoTY0+WkGKjT4R9N4R9N4R9N4R9N4R9N4NJzOKe/onTy4NUT4N6y9m0ia1FU2CT/OcTYZ8W/0kW=nmF=21Tk+iTTGKjT4R9N4R9N4R9N4R9N4R9N4NJzOKe/co0YBNUT4N6y9m0ia1FU2bWzWcF=2o0=OcJN+iTTGKjT4R9N4R9N4R9N4R9N4R9N4NJzOKe/cE0/pNUT4N6y9m0ia1FU2E0/p8W/0kW=nmF=28F/0E6kGKjT4R9N4R9N4R9N4R9N4R9N4NJzOKe/vo0YO1uNGs9NOaJy9EUTV10/vo0YO1uN+iWzON6zw8W/pNFRaR9N4R9N4R9N4R9N4R9N4R9u5kTnxoWU9cJ=0m4kGs9NOaJy9E0la1FUPpTYn86U9n0Uw80/n8WM0E0N+iT/mNFRaR9N4R9N4R9N4R9N4R9N4R9u5kTnxY0=5ne/0iJYnMWz9n96aR9=omJyWdUTV10/2BF=2o0=OcJN+iT/m8W/pNjT4R9N4R9N4R9N4R9ymH9N4R9N4R9N4L";

    @NonNull
    private static final String buildFlavor = "pipeSdk";
    private static BuildConfigBridgeInterface sInstance;
    private f2.c environment;
    private BuildConfigBridgeInterface mImpl;

    @NonNull
    private static f2.d environmentType = f2.d.ONLINE;

    @Nullable
    private static Boolean config_SupportTrueMirror = null;

    /* JADX INFO: renamed from: net.easyconn.carman.bridge.BuildConfigBridge$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$net$easyconn$carman$common$debug$EnvironmentType;

        static {
            int[] iArr = new int[f2.d.values().length];
            $SwitchMap$net$easyconn$carman$common$debug$EnvironmentType = iArr;
            try {
                iArr[f2.d.SANDBOX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$net$easyconn$carman$common$debug$EnvironmentType[f2.d.PRE_ONLINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$net$easyconn$carman$common$debug$EnvironmentType[f2.d.ONLINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private BuildConfigBridge() {
        try {
            this.mImpl = (BuildConfigBridgeInterface) Class.forName(String.format("%sImpl", getClass().getName())).newInstance();
        } catch (Exception unused) {
        }
    }

    public static BuildConfigBridgeInterface getImpl() {
        if (sInstance == null) {
            synchronized (BuildConfigBridge.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new BuildConfigBridge();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    public static void setConfig(@NonNull net.easyconn.carman.sdk_communication.n.a aVar) {
        throw null;
    }

    public static void setEnvironmentType(@NonNull f2.d dVar) {
        environmentType = dVar;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public String getBuildFlavor() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        return buildConfigBridgeInterface != null ? buildConfigBridgeInterface.getBuildFlavor() : buildFlavor;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public String getBuildHash() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        return buildConfigBridgeInterface != null ? buildConfigBridgeInterface.getBuildHash() : "";
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    @Deprecated
    public String getBuildType() {
        f2.c cVar = this.environment;
        return cVar != null ? cVar.a().toString() : f2.d.ONLINE.toString();
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public synchronized f2.c getEnvironment() {
        try {
            if (this.environment == null) {
                int i7 = AnonymousClass1.$SwitchMap$net$easyconn$carman$common$debug$EnvironmentType[environmentType.ordinal()];
                if (i7 == 1) {
                    this.environment = new f2.c(Base64Encoder.decode(SANDBOX));
                } else if (i7 != 2) {
                    this.environment = new f2.c(Base64Encoder.decode(ONLINE));
                } else {
                    this.environment = new f2.c(Base64Encoder.decode(PRE_ONLINE));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.environment;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public int getProjectionType() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        return buildConfigBridgeInterface != null ? buildConfigBridgeInterface.getProjectionType() : h1.SPLIT_SCREEN.f();
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public int getSdkSpeechEngine() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.getSdkSpeechEngine();
        }
        return -1;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public int getSdkSupportConnect(int i7) {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.getSdkSupportConnect(i7);
        }
        return -1;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public int getSdkSupportFunction(int i7) {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.getSdkSupportFunction(i7);
        }
        return 0;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean getSdkSupportThirdApp() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.getSdkSupportThirdApp();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public String getXProject() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        return buildConfigBridgeInterface != null ? buildConfigBridgeInterface.getXProject() : "";
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isCPlus() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.isCPlus();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isEasyRide() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.isEasyRide();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isFord() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.isFord();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isLHU() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.isLHU();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isMotoOrEasyRide() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.isMotoOrEasyRide();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isMotoTool() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.isMotoTool();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isMotorGy() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.isMotorGy();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isNeutral() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.isNeutral();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isOnlySupportMirror() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.isOnlySupportMirror();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isPipeSdk() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.isPipeSdk();
        }
        return true;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isPxcFloatMirror() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.isPxcFloatMirror();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isSdk() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.isSdk();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isSdkSupportStandardBluetoothEc() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.isSdkSupportStandardBluetoothEc();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isStand() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.isStand();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isVivo() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.isVivo();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean locationNeedAddress() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.locationNeedAddress();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public void runOnConnectDevicePermissionGrant(Runnable runnable) {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            buildConfigBridgeInterface.runOnConnectDevicePermissionGrant(runnable);
        }
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public void runOnP2PScanPermissionGrant(Runnable runnable) {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            buildConfigBridgeInterface.runOnP2PScanPermissionGrant(runnable);
        }
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean support5_0EC() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.support5_0EC();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean supportBlueToothVoice() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.supportBlueToothVoice();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean supportCircleSlideSpeech() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.supportCircleSlideSpeech();
        }
        return true;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean supportFrontMirror() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.supportFrontMirror();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean supportTrueMirrorMode() {
        Boolean bool = config_SupportTrueMirror;
        if (bool != null) {
            return bool.booleanValue();
        }
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.supportTrueMirrorMode();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean supportVerifyADB() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.supportVerifyADB();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean supportVirtualLauncher() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.supportVirtualLauncher();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean supportVmMainIcon() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.supportVmMainIcon();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean supportVmSystemNaviBar() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.supportVmSystemNaviBar();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean verifyFlavor(Integer num, String str) {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.verifyFlavor(num, str);
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean verifyFlavorByServer() {
        BuildConfigBridgeInterface buildConfigBridgeInterface = this.mImpl;
        if (buildConfigBridgeInterface != null) {
            return buildConfigBridgeInterface.verifyFlavorByServer();
        }
        return false;
    }
}
