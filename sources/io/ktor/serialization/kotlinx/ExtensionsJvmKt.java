package io.ktor.serialization.kotlinx;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import p000.e70;
import p000.m32;
import p000.tw3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ExtensionsJvmKt {
    private static final List<KotlinxSerializationExtensionProvider> providers;

    static {
        Iterator it = ServiceLoader.load(KotlinxSerializationExtensionProvider.class, KotlinxSerializationExtensionProvider.class.getClassLoader()).iterator();
        it.getClass();
        providers = tw3.m10162U(new e70(new m32(it, 1)));
    }

    public static final List<KotlinxSerializationExtensionProvider> getProviders() {
        return providers;
    }

    public static /* synthetic */ void getProviders$annotations() {
    }
}
