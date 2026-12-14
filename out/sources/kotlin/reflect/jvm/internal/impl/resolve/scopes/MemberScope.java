package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import java.util.Set;
import kotlin.collections.x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
public interface MemberScope extends ResolutionScope {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f51822a = Companion.f51823a;

    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f51823a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Function1 f51824b = c.f51841b;

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean a(Name it) {
            Intrinsics.j(it, "it");
            return true;
        }

        public final Function1 c() {
            return f51824b;
        }
    }

    public static final class DefaultImpls {
    }

    public static final class Empty extends MemberScopeImpl {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Empty f51825b = new Empty();

        private Empty() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        public Set a() {
            return x.e();
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        public Set d() {
            return x.e();
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        public Set e() {
            return x.e();
        }
    }

    Set a();

    Collection b(Name name, LookupLocation lookupLocation);

    Collection c(Name name, LookupLocation lookupLocation);

    Set d();

    Set e();
}
