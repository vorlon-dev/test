package io.ktor.serialization.kotlinx;

import io.ktor.http.ContentType;
import io.ktor.serialization.Configuration;
import p000.InterfaceC2754rp;
import p000.b74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinxSerializationConverterKt {
    public static final void serialization(Configuration configuration, ContentType contentType, InterfaceC2754rp interfaceC2754rp) {
        configuration.getClass();
        contentType.getClass();
        interfaceC2754rp.getClass();
        Configuration.DefaultImpls.register$default(configuration, contentType, new KotlinxSerializationConverter(interfaceC2754rp), null, 4, null);
    }

    public static final void serialization(Configuration configuration, ContentType contentType, b74 b74Var) {
        configuration.getClass();
        contentType.getClass();
        b74Var.getClass();
        Configuration.DefaultImpls.register$default(configuration, contentType, new KotlinxSerializationConverter(b74Var), null, 4, null);
    }
}
