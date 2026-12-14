package kotlin.reflect.jvm.internal;

import androidx.exifinterface.media.ExifInterface;
import com.umeng.analytics.pro.bc;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMapping;
import kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMappingUtilsKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EmptyPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeModuleData;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import kotlin.text.StringsKt__StringsKt;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u00052\u00020\u0006:\u0001JB\u0015\u0012\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000&¢\u0006\u0004\bH\u0010IJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b \u0010\u001eJ\u000f\u0010!\u001a\u00020\u0017H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%R \u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R'\u00101\u001a\u0012\u0012\u000e\u0012\f0-R\b\u0012\u0004\u0012\u00028\u00000\u00000,8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b\u0002\u00100R\u001a\u00105\u001a\b\u0012\u0004\u0012\u0002020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0016\u00107\u001a\u0004\u0018\u00010#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u0010%R\u0016\u00109\u001a\u0004\u0018\u00010#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u0010%R\u0014\u0010<\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0014\u0010?\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010\b\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0014\u0010E\u001a\u00020B8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0014\u0010G\u001a\u00020B8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bF\u0010D¨\u0006K"}, d2 = {"Lkotlin/reflect/jvm/internal/KClassImpl;", "", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "Lkotlin/reflect/KClass;", "Lkotlin/reflect/jvm/internal/KClassifierImpl;", "Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "classId", "Lkotlin/reflect/jvm/internal/impl/descriptors/runtime/components/RuntimeModuleData;", "moduleData", "Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "Q", "(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/descriptors/runtime/components/RuntimeModuleData;)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "P", "Lkotlin/reflect/jvm/internal/impl/name/Name;", "name", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "G", "(Lkotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection;", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "C", "", "index", "D", "(I)Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", EasyDriveProp.VALUE, "", bc.aO, "(Ljava/lang/Object;)Z", "other", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Class;", "h0", "Ljava/lang/Class;", bc.aB, "()Ljava/lang/Class;", "jClass", "Lkotlin/Lazy;", "Lkotlin/reflect/jvm/internal/KClassImpl$Data;", "i0", "Lkotlin/Lazy;", "()Lkotlin/Lazy;", "data", "Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;", "B", "()Ljava/util/Collection;", "constructorDescriptors", bc.aN, "simpleName", bc.aH, "qualifiedName", "r", "()Z", "isValue", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "descriptor", "getClassId", "()Lorg/jetbrains/kotlin/name/ClassId;", "Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "getMemberScope$kotlin_reflection", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "memberScope", "getStaticScope$kotlin_reflection", "staticScope", "<init>", "(Ljava/lang/Class;)V", "Data", "kotlin-reflection"}, k = 1, mv = {2, 0, 0})
public final class KClassImpl<T> extends KDeclarationContainerImpl implements KClass<T>, KClassifierImpl, KTypeParameterOwnerImpl {

