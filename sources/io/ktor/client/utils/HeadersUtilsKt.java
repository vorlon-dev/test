package io.ktor.client.utils;

import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMethod;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.p007io.InternalAPI;
import java.util.ArrayList;
import java.util.List;
import p000.C1337dz;
import p000.cb1;
import p000.fm3;
import p000.mm4;
import p000.t42;
import p000.v42;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HeadersUtilsKt {
    private static final AttributeKey<List<String>> DecompressionListAttribute;

    static {
        mm4 mm4Var;
        C1337dz c1337dzM3701a = fm3.m3701a(List.class);
        try {
            t42 t42Var = v42.Companion;
            mm4 mm4VarM3702b = fm3.m3702b(String.class);
            t42Var.getClass();
            mm4 mm4VarM3703c = fm3.m3703c(List.class, t42.m9939a(mm4VarM3702b));
            fm3.f5138a.getClass();
            mm4Var = new mm4(mm4VarM3703c.f10696a, mm4VarM3703c.f10697b, mm4VarM3703c.f10698c | 2);
        } catch (Throwable unused) {
            mm4Var = null;
        }
        DecompressionListAttribute = new AttributeKey<>("DecompressionListAttribute", new TypeInfo(c1337dzM3701a, mm4Var));
    }

    @InternalAPI
    public static final void dropCompressionHeaders(HeadersBuilder headersBuilder, HttpMethod httpMethod, Attributes attributes, boolean z) {
        headersBuilder.getClass();
        httpMethod.getClass();
        attributes.getClass();
        HttpMethod.Companion companion = HttpMethod.Companion;
        if (httpMethod.equals(companion.getHead()) || httpMethod.equals(companion.getOptions())) {
            return;
        }
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        String str = headersBuilder.get(httpHeaders.getContentEncoding());
        if (str != null) {
            ((List) attributes.computeIfAbsent(DecompressionListAttribute, new cb1(9))).add(str);
        } else if (!z) {
            return;
        }
        headersBuilder.remove(httpHeaders.getContentEncoding());
        headersBuilder.remove(httpHeaders.getContentLength());
    }

    public static /* synthetic */ void dropCompressionHeaders$default(HeadersBuilder headersBuilder, HttpMethod httpMethod, Attributes attributes, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        dropCompressionHeaders(headersBuilder, httpMethod, attributes, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List dropCompressionHeaders$lambda$0() {
        return new ArrayList();
    }
}
