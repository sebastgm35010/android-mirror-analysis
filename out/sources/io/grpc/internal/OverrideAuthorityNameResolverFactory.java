package io.grpc.internal;

import io.grpc.NameResolver;
import java.net.URI;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes7.dex */
final class OverrideAuthorityNameResolverFactory extends NameResolver.Factory {
    private final String authorityOverride;
    private final NameResolver.Factory delegate;

    OverrideAuthorityNameResolverFactory(NameResolver.Factory factory, String str) {
        this.delegate = factory;
        this.authorityOverride = str;
    }

    @Override // io.grpc.NameResolver.Factory
    public String getDefaultScheme() {
        return this.delegate.getDefaultScheme();
    }

    @Override // io.grpc.NameResolver.Factory
    @Nullable
    public NameResolver newNameResolver(URI uri, NameResolver.Args args) {
        NameResolver nameResolverNewNameResolver = this.delegate.newNameResolver(uri, args);
        if (nameResolverNewNameResolver == null) {
            return null;
        }
        return new ForwardingNameResolver(nameResolverNewNameResolver) { // from class: io.grpc.internal.OverrideAuthorityNameResolverFactory.1
            @Override // io.grpc.internal.ForwardingNameResolver, io.grpc.NameResolver
            public String getServiceAuthority() {
                return OverrideAuthorityNameResolverFactory.this.authorityOverride;
            }
        };
    }
}
