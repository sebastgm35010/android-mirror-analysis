package com.mapbox.common.module.provider;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.mapbox.annotation.MapboxAnnotationConstants;
import com.mapbox.annotation.module.MapboxModuleType;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0004\u0006\r\u0010\u0013\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001eB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J3\u0010\u0015\u001a\u0002H\u0016\"\u0004\b\u0000\u0010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\t0\u001a¢\u0006\u0002\u0010\u001cJ\f\u0010\u001d\u001a\u00020\u0004*\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/mapbox/common/module/provider/MapboxModuleProvider;", "", "()V", "TAG", "", "defaultMapboxModuleCreator", "com/mapbox/common/module/provider/MapboxModuleProvider$defaultMapboxModuleCreator$1", "Lcom/mapbox/common/module/provider/MapboxModuleProvider$defaultMapboxModuleCreator$1;", "instanceCreators", "", "Lcom/mapbox/common/module/provider/MapboxModuleProvider$ModuleInstanceProvider;", "[Lcom/mapbox/common/module/provider/MapboxModuleProvider$ModuleInstanceProvider;", "kotlinObjectReferenceProvider", "com/mapbox/common/module/provider/MapboxModuleProvider$kotlinObjectReferenceProvider$1", "Lcom/mapbox/common/module/provider/MapboxModuleProvider$kotlinObjectReferenceProvider$1;", "noArgConstructorCreator", "com/mapbox/common/module/provider/MapboxModuleProvider$noArgConstructorCreator$1", "Lcom/mapbox/common/module/provider/MapboxModuleProvider$noArgConstructorCreator$1;", "singletonReferenceProvider", "com/mapbox/common/module/provider/MapboxModuleProvider$singletonReferenceProvider$1", "Lcom/mapbox/common/module/provider/MapboxModuleProvider$singletonReferenceProvider$1;", "createModule", ExifInterface.GPS_DIRECTION_TRUE, "type", "Lcom/mapbox/annotation/module/MapboxModuleType;", "paramsProvider", "Lkotlin/Function1;", "Lcom/mapbox/common/module/provider/ModuleProviderArgument;", "(Lcom/mapbox/annotation/module/MapboxModuleType;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "asGetterFun", "ModuleInstanceProvider", "common-android"}, k = 1, mv = {1, 4, 0})
public final class MapboxModuleProvider {
    public static final MapboxModuleProvider INSTANCE = new MapboxModuleProvider();
    private static final String TAG = "MapboxModuleProvider";
    private static final MapboxModuleProvider$defaultMapboxModuleCreator$1 defaultMapboxModuleCreator;
    private static final ModuleInstanceProvider[] instanceCreators;
    private static final MapboxModuleProvider$kotlinObjectReferenceProvider$1 kotlinObjectReferenceProvider;
    private static final MapboxModuleProvider$noArgConstructorCreator$1 noArgConstructorCreator;
    private static final MapboxModuleProvider$singletonReferenceProvider$1 singletonReferenceProvider;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\bb\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH&¨\u0006\u000b"}, d2 = {"Lcom/mapbox/common/module/provider/MapboxModuleProvider$ModuleInstanceProvider;", "", "getInstance", MapboxAnnotationConstants.MODULE_CONFIGURATION_DISABLED_CLASS, "Ljava/lang/Class;", "type", "Lcom/mapbox/annotation/module/MapboxModuleType;", "paramsProvider", "Lkotlin/Function1;", "", "Lcom/mapbox/common/module/provider/ModuleProviderArgument;", "common-android"}, k = 1, mv = {1, 4, 0})
    interface ModuleInstanceProvider {
        @Nullable
        Object getInstance(@NotNull Class<?> implClass, @NotNull MapboxModuleType type, @NotNull Function1<? super MapboxModuleType, ModuleProviderArgument[]> paramsProvider);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.mapbox.common.module.provider.MapboxModuleProvider$noArgConstructorCreator$1] */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.mapbox.common.module.provider.MapboxModuleProvider$kotlinObjectReferenceProvider$1] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.mapbox.common.module.provider.MapboxModuleProvider$singletonReferenceProvider$1] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.mapbox.common.module.provider.MapboxModuleProvider$defaultMapboxModuleCreator$1] */
    static {
        ?? r6 = new ModuleInstanceProvider() { // from class: com.mapbox.common.module.provider.MapboxModuleProvider$noArgConstructorCreator$1
            @Override // com.mapbox.common.module.provider.MapboxModuleProvider.ModuleInstanceProvider
            @Nullable
            public Object getInstance(@NotNull Class<?> implClass, @NotNull MapboxModuleType type, @NotNull Function1<? super MapboxModuleType, ModuleProviderArgument[]> paramsProvider) throws NoSuchMethodException {
                Intrinsics.j(implClass, "implClass");
                Intrinsics.j(type, "type");
                Intrinsics.j(paramsProvider, "paramsProvider");
                Constructor<?> constructor = implClass.getConstructor(new Class[0]);
                Intrinsics.i(constructor, "implClass.getConstructor()");
                return constructor.newInstance(new Object[0]);
            }
        };
        noArgConstructorCreator = r6;
        ?? r7 = new ModuleInstanceProvider() { // from class: com.mapbox.common.module.provider.MapboxModuleProvider$kotlinObjectReferenceProvider$1
            @Override // com.mapbox.common.module.provider.MapboxModuleProvider.ModuleInstanceProvider
            @Nullable
            public Object getInstance(@NotNull Class<?> implClass, @NotNull MapboxModuleType type, @NotNull Function1<? super MapboxModuleType, ModuleProviderArgument[]> paramsProvider) {
                Intrinsics.j(implClass, "implClass");
                Intrinsics.j(type, "type");
                Intrinsics.j(paramsProvider, "paramsProvider");
                return implClass.getField("INSTANCE").get(null);
            }
        };
        kotlinObjectReferenceProvider = r7;
        ?? r8 = new ModuleInstanceProvider() { // from class: com.mapbox.common.module.provider.MapboxModuleProvider$singletonReferenceProvider$1
            @Override // com.mapbox.common.module.provider.MapboxModuleProvider.ModuleInstanceProvider
            @Nullable
            public Object getInstance(@NotNull Class<?> implClass, @NotNull MapboxModuleType type, @NotNull Function1<? super MapboxModuleType, ModuleProviderArgument[]> paramsProvider) {
                Intrinsics.j(implClass, "implClass");
                Intrinsics.j(type, "type");
                Intrinsics.j(paramsProvider, "paramsProvider");
                return implClass.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            }
        };
        singletonReferenceProvider = r8;
        ?? r9 = new ModuleInstanceProvider() { // from class: com.mapbox.common.module.provider.MapboxModuleProvider$defaultMapboxModuleCreator$1
            @Override // com.mapbox.common.module.provider.MapboxModuleProvider.ModuleInstanceProvider
            @Nullable
            public Object getInstance(@NotNull Class<?> implClass, @NotNull MapboxModuleType type, @NotNull Function1<? super MapboxModuleType, ModuleProviderArgument[]> paramsProvider) throws NoSuchMethodException {
                Intrinsics.j(implClass, "implClass");
                Intrinsics.j(type, "type");
                Intrinsics.j(paramsProvider, "paramsProvider");
                ModuleProviderArgument[] moduleProviderArgumentArr = (ModuleProviderArgument[]) paramsProvider.invoke(type);
                ArrayList arrayList = new ArrayList(moduleProviderArgumentArr.length);
                for (ModuleProviderArgument moduleProviderArgument : moduleProviderArgumentArr) {
                    arrayList.add(moduleProviderArgument.getExpectedArgumentClass());
                }
                Object[] array = arrayList.toArray(new Class[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                Class[] clsArr = (Class[]) array;
                Constructor<?> constructor = implClass.getConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
                Intrinsics.i(constructor, "implClass.getConstructor…ntClass }.toTypedArray())");
                ArrayList arrayList2 = new ArrayList(moduleProviderArgumentArr.length);
                for (ModuleProviderArgument moduleProviderArgument2 : moduleProviderArgumentArr) {
                    arrayList2.add(moduleProviderArgument2.getArgumentInstance());
                }
                Object[] array2 = arrayList2.toArray(new Object[0]);
                if (array2 != null) {
                    return constructor.newInstance(Arrays.copyOf(array2, array2.length));
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
        };
        defaultMapboxModuleCreator = r9;
        instanceCreators = new ModuleInstanceProvider[]{r6, r7, r8, r9};
    }

    private MapboxModuleProvider() {
    }

    private final String asGetterFun(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("get");
        sb.append(Character.toUpperCase(str.charAt(0)));
        String strSubstring = str.substring(1);
        Intrinsics.i(strSubstring, "(this as java.lang.String).substring(startIndex)");
        sb.append(strSubstring);
        return sb.toString();
    }

    public final <T> T createModule(@NotNull MapboxModuleType type, @NotNull Function1<? super MapboxModuleType, ModuleProviderArgument[]> paramsProvider) throws Exception {
        Intrinsics.j(type, "type");
        Intrinsics.j(paramsProvider, "paramsProvider");
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("com.mapbox.module.");
            StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
            String str = String.format(MapboxAnnotationConstants.MODULE_CONFIGURATION_CLASS_NAME_FORMAT, Arrays.copyOf(new Object[]{type.getSimplifiedName()}, 1));
            Intrinsics.i(str, "java.lang.String.format(format, *args)");
            sb.append(str);
            Class<?> cls = Class.forName(sb.toString());
            Intrinsics.i(cls, "Class.forName(\n        \"…dName\n        )}\"\n      )");
            Object moduleInstanceProvider = null;
            Object objInvoke = cls.getMethod(asGetterFun(MapboxAnnotationConstants.MODULE_CONFIGURATION_ENABLE_CONFIGURATION), new Class[0]).invoke(null, new Object[0]);
            if (objInvoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
            if (((Boolean) objInvoke).booleanValue()) {
                Field declaredField = cls.getDeclaredField(MapboxAnnotationConstants.MODULE_CONFIGURATION_PROVIDER_VARIABLE_NAME);
                Intrinsics.i(declaredField, "configurationClass.getDe…N_PROVIDER_VARIABLE_NAME)");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(null);
                if (obj == null) {
                    throw new MapboxInvalidModuleException(type);
                }
                Class<?> type2 = declaredField.getType();
                Intrinsics.i(type2, "providerField.type");
                String str2 = String.format(MapboxAnnotationConstants.MODULE_CONFIGURATION_PROVIDER_METHOD_FORMAT, Arrays.copyOf(new Object[]{type.getSimplifiedName()}, 1));
                Intrinsics.i(str2, "java.lang.String.format(format, *args)");
                Method declaredMethod = type2.getDeclaredMethod(str2, new Class[0]);
                Intrinsics.i(declaredMethod, "providerClass.getDeclare…            )\n          )");
                T t6 = (T) declaredMethod.invoke(obj, new Object[0]);
                Intrinsics.i(t6, "providerMethod.invoke(provider)");
                return t6;
            }
            Object objInvoke2 = cls.getMethod(asGetterFun(MapboxAnnotationConstants.MODULE_CONFIGURATION_DISABLED_CLASS), new Class[0]).invoke(null, new Object[0]);
            if (objInvoke2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<T>");
            }
            Class<?> cls2 = (Class) objInvoke2;
            ArrayList arrayList = new ArrayList();
            for (ModuleInstanceProvider moduleInstanceProvider2 : instanceCreators) {
                try {
                    moduleInstanceProvider = moduleInstanceProvider2.getInstance(cls2, type, paramsProvider);
                } catch (Exception e7) {
                    if (e7 instanceof MapboxInvalidModuleException) {
                        throw e7;
                    }
                    arrayList.add(e7);
                }
                if (moduleInstanceProvider != null) {
                    break;
                }
            }
            T t7 = (T) moduleInstanceProvider;
            if (t7 == null) {
                Iterator<T> it = arrayList.iterator();
                while (it.hasNext()) {
                    Log.e(TAG, "Module loading failed", (Throwable) it.next());
                }
            }
            if (t7 != null) {
                return t7;
            }
            throw new MapboxInvalidModuleException(type);
        } catch (Exception e8) {
            if (e8 instanceof MapboxInvalidModuleException) {
                throw e8;
            }
            e8.printStackTrace();
            throw new MapboxInvalidModuleException(type);
        }
    }
}
