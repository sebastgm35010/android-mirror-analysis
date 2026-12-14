package com.carbit.carboxcore.core.system.pm;

import android.content.ComponentName;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ConfigurationInfo;
import android.content.pm.FeatureInfo;
import android.content.pm.InstrumentationInfo;
import android.content.pm.PackageParser;
import android.content.pm.PermissionGroupInfo;
import android.content.pm.PermissionInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.entity.pm.InstallOption;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class BPackage implements Parcelable {
    public static final Parcelable.Creator<BPackage> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final ArrayList<ILil> f1027O8oO888;

    /* JADX INFO: renamed from: OO〇8, reason: contains not printable characters */
    public final Bundle f1028OO8;
    public final int Oo;
    public final ArrayList<lLi1LL> Oo0;
    public final ArrayList<ConfigurationInfo> OoO08o;

    /* JADX INFO: renamed from: O〇0O8Oo, reason: contains not printable characters */
    public final ArrayList<FeatureInfo> f1029O0O8Oo;

    /* JADX INFO: renamed from: O〇80Oo0O, reason: contains not printable characters */
    public final String f1030O80Oo0O;

    /* JADX INFO: renamed from: O〇8O08OOo, reason: contains not printable characters */
    public InstallOption f1031O8O08OOo;

    /* JADX INFO: renamed from: O〇o8ooOo〇, reason: contains not printable characters */
    public final ArrayList<String> f1032Oo8ooOo;

    /* JADX INFO: renamed from: O〇〇〇o, reason: contains not printable characters */
    public final ArrayList<String> f1033Oo;

    /* JADX INFO: renamed from: o0o8〇, reason: contains not printable characters */
    public final String f1034o0o8;
    public String o8o0;

    /* JADX INFO: renamed from: oo0〇OO〇O8, reason: contains not printable characters */
    public BPackageSettings f1035oo0OOO8;

    /* JADX INFO: renamed from: o〇0〇8o〇, reason: contains not printable characters */
    public final int f1036o08o;

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public SigningDetails f103700oOOo;

    /* JADX INFO: renamed from: 〇8〇0, reason: contains not printable characters */
    public final int f103880;

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public final ArrayList<iILLL1> f1039O;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final ArrayList<IiL> f1040O8;

    /* JADX INFO: renamed from: 〇O8O00oo〇, reason: contains not printable characters */
    public ApplicationInfo f1041O8O00oo;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final ArrayList<ILil> f1042Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public final ArrayList<L11I> f1043o0o0;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public final ArrayList<IL> f1044oO;

    /* JADX INFO: renamed from: 〇oO00O, reason: contains not printable characters */
    public final String f1045oO00O;

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public ArrayList<String> f1046o0O0O;

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public final Signature[] f1047;

    public static class ActivityIntentInfo extends IntentInfo {

        /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
        public ILil f1048o0O0O;

        public ActivityIntentInfo(PackageParser.IntentInfo intentInfo) {
            super(intentInfo);
        }

        public ActivityIntentInfo(IntentInfo intentInfo) {
            super(intentInfo);
        }
    }

    public static class I1I<II extends IntentInfo> {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public BPackage f1049O8oO888;

        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public final String f1050O8;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public ArrayList<II> f1051Ooo;

        /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
        public final Bundle f1052o0o0;

        /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
        public ComponentName f1053oO;

        public I1I(PackageParser.Component<?> component) {
            this.f1050O8 = component.className;
            this.f1052o0o0 = component.metaData;
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public ComponentName m962O8oO888() {
            ComponentName componentName = this.f1053oO;
            if (componentName != null) {
                return componentName;
            }
            if (this.f1050O8 != null) {
                this.f1053oO = new ComponentName(this.f1049O8oO888.f1030O80Oo0O, this.f1050O8);
            }
            return this.f1053oO;
        }

        public I1I(Parcel parcel) {
            this.f1050O8 = parcel.readString();
            this.f1052o0o0 = parcel.readBundle(Bundle.class.getClassLoader());
        }
    }

    public class IL1Iii implements Parcelable.Creator<BPackage> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BPackage createFromParcel(Parcel parcel) {
            return new BPackage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BPackage[] newArray(int i7) {
            return new BPackage[i7];
        }
    }

    public static final class ILil extends I1I<ActivityIntentInfo> {
        public final ActivityInfo Oo0;

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public ILil(PackageParser.Activity activity) {
            super((PackageParser.Component<?>) activity);
            this.Oo0 = activity.info;
            ArrayList arrayList = activity.intents;
            if (arrayList != null) {
                this.f1051Ooo = new ArrayList<>(arrayList.size());
                Iterator it = activity.intents.iterator();
                while (it.hasNext()) {
                    this.f1051Ooo.add(new ActivityIntentInfo((PackageParser.IntentInfo) it.next()));
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public ILil(Parcel parcel) {
            super(parcel);
            this.Oo0 = (ActivityInfo) parcel.readParcelable(ActivityInfo.class.getClassLoader());
            int i7 = parcel.readInt();
            this.f1051Ooo = new ArrayList<>(i7);
            while (true) {
                int i8 = i7 - 1;
                if (i7 <= 0) {
                    return;
                }
                this.f1051Ooo.add(new ActivityIntentInfo((IntentInfo) parcel.readParcelable(BPackage.class.getClassLoader())));
                i7 = i8;
            }
        }
    }

    public static class IntentInfo implements Parcelable {
        public static final Parcelable.Creator<IntentInfo> CREATOR = new IL1Iii();

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final IntentFilter f1054O8oO888;
        public final int Oo0;

        /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
        public final int f1055O;

        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public final int f1056O8;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public final boolean f1057Ooo;

        /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
        public final String f1058o0o0;

        /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
        public final int f1059oO;

        public class IL1Iii implements Parcelable.Creator<IntentInfo> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public IntentInfo createFromParcel(Parcel parcel) {
                return new IntentInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public IntentInfo[] newArray(int i7) {
                return new IntentInfo[i7];
            }
        }

        public IntentInfo(PackageParser.IntentInfo intentInfo) {
            this.f1054O8oO888 = intentInfo;
            this.f1057Ooo = intentInfo.hasDefault;
            this.f1056O8 = intentInfo.labelRes;
            CharSequence charSequence = intentInfo.nonLocalizedLabel;
            this.f1058o0o0 = charSequence == null ? null : charSequence.toString();
            this.f1059oO = intentInfo.icon;
            this.Oo0 = intentInfo.logo;
            this.f1055O = intentInfo.banner;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            parcel.writeParcelable(this.f1054O8oO888, i7);
            parcel.writeByte(this.f1057Ooo ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.f1056O8);
            parcel.writeString(this.f1058o0o0);
            parcel.writeInt(this.f1059oO);
            parcel.writeInt(this.Oo0);
            parcel.writeInt(this.f1055O);
        }

        public IntentInfo(Parcel parcel) {
            this.f1054O8oO888 = (IntentFilter) parcel.readParcelable(BPackage.class.getClassLoader());
            this.f1057Ooo = parcel.readByte() != 0;
            this.f1056O8 = parcel.readInt();
            this.f1058o0o0 = parcel.readString();
            this.f1059oO = parcel.readInt();
            this.Oo0 = parcel.readInt();
            this.f1055O = parcel.readInt();
        }

        public IntentInfo(IntentInfo intentInfo) {
            this.f1054O8oO888 = intentInfo.f1054O8oO888;
            this.f1057Ooo = intentInfo.f1057Ooo;
            this.f1056O8 = intentInfo.f1056O8;
            String str = intentInfo.f1058o0o0;
            this.f1058o0o0 = str == null ? null : str;
            this.f1059oO = intentInfo.f1059oO;
            this.Oo0 = intentInfo.Oo0;
            this.f1055O = intentInfo.f1055O;
        }
    }

    /* JADX INFO: renamed from: com.carbit.carboxcore.core.system.pm.BPackage$I丨L, reason: invalid class name */
    public static final class IL extends I1I<IntentInfo> {
        public final InstrumentationInfo Oo0;

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public IL(PackageParser.Instrumentation instrumentation) {
            super((PackageParser.Component<?>) instrumentation);
            this.Oo0 = instrumentation.info;
            ArrayList arrayList = instrumentation.intents;
            if (arrayList != null) {
                this.f1051Ooo = new ArrayList<>(arrayList.size());
                Iterator it = instrumentation.intents.iterator();
                while (it.hasNext()) {
                    this.f1051Ooo.add((II) new IntentInfo((PackageParser.IntentInfo) it.next()));
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public IL(Parcel parcel) {
            super(parcel);
            this.Oo0 = (InstrumentationInfo) parcel.readParcelable(InstrumentationInfo.class.getClassLoader());
            int i7 = parcel.readInt();
            this.f1051Ooo = new ArrayList<>(i7);
            while (true) {
                int i8 = i7 - 1;
                if (i7 <= 0) {
                    return;
                }
                this.f1051Ooo.add((II) ((IntentInfo) parcel.readParcelable(BPackage.class.getClassLoader())));
                i7 = i8;
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carboxcore.core.system.pm.BPackage$I丨iL, reason: invalid class name */
    public static final class IiL extends I1I<ProviderIntentInfo> {
        public final ProviderInfo Oo0;

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public IiL(PackageParser.Provider provider) {
            super((PackageParser.Component<?>) provider);
            this.Oo0 = provider.info;
            ArrayList arrayList = provider.intents;
            if (arrayList != null) {
                this.f1051Ooo = new ArrayList<>(arrayList.size());
                Iterator it = provider.intents.iterator();
                while (it.hasNext()) {
                    this.f1051Ooo.add(new ProviderIntentInfo((PackageParser.IntentInfo) it.next()));
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public IiL(Parcel parcel) {
            super(parcel);
            this.Oo0 = (ProviderInfo) parcel.readParcelable(ProviderInfo.class.getClassLoader());
            int i7 = parcel.readInt();
            this.f1051Ooo = new ArrayList<>(i7);
            while (true) {
                int i8 = i7 - 1;
                if (i7 <= 0) {
                    return;
                }
                this.f1051Ooo.add(new ProviderIntentInfo((IntentInfo) parcel.readParcelable(BPackage.class.getClassLoader())));
                i7 = i8;
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carboxcore.core.system.pm.BPackage$L丨1丨1丨I, reason: invalid class name */
    public static final class L11I extends I1I<ServiceIntentInfo> {
        public final ServiceInfo Oo0;

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public L11I(PackageParser.Service service) {
            super((PackageParser.Component<?>) service);
            this.Oo0 = service.info;
            ArrayList arrayList = service.intents;
            if (arrayList != null) {
                this.f1051Ooo = new ArrayList<>(arrayList.size());
                Iterator it = service.intents.iterator();
                while (it.hasNext()) {
                    this.f1051Ooo.add(new ServiceIntentInfo((PackageParser.IntentInfo) it.next()));
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public L11I(Parcel parcel) {
            super(parcel);
            this.Oo0 = (ServiceInfo) parcel.readParcelable(ServiceInfo.class.getClassLoader());
            int i7 = parcel.readInt();
            this.f1051Ooo = new ArrayList<>(i7);
            while (true) {
                int i8 = i7 - 1;
                if (i7 <= 0) {
                    return;
                }
                this.f1051Ooo.add(new ServiceIntentInfo((IntentInfo) parcel.readParcelable(BPackage.class.getClassLoader())));
                i7 = i8;
            }
        }
    }

    public static class ProviderIntentInfo extends IntentInfo {

        /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
        public IiL f1060o0O0O;

        public ProviderIntentInfo(PackageParser.IntentInfo intentInfo) {
            super(intentInfo);
        }

        public ProviderIntentInfo(IntentInfo intentInfo) {
            super(intentInfo);
        }
    }

    public static class ServiceIntentInfo extends IntentInfo {

        /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
        public L11I f1061o0O0O;

        public ServiceIntentInfo(PackageParser.IntentInfo intentInfo) {
            super(intentInfo);
        }

        public ServiceIntentInfo(IntentInfo intentInfo) {
            super(intentInfo);
        }
    }

    public static final class SigningDetails implements Parcelable {
        public static final Parcelable.Creator<SigningDetails> CREATOR = new IL1Iii();

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final Signature[] f1062O8oO888;

        public class IL1Iii implements Parcelable.Creator<SigningDetails> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public SigningDetails createFromParcel(Parcel parcel) {
                return new SigningDetails(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public SigningDetails[] newArray(int i7) {
                return new SigningDetails[i7];
            }
        }

        public SigningDetails(PackageParser.SigningDetails signingDetails) {
            Signature[] signatureArr = signingDetails.pastSigningCertificates;
            if (signatureArr == null) {
                this.f1062O8oO888 = signingDetails.signatures;
            } else {
                this.f1062O8oO888 = signatureArr;
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            parcel.writeTypedArray(this.f1062O8oO888, i7);
        }

        private SigningDetails(Parcel parcel) {
            this.f1062O8oO888 = (Signature[]) parcel.createTypedArray(Signature.CREATOR);
        }

        public /* synthetic */ SigningDetails(Parcel parcel, IL1Iii iL1Iii) {
            this(parcel);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carboxcore.core.system.pm.BPackage$iI丨LLL1, reason: invalid class name */
    public static final class iILLL1 extends I1I<IntentInfo> {
        public final PermissionGroupInfo Oo0;

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public iILLL1(PackageParser.PermissionGroup permissionGroup) {
            super((PackageParser.Component<?>) permissionGroup);
            this.Oo0 = permissionGroup.info;
            ArrayList arrayList = permissionGroup.intents;
            if (arrayList != null) {
                this.f1051Ooo = new ArrayList<>(arrayList.size());
                Iterator it = permissionGroup.intents.iterator();
                while (it.hasNext()) {
                    this.f1051Ooo.add((II) new IntentInfo((PackageParser.IntentInfo) it.next()));
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public iILLL1(Parcel parcel) {
            super(parcel);
            this.Oo0 = (PermissionGroupInfo) parcel.readParcelable(iILLL1.class.getClassLoader());
            int i7 = parcel.readInt();
            this.f1051Ooo = new ArrayList<>(i7);
            while (true) {
                int i8 = i7 - 1;
                if (i7 <= 0) {
                    return;
                }
                this.f1051Ooo.add((II) ((IntentInfo) parcel.readParcelable(BPackage.class.getClassLoader())));
                i7 = i8;
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carboxcore.core.system.pm.BPackage$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL extends I1I<IntentInfo> {
        public final PermissionInfo Oo0;

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public lLi1LL(PackageParser.Permission permission) {
            super((PackageParser.Component<?>) permission);
            this.Oo0 = permission.info;
            ArrayList arrayList = permission.intents;
            if (arrayList != null) {
                this.f1051Ooo = new ArrayList<>(arrayList.size());
                Iterator it = permission.intents.iterator();
                while (it.hasNext()) {
                    this.f1051Ooo.add((II) new IntentInfo((PackageParser.IntentInfo) it.next()));
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public lLi1LL(Parcel parcel) {
            super(parcel);
            this.Oo0 = (PermissionInfo) parcel.readParcelable(lLi1LL.class.getClassLoader());
            int i7 = parcel.readInt();
            this.f1051Ooo = new ArrayList<>(i7);
            while (true) {
                int i8 = i7 - 1;
                if (i7 <= 0) {
                    return;
                }
                this.f1051Ooo.add((II) ((IntentInfo) parcel.readParcelable(BPackage.class.getClassLoader())));
                i7 = i8;
            }
        }
    }

    public BPackage(PackageParser.Package r6) {
        this.f1046o0O0O = new ArrayList<>();
        LlLLL.m693O8oO888("BPackage", "constructor: " + r6);
        this.f1027O8oO888 = new ArrayList<>(r6.activities.size());
        Iterator it = r6.activities.iterator();
        while (it.hasNext()) {
            ILil iLil = new ILil((PackageParser.Activity) it.next());
            Iterator it2 = iLil.f1051Ooo.iterator();
            while (it2.hasNext()) {
                ((ActivityIntentInfo) it2.next()).f1048o0O0O = iLil;
            }
            iLil.f1049O8oO888 = this;
            this.f1027O8oO888.add(iLil);
        }
        this.f1042Ooo = new ArrayList<>(r6.receivers.size());
        Iterator it3 = r6.receivers.iterator();
        while (it3.hasNext()) {
            ILil iLil2 = new ILil((PackageParser.Activity) it3.next());
            Iterator it4 = iLil2.f1051Ooo.iterator();
            while (it4.hasNext()) {
                ((ActivityIntentInfo) it4.next()).f1048o0O0O = iLil2;
            }
            iLil2.f1049O8oO888 = this;
            this.f1042Ooo.add(iLil2);
        }
        this.f1040O8 = new ArrayList<>(r6.providers.size());
        Iterator it5 = r6.providers.iterator();
        while (it5.hasNext()) {
            IiL iiL = new IiL((PackageParser.Provider) it5.next());
            Iterator it6 = iiL.f1051Ooo.iterator();
            while (it6.hasNext()) {
                ((ProviderIntentInfo) it6.next()).f1060o0O0O = iiL;
            }
            iiL.f1049O8oO888 = this;
            this.f1040O8.add(iiL);
        }
        this.f1043o0o0 = new ArrayList<>(r6.services.size());
        for (PackageParser.Service service : r6.services) {
            LlLLL.m693O8oO888("BPackage", "constructor: service.processName=" + service.info.processName + " ,getComponentName=" + service.getComponentName());
            L11I l11i = new L11I(service);
            Iterator it7 = l11i.f1051Ooo.iterator();
            while (it7.hasNext()) {
                ((ServiceIntentInfo) it7.next()).f1061o0O0O = l11i;
            }
            l11i.f1049O8oO888 = this;
            this.f1043o0o0.add(l11i);
        }
        this.f1044oO = new ArrayList<>(r6.instrumentation.size());
        Iterator it8 = r6.instrumentation.iterator();
        while (it8.hasNext()) {
            IL il = new IL((PackageParser.Instrumentation) it8.next());
            il.f1049O8oO888 = this;
            this.f1044oO.add(il);
        }
        this.Oo0 = new ArrayList<>(r6.permissions.size());
        Iterator it9 = r6.permissions.iterator();
        while (it9.hasNext()) {
            lLi1LL lli1ll = new lLi1LL((PackageParser.Permission) it9.next());
            lli1ll.f1049O8oO888 = this;
            this.Oo0.add(lli1ll);
        }
        this.f1039O = new ArrayList<>(r6.permissionGroups.size());
        Iterator it10 = r6.permissionGroups.iterator();
        while (it10.hasNext()) {
            iILLL1 iilll1 = new iILLL1((PackageParser.PermissionGroup) it10.next());
            iilll1.f1049O8oO888 = this;
            this.f1039O.add(iilll1);
        }
        this.f1046o0O0O = r6.requestedPermissions;
        if (com.carbit.carbox.CBCore.y.IL.m764()) {
            SigningDetails signingDetails = new SigningDetails(r6.mSigningDetails);
            this.f103700oOOo = signingDetails;
            this.f1047 = signingDetails.f1062O8oO888;
        } else {
            this.f1047 = r6.mSignatures;
        }
        this.f1028OO8 = r6.mAppMetaData;
        this.f1030O80Oo0O = r6.packageName;
        this.Oo = r6.mPreferredOrder;
        this.f1034o0o8 = r6.mSharedUserId;
        this.f1032Oo8ooOo = r6.usesLibraries;
        this.f1033Oo = r6.usesOptionalLibraries;
        this.f103880 = r6.mVersionCode;
        this.f1041O8O00oo = r6.applicationInfo;
        this.f1045oO00O = r6.mVersionName;
        this.o8o0 = r6.baseCodePath;
        this.f1036o08o = r6.mSharedUserLabel;
        this.OoO08o = r6.configPreferences;
        this.f1029O0O8Oo = r6.reqFeatures;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    public String toString() {
        return "BPackage{activities=" + this.f1027O8oO888 + ", receivers=" + this.f1042Ooo + ", providers=" + this.f1040O8 + ", services=" + this.f1043o0o0 + ", instrumentation=" + this.f1044oO + ", permissions=" + this.Oo0 + ", permissionGroups=" + this.f1039O + ", requestedPermissions=" + this.f1046o0O0O + ", mSignatures=" + this.f1047 + ", mSigningDetails=" + this.f103700oOOo + ", mAppMetaData=" + this.f1028OO8 + ", mExtras=@" + this.f1035oo0OOO8.hashCode() + ", packageName='" + this.f1030O80Oo0O + "', mPreferredOrder=" + this.Oo + ", mSharedUserId='" + this.f1034o0o8 + "', usesLibraries=" + this.f1032Oo8ooOo + ", usesOptionalLibraries=" + this.f1033Oo + ", mVersionCode=" + this.f103880 + ", applicationInfo=" + this.f1041O8O00oo + ", mVersionName='" + this.f1045oO00O + "', baseCodePath='" + this.o8o0 + "', mSharedUserLabel=" + this.f1036o08o + ", configPreferences=" + this.OoO08o + ", reqFeatures=" + this.f1029O0O8Oo + ", installOption=" + this.f1031O8O08OOo + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f1027O8oO888.size());
        for (ILil iLil : this.f1027O8oO888) {
            parcel.writeString(iLil.f1050O8);
            parcel.writeBundle(iLil.f1052o0o0);
            parcel.writeParcelable(iLil.Oo0, i7);
            ArrayList<II> arrayList = iLil.f1051Ooo;
            if (arrayList != 0) {
                int size = arrayList.size();
                parcel.writeInt(size);
                while (true) {
                    int i8 = size - 1;
                    if (size > 0) {
                        parcel.writeParcelable((Parcelable) iLil.f1051Ooo.get(i8), i7);
                        size = i8;
                    }
                }
            } else {
                parcel.writeInt(0);
            }
        }
        parcel.writeInt(this.f1042Ooo.size());
        for (ILil iLil2 : this.f1042Ooo) {
            parcel.writeString(iLil2.f1050O8);
            parcel.writeBundle(iLil2.f1052o0o0);
            parcel.writeParcelable(iLil2.Oo0, i7);
            ArrayList<II> arrayList2 = iLil2.f1051Ooo;
            if (arrayList2 != 0) {
                int size2 = arrayList2.size();
                parcel.writeInt(size2);
                while (true) {
                    int i9 = size2 - 1;
                    if (size2 > 0) {
                        parcel.writeParcelable((Parcelable) iLil2.f1051Ooo.get(i9), i7);
                        size2 = i9;
                    }
                }
            } else {
                parcel.writeInt(0);
            }
        }
        parcel.writeInt(this.f1040O8.size());
        for (IiL iiL : this.f1040O8) {
            parcel.writeString(iiL.f1050O8);
            parcel.writeBundle(iiL.f1052o0o0);
            parcel.writeParcelable(iiL.Oo0, i7);
            ArrayList<II> arrayList3 = iiL.f1051Ooo;
            if (arrayList3 != 0) {
                int size3 = arrayList3.size();
                parcel.writeInt(size3);
                while (true) {
                    int i10 = size3 - 1;
                    if (size3 > 0) {
                        parcel.writeParcelable((Parcelable) iiL.f1051Ooo.get(i10), i7);
                        size3 = i10;
                    }
                }
            } else {
                parcel.writeInt(0);
            }
        }
        parcel.writeInt(this.f1043o0o0.size());
        for (L11I l11i : this.f1043o0o0) {
            parcel.writeString(l11i.f1050O8);
            parcel.writeBundle(l11i.f1052o0o0);
            parcel.writeParcelable(l11i.Oo0, i7);
            ArrayList<II> arrayList4 = l11i.f1051Ooo;
            if (arrayList4 != 0) {
                int size4 = arrayList4.size();
                parcel.writeInt(size4);
                while (true) {
                    int i11 = size4 - 1;
                    if (size4 > 0) {
                        parcel.writeParcelable((Parcelable) l11i.f1051Ooo.get(i11), i7);
                        size4 = i11;
                    }
                }
            } else {
                parcel.writeInt(0);
            }
        }
        parcel.writeInt(this.f1044oO.size());
        for (IL il : this.f1044oO) {
            parcel.writeString(il.f1050O8);
            parcel.writeBundle(il.f1052o0o0);
            parcel.writeParcelable(il.Oo0, i7);
            ArrayList<II> arrayList5 = il.f1051Ooo;
            if (arrayList5 != 0) {
                int size5 = arrayList5.size();
                parcel.writeInt(size5);
                while (true) {
                    int i12 = size5 - 1;
                    if (size5 > 0) {
                        parcel.writeParcelable((Parcelable) il.f1051Ooo.get(i12), i7);
                        size5 = i12;
                    }
                }
            } else {
                parcel.writeInt(0);
            }
        }
        parcel.writeInt(this.Oo0.size());
        for (lLi1LL lli1ll : this.Oo0) {
            parcel.writeString(lli1ll.f1050O8);
            parcel.writeBundle(lli1ll.f1052o0o0);
            parcel.writeParcelable(lli1ll.Oo0, i7);
            ArrayList<II> arrayList6 = lli1ll.f1051Ooo;
            if (arrayList6 != 0) {
                int size6 = arrayList6.size();
                parcel.writeInt(size6);
                while (true) {
                    int i13 = size6 - 1;
                    if (size6 > 0) {
                        parcel.writeParcelable((Parcelable) lli1ll.f1051Ooo.get(i13), i7);
                        size6 = i13;
                    }
                }
            } else {
                parcel.writeInt(0);
            }
        }
        parcel.writeInt(this.f1039O.size());
        for (iILLL1 iilll1 : this.f1039O) {
            parcel.writeString(iilll1.f1050O8);
            parcel.writeBundle(iilll1.f1052o0o0);
            parcel.writeParcelable(iilll1.Oo0, i7);
            ArrayList<II> arrayList7 = iilll1.f1051Ooo;
            if (arrayList7 != 0) {
                int size7 = arrayList7.size();
                parcel.writeInt(size7);
                while (true) {
                    int i14 = size7 - 1;
                    if (size7 > 0) {
                        parcel.writeParcelable((Parcelable) iilll1.f1051Ooo.get(i14), i7);
                        size7 = i14;
                    }
                }
            } else {
                parcel.writeInt(0);
            }
        }
        parcel.writeStringList(this.f1046o0O0O);
        if (com.carbit.carbox.CBCore.y.IL.m764()) {
            parcel.writeParcelable(this.f103700oOOo, i7);
        }
        parcel.writeTypedArray(this.f1047, i7);
        parcel.writeBundle(this.f1028OO8);
        parcel.writeString(this.f1030O80Oo0O);
        parcel.writeInt(this.Oo);
        parcel.writeString(this.f1034o0o8);
        parcel.writeStringList(this.f1032Oo8ooOo);
        parcel.writeStringList(this.f1033Oo);
        parcel.writeInt(this.f103880);
        parcel.writeParcelable(this.f1041O8O00oo, i7);
        parcel.writeString(this.f1045oO00O);
        parcel.writeString(this.o8o0);
        parcel.writeInt(this.f1036o08o);
        parcel.writeTypedList(this.OoO08o);
        parcel.writeTypedList(this.f1029O0O8Oo);
        parcel.writeParcelable(this.f1031O8O08OOo, i7);
    }

    public BPackage(Parcel parcel) {
        this.f1046o0O0O = new ArrayList<>();
        int i7 = parcel.readInt();
        this.f1027O8oO888 = new ArrayList<>(i7);
        while (true) {
            int i8 = i7 - 1;
            if (i7 <= 0) {
                break;
            }
            ILil iLil = new ILil(parcel);
            Iterator it = iLil.f1051Ooo.iterator();
            while (it.hasNext()) {
                ((ActivityIntentInfo) it.next()).f1048o0O0O = iLil;
            }
            iLil.f1049O8oO888 = this;
            this.f1027O8oO888.add(iLil);
            i7 = i8;
        }
        int i9 = parcel.readInt();
        this.f1042Ooo = new ArrayList<>(i9);
        while (true) {
            int i10 = i9 - 1;
            if (i9 <= 0) {
                break;
            }
            ILil iLil2 = new ILil(parcel);
            Iterator it2 = iLil2.f1051Ooo.iterator();
            while (it2.hasNext()) {
                ((ActivityIntentInfo) it2.next()).f1048o0O0O = iLil2;
            }
            iLil2.f1049O8oO888 = this;
            this.f1042Ooo.add(iLil2);
            i9 = i10;
        }
        int i11 = parcel.readInt();
        this.f1040O8 = new ArrayList<>(i11);
        while (true) {
            int i12 = i11 - 1;
            if (i11 <= 0) {
                break;
            }
            IiL iiL = new IiL(parcel);
            Iterator it3 = iiL.f1051Ooo.iterator();
            while (it3.hasNext()) {
                ((ProviderIntentInfo) it3.next()).f1060o0O0O = iiL;
            }
            iiL.f1049O8oO888 = this;
            this.f1040O8.add(iiL);
            i11 = i12;
        }
        int i13 = parcel.readInt();
        this.f1043o0o0 = new ArrayList<>(i13);
        while (true) {
            int i14 = i13 - 1;
            if (i13 <= 0) {
                break;
            }
            L11I l11i = new L11I(parcel);
            Iterator it4 = l11i.f1051Ooo.iterator();
            while (it4.hasNext()) {
                ((ServiceIntentInfo) it4.next()).f1061o0O0O = l11i;
            }
            l11i.f1049O8oO888 = this;
            this.f1043o0o0.add(l11i);
            i13 = i14;
        }
        int i15 = parcel.readInt();
        this.f1044oO = new ArrayList<>(i15);
        while (true) {
            int i16 = i15 - 1;
            if (i15 <= 0) {
                break;
            }
            IL il = new IL(parcel);
            il.f1049O8oO888 = this;
            this.f1044oO.add(il);
            i15 = i16;
        }
        int i17 = parcel.readInt();
        this.Oo0 = new ArrayList<>(i17);
        while (true) {
            int i18 = i17 - 1;
            if (i17 <= 0) {
                break;
            }
            lLi1LL lli1ll = new lLi1LL(parcel);
            lli1ll.f1049O8oO888 = this;
            this.Oo0.add(lli1ll);
            i17 = i18;
        }
        int i19 = parcel.readInt();
        this.f1039O = new ArrayList<>(i19);
        while (true) {
            int i20 = i19 - 1;
            if (i19 <= 0) {
                break;
            }
            iILLL1 iilll1 = new iILLL1(parcel);
            iilll1.f1049O8oO888 = this;
            this.f1039O.add(iilll1);
            i19 = i20;
        }
        parcel.readStringList(this.f1046o0O0O);
        if (com.carbit.carbox.CBCore.y.IL.m764()) {
            this.f103700oOOo = (SigningDetails) parcel.readParcelable(SigningDetails.class.getClassLoader());
        }
        this.f1047 = (Signature[]) parcel.createTypedArray(Signature.CREATOR);
        this.f1028OO8 = parcel.readBundle(Bundle.class.getClassLoader());
        this.f1030O80Oo0O = parcel.readString();
        this.Oo = parcel.readInt();
        this.f1034o0o8 = parcel.readString();
        this.f1032Oo8ooOo = parcel.createStringArrayList();
        this.f1033Oo = parcel.createStringArrayList();
        this.f103880 = parcel.readInt();
        this.f1041O8O00oo = (ApplicationInfo) parcel.readParcelable(ApplicationInfo.class.getClassLoader());
        this.f1045oO00O = parcel.readString();
        this.o8o0 = parcel.readString();
        this.f1036o08o = parcel.readInt();
        this.OoO08o = parcel.createTypedArrayList(ConfigurationInfo.CREATOR);
        this.f1029O0O8Oo = parcel.createTypedArrayList(FeatureInfo.CREATOR);
        this.f1031O8O08OOo = (InstallOption) parcel.readParcelable(InstallOption.class.getClassLoader());
    }
}