    /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
    private final Class jClass;

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    private final Lazy data;

    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u000b\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\bQ\u0010RJ\u001b\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\r\u001a\u00020\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\n\u001a\u0004\b\u0019\u0010\u0016R-\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001c0\u001b8FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\n\u0012\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR%\u0010&\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030#0\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\n\u001a\u0004\b%\u0010\u001fR#\u0010,\u001a\u0004\u0018\u00018\u00008FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b'\u0010(\u0012\u0004\b+\u0010!\u001a\u0004\b)\u0010*R!\u00100\u001a\b\u0012\u0004\u0012\u00020-0\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\n\u001a\u0004\b/\u0010\u0012R!\u00104\u001a\b\u0012\u0004\u0012\u0002010\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b2\u0010\n\u001a\u0004\b3\u0010\u0012R)\u00107\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000#0\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u0010\n\u001a\u0004\b6\u0010\u0012R%\u0010;\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\n\u001a\u0004\b:\u0010\u001fR%\u0010>\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010\n\u001a\u0004\b=\u0010\u001fR%\u0010A\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010\n\u001a\u0004\b@\u0010\u001fR%\u0010D\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010\n\u001a\u0004\bC\u0010\u001fR%\u0010G\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bE\u0010\n\u001a\u0004\bF\u0010\u001fR%\u0010J\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bH\u0010\n\u001a\u0004\bI\u0010\u001fR%\u0010M\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bK\u0010\n\u001a\u0004\bL\u0010\u001fR%\u0010P\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bN\u0010\n\u001a\u0004\bO\u0010\u001f¨\u0006S"}, d2 = {"Lkotlin/reflect/jvm/internal/KClassImpl$Data;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$Data;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "Ljava/lang/Class;", "jClass", "", "B", "(Ljava/lang/Class;)Ljava/lang/String;", "Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "d", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "descriptor", "", "", "e", "getAnnotations", "()Ljava/util/List;", "annotations", "f", "P", "()Ljava/lang/String;", "simpleName", "g", "O", "qualifiedName", "", "Lkotlin/reflect/KFunction;", bc.aM, "getConstructors", "()Ljava/util/Collection;", "getConstructors$annotations", "()V", "constructors", "Lkotlin/reflect/KClass;", bc.aI, "getNestedClasses", "nestedClasses", "j", "Lkotlin/Lazy;", "getObjectInstance", "()Ljava/lang/Object;", "getObjectInstance$annotations", "objectInstance", "Lkotlin/reflect/KTypeParameter;", "k", "getTypeParameters", "typeParameters", "Lkotlin/reflect/KType;", "l", "getSupertypes", "supertypes", "m", "getSealedSubclasses", "sealedSubclasses", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "n", "J", "declaredNonStaticMembers", "o", "K", "declaredStaticMembers", "p", "M", "inheritedNonStaticMembers", "q", "N", "inheritedStaticMembers", "r", "H", "allNonStaticMembers", bc.aH, "I", "allStaticMembers", bc.aO, "getDeclaredMembers", "declaredMembers", bc.aN, "getAllMembers", "allMembers", "<init>", "(Lkotlin/reflect/jvm/internal/KClassImpl;)V", "kotlin-reflection"}, k = 1, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nKClassImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KClassImpl.kt\nkotlin/reflect/jvm/internal/KClassImpl$Data\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,361:1\n1557#2:362\n1628#2,3:363\n827#2:366\n855#2,2:367\n1611#2,9:369\n1863#2:378\n1864#2:381\n1620#2:382\n1557#2:383\n1628#2,3:384\n1628#2,3:387\n1734#2,3:390\n1611#2,9:393\n1863#2:402\n1864#2:404\n1620#2:405\n1#3:379\n1#3:380\n1#3:403\n*S KotlinDebug\n*F\n+ 1 KClassImpl.kt\nkotlin/reflect/jvm/internal/KClassImpl$Data\n*L\n105#1:362\n105#1:363,3\n111#1:366\n111#1:367,2\n112#1:369,9\n112#1:378\n112#1:381\n112#1:382\n132#1:383\n132#1:384,3\n138#1:387,3\n155#1:390,3\n165#1:393,9\n165#1:402\n165#1:404\n165#1:405\n112#1:380\n165#1:403\n*E\n"})
    public final class Data extends KDeclarationContainerImpl.Data {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        static final /* synthetic */ KProperty[] f49289w = {Reflection.j(new PropertyReference1Impl(Reflection.b(Data.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.j(new PropertyReference1Impl(Reflection.b(Data.class), "annotations", "getAnnotations()Ljava/util/List;")), Reflection.j(new PropertyReference1Impl(Reflection.b(Data.class), "simpleName", "getSimpleName()Ljava/lang/String;")), Reflection.j(new PropertyReference1Impl(Reflection.b(Data.class), "qualifiedName", "getQualifiedName()Ljava/lang/String;")), Reflection.j(new PropertyReference1Impl(Reflection.b(Data.class), "constructors", "getConstructors()Ljava/util/Collection;")), Reflection.j(new PropertyReference1Impl(Reflection.b(Data.class), "nestedClasses", "getNestedClasses()Ljava/util/Collection;")), Reflection.j(new PropertyReference1Impl(Reflection.b(Data.class), "typeParameters", "getTypeParameters()Ljava/util/List;")), Reflection.j(new PropertyReference1Impl(Reflection.b(Data.class), "supertypes", "getSupertypes()Ljava/util/List;")), Reflection.j(new PropertyReference1Impl(Reflection.b(Data.class), "sealedSubclasses", "getSealedSubclasses()Ljava/util/List;")), Reflection.j(new PropertyReference1Impl(Reflection.b(Data.class), "declaredNonStaticMembers", "getDeclaredNonStaticMembers()Ljava/util/Collection;")), Reflection.j(new PropertyReference1Impl(Reflection.b(Data.class), "declaredStaticMembers", "getDeclaredStaticMembers()Ljava/util/Collection;")), Reflection.j(new PropertyReference1Impl(Reflection.b(Data.class), "inheritedNonStaticMembers", "getInheritedNonStaticMembers()Ljava/util/Collection;")), Reflection.j(new PropertyReference1Impl(Reflection.b(Data.class), "inheritedStaticMembers", "getInheritedStaticMembers()Ljava/util/Collection;")), Reflection.j(new PropertyReference1Impl(Reflection.b(Data.class), "allNonStaticMembers", "getAllNonStaticMembers()Ljava/util/Collection;")), Reflection.j(new PropertyReference1Impl(Reflection.b(Data.class), "allStaticMembers", "getAllStaticMembers()Ljava/util/Collection;")), Reflection.j(new PropertyReference1Impl(Reflection.b(Data.class), "declaredMembers", "getDeclaredMembers()Ljava/util/Collection;")), Reflection.j(new PropertyReference1Impl(Reflection.b(Data.class), "allMembers", "getAllMembers()Ljava/util/Collection;"))};

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final ReflectProperties.LazySoftVal descriptor;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final ReflectProperties.LazySoftVal annotations;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final ReflectProperties.LazySoftVal simpleName;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final ReflectProperties.LazySoftVal qualifiedName;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private final ReflectProperties.LazySoftVal constructors;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private final ReflectProperties.LazySoftVal nestedClasses;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private final Lazy objectInstance;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private final ReflectProperties.LazySoftVal typeParameters;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private final ReflectProperties.LazySoftVal supertypes;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        private final ReflectProperties.LazySoftVal sealedSubclasses;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        private final ReflectProperties.LazySoftVal declaredNonStaticMembers;

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private final ReflectProperties.LazySoftVal declaredStaticMembers;

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
        private final ReflectProperties.LazySoftVal inheritedNonStaticMembers;

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final ReflectProperties.LazySoftVal inheritedStaticMembers;

        /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
        private final ReflectProperties.LazySoftVal allNonStaticMembers;

        /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
        private final ReflectProperties.LazySoftVal allStaticMembers;

        /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
        private final ReflectProperties.LazySoftVal declaredMembers;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final ReflectProperties.LazySoftVal allMembers;

        public Data() {
            super();
            this.descriptor = ReflectProperties.c(new t(KClassImpl.this));
            this.annotations = ReflectProperties.c(new e0(this));
            this.simpleName = ReflectProperties.c(new f0(KClassImpl.this, this));
            this.qualifiedName = ReflectProperties.c(new g0(KClassImpl.this));
            this.constructors = ReflectProperties.c(new h0(KClassImpl.this));
            this.nestedClasses = ReflectProperties.c(new i0(this));
            this.objectInstance = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.PUBLICATION, new j0(this, KClassImpl.this));
            this.typeParameters = ReflectProperties.c(new k0(this, KClassImpl.this));
            this.supertypes = ReflectProperties.c(new l0(this, KClassImpl.this));
            this.sealedSubclasses = ReflectProperties.c(new m0(this));
            this.declaredNonStaticMembers = ReflectProperties.c(new u(KClassImpl.this));
            this.declaredStaticMembers = ReflectProperties.c(new v(KClassImpl.this));
            this.inheritedNonStaticMembers = ReflectProperties.c(new w(KClassImpl.this));
            this.inheritedStaticMembers = ReflectProperties.c(new x(KClassImpl.this));
            this.allNonStaticMembers = ReflectProperties.c(new y(this));
            this.allStaticMembers = ReflectProperties.c(new z(this));
            this.declaredMembers = ReflectProperties.c(new a0(this));
            this.allMembers = ReflectProperties.c(new b0(this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List A(Data this$0) {
            Intrinsics.j(this$0, "this$0");
            return UtilKt.e(this$0.L());
        }

        private final String B(Class jClass) {
            String simpleName = jClass.getSimpleName();
            Method enclosingMethod = jClass.getEnclosingMethod();
            if (enclosingMethod != null) {
                Intrinsics.g(simpleName);
                return StringsKt__StringsKt.O0(simpleName, enclosingMethod.getName() + '$', null, 2, null);
            }
            Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
            if (enclosingConstructor == null) {
                Intrinsics.g(simpleName);
                return StringsKt__StringsKt.N0(simpleName, '$', null, 2, null);
            }
            Intrinsics.g(simpleName);
            return StringsKt__StringsKt.O0(simpleName, enclosingConstructor.getName() + '$', null, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List C(KClassImpl this$0) {
            Intrinsics.j(this$0, "this$0");
            Collection collectionB = this$0.B();
            ArrayList arrayList = new ArrayList(kotlin.collections.g.v(collectionB, 10));
            Iterator<T> it = collectionB.iterator();
            while (it.hasNext()) {
                arrayList.add(new KFunctionImpl(this$0, (ConstructorDescriptor) it.next()));
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List D(Data this$0) {
            Intrinsics.j(this$0, "this$0");
            return CollectionsKt___CollectionsKt.A0(this$0.J(), this$0.K());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection E(KClassImpl this$0) {
            Intrinsics.j(this$0, "this$0");
            return this$0.E(this$0.V(), KDeclarationContainerImpl.MemberBelonginess.DECLARED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection F(KClassImpl this$0) {
            Intrinsics.j(this$0, "this$0");
            return this$0.E(this$0.W(), KDeclarationContainerImpl.MemberBelonginess.DECLARED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ClassDescriptor G(KClassImpl this$0) {
            Intrinsics.j(this$0, "this$0");
            ClassId classIdS = this$0.S();
            RuntimeModuleData runtimeModuleDataB = ((Data) this$0.getData().getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String()).b();
            ClassDescriptor classDescriptorB = (classIdS.i() && this$0.getJClass().isAnnotationPresent(Metadata.class)) ? runtimeModuleDataB.a().b(classIdS) : FindClassInModuleKt.b(runtimeModuleDataB.b(), classIdS);
            return classDescriptorB == null ? this$0.Q(classIdS, runtimeModuleDataB) : classDescriptorB;
        }

        private final Collection K() {
            Object objB = this.declaredStaticMembers.b(this, f49289w[10]);
            Intrinsics.i(objB, "getValue(...)");
            return (Collection) objB;
        }

        private final Collection M() {
            Object objB = this.inheritedNonStaticMembers.b(this, f49289w[11]);
            Intrinsics.i(objB, "getValue(...)");
            return (Collection) objB;
        }

        private final Collection N() {
            Object objB = this.inheritedStaticMembers.b(this, f49289w[12]);
            Intrinsics.i(objB, "getValue(...)");
            return (Collection) objB;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection Q(KClassImpl this$0) {
            Intrinsics.j(this$0, "this$0");
            return this$0.E(this$0.V(), KDeclarationContainerImpl.MemberBelonginess.INHERITED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection R(KClassImpl this$0) {
            Intrinsics.j(this$0, "this$0");
            return this$0.E(this$0.W(), KDeclarationContainerImpl.MemberBelonginess.INHERITED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List S(Data this$0) {
            Intrinsics.j(this$0, "this$0");
            Collection collectionA = ResolutionScope.DefaultImpls.a(this$0.L().D(), null, null, 3, null);
            ArrayList<DeclarationDescriptor> arrayList = new ArrayList();
            for (T t6 : collectionA) {
                if (!DescriptorUtils.B((DeclarationDescriptor) t6)) {
                    arrayList.add(t6);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (DeclarationDescriptor declarationDescriptor : arrayList) {
                ClassDescriptor classDescriptor = declarationDescriptor instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptor : null;
                Class clsQ = classDescriptor != null ? UtilKt.q(classDescriptor) : null;
                KClassImpl kClassImpl = clsQ != null ? new KClassImpl(clsQ) : null;
                if (kClassImpl != null) {
                    arrayList2.add(kClassImpl);
                }
            }
            return arrayList2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object T(Data this$0, KClassImpl this$1) throws IllegalAccessException {
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(this$1, "this$1");
            ClassDescriptor classDescriptorL = this$0.L();
            if (classDescriptorL.getKind() != ClassKind.OBJECT) {
                return null;
            }
            Object obj = ((!classDescriptorL.i0() || CompanionObjectMappingUtilsKt.a(CompanionObjectMapping.f49488a, classDescriptorL)) ? this$1.getJClass().getDeclaredField("INSTANCE") : this$1.getJClass().getEnclosingClass().getDeclaredField(classDescriptorL.getName().f())).get(null);
            Intrinsics.h(obj, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl.Data.objectInstance_delegate$lambda$11");
            return obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String U(KClassImpl this$0) {
            Intrinsics.j(this$0, "this$0");
            if (this$0.getJClass().isAnonymousClass()) {
                return null;
            }
            ClassId classIdS = this$0.S();
            if (classIdS.i()) {
                return null;
            }
            return classIdS.a().b();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List V(Data this$0) {
            Intrinsics.j(this$0, "this$0");
            Collection<ClassDescriptor> collectionS = this$0.L().S();
            Intrinsics.i(collectionS, "getSealedSubclasses(...)");
            ArrayList arrayList = new ArrayList();
            for (ClassDescriptor classDescriptor : collectionS) {
                Intrinsics.h(classDescriptor, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                Class clsQ = UtilKt.q(classDescriptor);
                KClassImpl kClassImpl = clsQ != null ? new KClassImpl(clsQ) : null;
                if (kClassImpl != null) {
                    arrayList.add(kClassImpl);
                }
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String W(KClassImpl this$0, Data this$1) {
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(this$1, "this$1");
            if (this$0.getJClass().isAnonymousClass()) {
                return null;
            }
            ClassId classIdS = this$0.S();
            if (classIdS.i()) {
                return this$1.B(this$0.getJClass());
            }
            String strF = classIdS.h().f();
            Intrinsics.i(strF, "asString(...)");
            return strF;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List X(Data this$0, KClassImpl this$1) {
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(this$1, "this$1");
            Collection<KotlinType> collectionE = this$0.L().k().e();
            Intrinsics.i(collectionE, "getSupertypes(...)");
            ArrayList arrayList = new ArrayList(collectionE.size());
            for (KotlinType kotlinType : collectionE) {
                Intrinsics.g(kotlinType);
                arrayList.add(new KTypeImpl(kotlinType, new c0(kotlinType, this$0, this$1)));
            }
            if (!KotlinBuiltIns.u0(this$0.L())) {
                if (arrayList.isEmpty()) {
                    SimpleType simpleTypeI = DescriptorUtilsKt.m(this$0.L()).i();
                    Intrinsics.i(simpleTypeI, "getAnyType(...)");
                    arrayList.add(new KTypeImpl(simpleTypeI, d0.f49461b));
                } else {
                    Iterator<T> it = arrayList.iterator();
                    while (it.hasNext()) {
                        ClassKind kind = DescriptorUtils.e(((KTypeImpl) it.next()).getType()).getKind();
                        Intrinsics.i(kind, "getKind(...)");
                        if (kind == ClassKind.INTERFACE || kind == ClassKind.ANNOTATION_CLASS) {
                        }
                    }
                    SimpleType simpleTypeI2 = DescriptorUtilsKt.m(this$0.L()).i();
                    Intrinsics.i(simpleTypeI2, "getAnyType(...)");
                    arrayList.add(new KTypeImpl(simpleTypeI2, d0.f49461b));
                }
            }
            return CollectionsKt.c(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Type Y(KotlinType kotlinType, Data this$0, KClassImpl this$1) {
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(this$1, "this$1");
            ClassifierDescriptor classifierDescriptorC = kotlinType.H0().c();
            if (!(classifierDescriptorC instanceof ClassDescriptor)) {
                throw new KotlinReflectionInternalError("Supertype not a class: " + classifierDescriptorC);
            }
            Class clsQ = UtilKt.q((ClassDescriptor) classifierDescriptorC);
            if (clsQ == null) {
                throw new KotlinReflectionInternalError("Unsupported superclass of " + this$0 + ": " + classifierDescriptorC);
            }
            if (Intrinsics.e(this$1.getJClass().getSuperclass(), clsQ)) {
                Type genericSuperclass = this$1.getJClass().getGenericSuperclass();
                Intrinsics.g(genericSuperclass);
                return genericSuperclass;
            }
            Class<?>[] interfaces = this$1.getJClass().getInterfaces();
            Intrinsics.i(interfaces, "getInterfaces(...)");
            int iU = ArraysKt___ArraysKt.U(interfaces, clsQ);
            if (iU >= 0) {
                Type type = this$1.getJClass().getGenericInterfaces()[iU];
                Intrinsics.g(type);
                return type;
            }
            throw new KotlinReflectionInternalError("No superclass of " + this$0 + " in Java reflection for " + classifierDescriptorC);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Type Z() {
            return Object.class;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List a0(Data this$0, KClassImpl this$1) {
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(this$1, "this$1");
            List listQ = this$0.L().q();
            Intrinsics.i(listQ, "getDeclaredTypeParameters(...)");
            List<TypeParameterDescriptor> list = listQ;
            ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
            for (TypeParameterDescriptor typeParameterDescriptor : list) {
                Intrinsics.g(typeParameterDescriptor);
                arrayList.add(new KTypeParameterImpl(this$1, typeParameterDescriptor));
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List x(Data this$0) {
            Intrinsics.j(this$0, "this$0");
            return CollectionsKt___CollectionsKt.A0(this$0.H(), this$0.I());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List y(Data this$0) {
            Intrinsics.j(this$0, "this$0");
            return CollectionsKt___CollectionsKt.A0(this$0.J(), this$0.M());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List z(Data this$0) {
            Intrinsics.j(this$0, "this$0");
            return CollectionsKt___CollectionsKt.A0(this$0.K(), this$0.N());
        }

        public final Collection H() {
            Object objB = this.allNonStaticMembers.b(this, f49289w[13]);
            Intrinsics.i(objB, "getValue(...)");
            return (Collection) objB;
        }

        public final Collection I() {
            Object objB = this.allStaticMembers.b(this, f49289w[14]);
            Intrinsics.i(objB, "getValue(...)");
            return (Collection) objB;
        }

        public final Collection J() {
            Object objB = this.declaredNonStaticMembers.b(this, f49289w[9]);
            Intrinsics.i(objB, "getValue(...)");
            return (Collection) objB;
        }

        public final ClassDescriptor L() {
            Object objB = this.descriptor.b(this, f49289w[0]);
            Intrinsics.i(objB, "getValue(...)");
            return (ClassDescriptor) objB;
        }

        public final String O() {
            return (String) this.qualifiedName.b(this, f49289w[3]);
        }

        public final String P() {
            return (String) this.simpleName.b(this, f49289w[2]);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49309a;

        static {
            int[] iArr = new int[KotlinClassHeader.Kind.values().length];
            try {
                iArr[KotlinClassHeader.Kind.FILE_FACADE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KotlinClassHeader.Kind.MULTIFILE_CLASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KotlinClassHeader.Kind.MULTIFILE_CLASS_PART.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[KotlinClassHeader.Kind.SYNTHETIC_CLASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[KotlinClassHeader.Kind.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[KotlinClassHeader.Kind.CLASS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f49309a = iArr;
        }
    }

    /* synthetic */ class a extends FunctionReference implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f49310b = new a();

        a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PropertyDescriptor invoke(MemberDeserializer p6, ProtoBuf.Property p7) {
            Intrinsics.j(p6, "p0");
            Intrinsics.j(p7, "p1");
            return p6.u(p7);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "loadProperty";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.b(MemberDeserializer.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;";
        }
    }

    public KClassImpl(Class jClass) {
        Intrinsics.j(jClass, "jClass");
        this.jClass = jClass;
        this.data = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.PUBLICATION, new s(this));
    }

    private final ClassDescriptor P(ClassId classId, RuntimeModuleData moduleData) {
        final ClassDescriptorImpl classDescriptorImpl = new ClassDescriptorImpl(new EmptyPackageFragmentDescriptor(moduleData.b(), classId.f()), classId.h(), Modality.FINAL, ClassKind.CLASS, kotlin.collections.e.e(moduleData.b().m().h().p()), SourceElement.f49767a, false, moduleData.a().u());
        final StorageManager storageManagerU = moduleData.a().u();
        classDescriptorImpl.F0(new GivenFunctionsMemberScope(classDescriptorImpl, storageManagerU) { // from class: kotlin.reflect.jvm.internal.KClassImpl$createSyntheticClass$1$1
            @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope
            protected List j() {
                return kotlin.collections.f.k();
            }
        }, kotlin.collections.x.e(), null);
        return classDescriptorImpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ClassDescriptor Q(ClassId classId, RuntimeModuleData moduleData) {
        KotlinClassHeader kotlinClassHeaderC;
        if (getJClass().isSynthetic()) {
            return P(classId, moduleData);
        }
        ReflectKotlinClass reflectKotlinClassA = ReflectKotlinClass.f50057c.a(getJClass());
        KotlinClassHeader.Kind kindC = (reflectKotlinClassA == null || (kotlinClassHeaderC = reflectKotlinClassA.c()) == null) ? null : kotlinClassHeaderC.c();
        switch (kindC == null ? -1 : WhenMappings.f49309a[kindC.ordinal()]) {
            case -1:
            case 6:
                throw new KotlinReflectionInternalError("Unresolved class: " + getJClass() + " (kind = " + kindC + ')');
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
            case 2:
            case 3:
            case 4:
                return P(classId, moduleData);
            case 5:
                throw new KotlinReflectionInternalError("Unknown class: " + getJClass() + " (kind = " + kindC + ')');
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Data R(KClassImpl this$0) {
        Intrinsics.j(this$0, "this$0");
        return new Data();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ClassId S() {
        return RuntimeTypeMapper.f49391a.c(getJClass());
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    public Collection B() {
        ClassDescriptor classDescriptorB = b();
        if (classDescriptorB.getKind() == ClassKind.INTERFACE || classDescriptorB.getKind() == ClassKind.OBJECT) {
            return kotlin.collections.f.k();
        }
        Collection collectionL = classDescriptorB.l();
        Intrinsics.i(collectionL, "getConstructors(...)");
        return collectionL;
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    public Collection C(Name name) {
        Intrinsics.j(name, "name");
        MemberScope memberScopeV = V();
        NoLookupLocation noLookupLocation = NoLookupLocation.FROM_REFLECTION;
        return CollectionsKt___CollectionsKt.A0(memberScopeV.b(name, noLookupLocation), W().b(name, noLookupLocation));
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    public PropertyDescriptor D(int index) {
        Class<?> declaringClass;
        if (Intrinsics.e(getJClass().getSimpleName(), "DefaultImpls") && (declaringClass = getJClass().getDeclaringClass()) != null && declaringClass.isInterface()) {
            KClass kClassE = JvmClassMappingKt.e(declaringClass);
            Intrinsics.h(kClassE, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
            return ((KClassImpl) kClassE).D(index);
        }
        ClassDescriptor classDescriptorB = b();
        DeserializedClassDescriptor deserializedClassDescriptor = classDescriptorB instanceof DeserializedClassDescriptor ? (DeserializedClassDescriptor) classDescriptorB : null;
        if (deserializedClassDescriptor == null) {
            return null;
        }
        ProtoBuf.Class classZ0 = deserializedClassDescriptor.Z0();
        GeneratedMessageLite.GeneratedExtension classLocalVariable = JvmProtoBuf.f51281j;
        Intrinsics.i(classLocalVariable, "classLocalVariable");
        ProtoBuf.Property property = (ProtoBuf.Property) ProtoBufUtilKt.b(classZ0, classLocalVariable, index);
        if (property != null) {
            return (PropertyDescriptor) UtilKt.h(getJClass(), property, deserializedClassDescriptor.Y0().g(), deserializedClassDescriptor.Y0().j(), deserializedClassDescriptor.b1(), a.f49310b);
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    public Collection G(Name name) {
        Intrinsics.j(name, "name");
        MemberScope memberScopeV = V();
        NoLookupLocation noLookupLocation = NoLookupLocation.FROM_REFLECTION;
        return CollectionsKt___CollectionsKt.A0(memberScopeV.c(name, noLookupLocation), W().c(name, noLookupLocation));
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public final Lazy getData() {
        return this.data;
    }

    @Override // kotlin.reflect.jvm.internal.KClassifierImpl
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor getDescriptor() {
        return ((Data) this.data.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String()).L();
    }

    public final MemberScope V() {
        return b().p().o();
    }

    public final MemberScope W() {
        MemberScope memberScopeP0 = b().p0();
        Intrinsics.i(memberScopeP0, "getStaticScope(...)");
        return memberScopeP0;
    }

    @Override // kotlin.jvm.internal.ClassBasedDeclarationContainer
    /* JADX INFO: renamed from: a, reason: from getter */
    public Class getJClass() {
        return this.jClass;
    }

    public boolean equals(Object other) {
        return (other instanceof KClassImpl) && Intrinsics.e(JvmClassMappingKt.c(this), JvmClassMappingKt.c((KClass) other));
    }

    public int hashCode() {
        return JvmClassMappingKt.c(this).hashCode();
    }

    @Override // kotlin.reflect.KClass
    public boolean r() {
        return b().r();
    }

    @Override // kotlin.reflect.KClass
    public String s() {
        return ((Data) this.data.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String()).O();
    }

    @Override // kotlin.reflect.KClass
    public boolean t(Object value) {
        Integer numG = ReflectClassUtilKt.g(getJClass());
        if (numG != null) {
            return TypeIntrinsics.m(value, numG.intValue());
        }
        Class clsK = ReflectClassUtilKt.k(getJClass());
        if (clsK == null) {
            clsK = getJClass();
        }
        return clsK.isInstance(value);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("class ");
        ClassId classIdS = S();
        FqName fqNameF = classIdS.f();
        if (fqNameF.d()) {
            str = "";
        } else {
            str = fqNameF.b() + '.';
        }
        String strB = classIdS.g().b();
        Intrinsics.i(strB, "asString(...)");
        sb.append(str + kotlin.text.m.D(strB, '.', '$', false, 4, null));
        return sb.toString();
    }

    @Override // kotlin.reflect.KClass
    public String u() {
        return ((Data) this.data.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String()).P();
    }
}
