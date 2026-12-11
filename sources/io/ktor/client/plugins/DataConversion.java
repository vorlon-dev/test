package io.ktor.client.plugins;

import io.ktor.client.HttpClient;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import p000.C1337dz;
import p000.fm3;
import p000.mm4;
import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DataConversion implements HttpClientPlugin<io.ktor.util.converters.DataConversion.Configuration, io.ktor.util.converters.DataConversion> {
    public static final DataConversion INSTANCE = new DataConversion();
    private static final AttributeKey<io.ktor.util.converters.DataConversion> key;

    static {
        mm4 mm4VarM3702b;
        C1337dz c1337dzM3701a = fm3.m3701a(io.ktor.util.converters.DataConversion.class);
        try {
            mm4VarM3702b = fm3.m3702b(io.ktor.util.converters.DataConversion.class);
        } catch (Throwable unused) {
            mm4VarM3702b = null;
        }
        key = new AttributeKey<>("DataConversion", new TypeInfo(c1337dzM3701a, mm4VarM3702b));
    }

    private DataConversion() {
    }

    @Override // io.ktor.client.plugins.HttpClientPlugin
    public AttributeKey<io.ktor.util.converters.DataConversion> getKey() {
        return key;
    }

    @Override // io.ktor.client.plugins.HttpClientPlugin
    public void install(io.ktor.util.converters.DataConversion dataConversion, HttpClient httpClient) {
        dataConversion.getClass();
        httpClient.getClass();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.ktor.client.plugins.HttpClientPlugin
    public io.ktor.util.converters.DataConversion prepare(n91 n91Var) {
        n91Var.getClass();
        io.ktor.util.converters.DataConversion.Configuration configuration = new io.ktor.util.converters.DataConversion.Configuration();
        n91Var.invoke(configuration);
        return new io.ktor.util.converters.DataConversion(configuration);
    }
}
