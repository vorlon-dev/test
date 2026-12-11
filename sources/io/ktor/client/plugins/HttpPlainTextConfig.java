package io.ktor.client.plugins;

import io.ktor.utils.p007io.KtorDsl;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import p000.C0522cg;
import p000.C2542my;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@KtorDsl
public final class HttpPlainTextConfig {
    private Charset sendCharset;
    private final Set<Charset> charsets = new LinkedHashSet();
    private final Map<Charset, Float> charsetQuality = new LinkedHashMap();
    private Charset responseCharsetFallback = C2542my.f10865b;

    public static /* synthetic */ void register$default(HttpPlainTextConfig httpPlainTextConfig, Charset charset, Float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = null;
        }
        httpPlainTextConfig.register(charset, f);
    }

    public final Map<Charset, Float> getCharsetQuality$ktor_client_core() {
        return this.charsetQuality;
    }

    public final Set<Charset> getCharsets$ktor_client_core() {
        return this.charsets;
    }

    public final Charset getResponseCharsetFallback() {
        return this.responseCharsetFallback;
    }

    public final Charset getSendCharset() {
        return this.sendCharset;
    }

    public final void register(Charset charset, Float f) {
        charset.getClass();
        if (f != null) {
            double dFloatValue = f.floatValue();
            if (0.0d > dFloatValue || dFloatValue > 1.0d) {
                C0522cg.m1953m("Check failed.");
                return;
            }
        }
        this.charsets.add(charset);
        Map<Charset, Float> map = this.charsetQuality;
        if (f == null) {
            map.remove(charset);
        } else {
            map.put(charset, f);
        }
    }

    public final void setResponseCharsetFallback(Charset charset) {
        charset.getClass();
        this.responseCharsetFallback = charset;
    }

    public final void setSendCharset(Charset charset) {
        this.sendCharset = charset;
    }
}
