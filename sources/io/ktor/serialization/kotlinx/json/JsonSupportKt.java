package io.ktor.serialization.kotlinx.json;

import io.ktor.http.ContentType;
import io.ktor.serialization.Configuration;
import io.ktor.serialization.kotlinx.KotlinxSerializationConverterKt;
import kotlin.Unit;
import p000.AbstractC2606oe;
import p000.f22;
import p000.i22;
import p000.ui1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class JsonSupportKt {
    private static final f22 DefaultJson = AbstractC2606oe.m8072a(new ui1(29));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DefaultJson$lambda$0(i22 i22Var) {
        i22Var.getClass();
        i22Var.f6930a = true;
        i22Var.f6933d = true;
        i22Var.f6934e = true;
        i22Var.f6935f = true;
        return Unit.INSTANCE;
    }

    public static final f22 getDefaultJson() {
        return DefaultJson;
    }

    public static final void json(Configuration configuration, f22 f22Var, ContentType contentType) {
        configuration.getClass();
        f22Var.getClass();
        contentType.getClass();
        KotlinxSerializationConverterKt.serialization(configuration, contentType, f22Var);
    }

    public static /* synthetic */ void json$default(Configuration configuration, f22 f22Var, ContentType contentType, int i, Object obj) {
        if ((i & 1) != 0) {
            f22Var = DefaultJson;
        }
        if ((i & 2) != 0) {
            contentType = ContentType.Application.INSTANCE.getJson();
        }
        json(configuration, f22Var, contentType);
    }

    public static final void jsonIo(Configuration configuration, f22 f22Var, ContentType contentType) {
        configuration.getClass();
        f22Var.getClass();
        contentType.getClass();
        Configuration.DefaultImpls.register$default(configuration, contentType, new ExperimentalJsonConverter(f22Var), null, 4, null);
    }

    public static /* synthetic */ void jsonIo$default(Configuration configuration, f22 f22Var, ContentType contentType, int i, Object obj) {
        if ((i & 1) != 0) {
            f22Var = DefaultJson;
        }
        if ((i & 2) != 0) {
            contentType = ContentType.Application.INSTANCE.getJson();
        }
        jsonIo(configuration, f22Var, contentType);
    }
}
