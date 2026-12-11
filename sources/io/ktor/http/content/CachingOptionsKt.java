package io.ktor.http.content;

import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import p000.C1337dz;
import p000.fm3;
import p000.mm4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CachingOptionsKt {
    private static final AttributeKey<CachingOptions> CachingProperty;

    static {
        mm4 mm4VarM3702b;
        C1337dz c1337dzM3701a = fm3.m3701a(CachingOptions.class);
        try {
            mm4VarM3702b = fm3.m3702b(CachingOptions.class);
        } catch (Throwable unused) {
            mm4VarM3702b = null;
        }
        CachingProperty = new AttributeKey<>("Caching", new TypeInfo(c1337dzM3701a, mm4VarM3702b));
    }

    public static final CachingOptions getCaching(OutgoingContent outgoingContent) {
        outgoingContent.getClass();
        return (CachingOptions) outgoingContent.getProperty(CachingProperty);
    }

    public static final AttributeKey<CachingOptions> getCachingProperty() {
        return CachingProperty;
    }

    public static final void setCaching(OutgoingContent outgoingContent, CachingOptions cachingOptions) {
        outgoingContent.getClass();
        outgoingContent.setProperty(CachingProperty, cachingOptions);
    }
}
