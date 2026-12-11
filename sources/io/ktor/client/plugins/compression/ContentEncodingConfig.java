package io.ktor.client.plugins.compression;

import io.ktor.util.CaseInsensitiveMap;
import io.ktor.util.ContentEncoder;
import io.ktor.util.DeflateEncoder;
import io.ktor.util.GZipEncoder;
import io.ktor.util.IdentityEncoder;
import io.ktor.utils.p007io.KtorDsl;
import java.util.Locale;
import java.util.Map;
import p000.AbstractC2606oe;
import p000.gs0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@KtorDsl
public final class ContentEncodingConfig {
    private final Map<String, ContentEncoder> encoders = new CaseInsensitiveMap();
    private final Map<String, Float> qualityValues = new CaseInsensitiveMap();
    private Mode mode = Mode.DecompressResponse;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public enum Mode {
        CompressRequest(true, false),
        DecompressResponse(false, true),
        All(true, true);

        private static final /* synthetic */ gs0 $ENTRIES = AbstractC2606oe.m8104t(values());
        private final boolean request;
        private final boolean response;

        Mode(boolean z, boolean z2) {
            this.request = z;
            this.response = z2;
        }

        public static gs0 getEntries() {
            return $ENTRIES;
        }

        public final boolean getRequest$ktor_client_encoding() {
            return this.request;
        }

        public final boolean getResponse$ktor_client_encoding() {
            return this.response;
        }
    }

    public static /* synthetic */ void customEncoder$default(ContentEncodingConfig contentEncodingConfig, ContentEncoder contentEncoder, Float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = null;
        }
        contentEncodingConfig.customEncoder(contentEncoder, f);
    }

    public static /* synthetic */ void deflate$default(ContentEncodingConfig contentEncodingConfig, Float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = null;
        }
        contentEncodingConfig.deflate(f);
    }

    public static /* synthetic */ void gzip$default(ContentEncodingConfig contentEncodingConfig, Float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = null;
        }
        contentEncodingConfig.gzip(f);
    }

    public static /* synthetic */ void identity$default(ContentEncodingConfig contentEncodingConfig, Float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = null;
        }
        contentEncodingConfig.identity(f);
    }

    public final void customEncoder(ContentEncoder contentEncoder, Float f) {
        contentEncoder.getClass();
        String name = contentEncoder.getName();
        Map<String, ContentEncoder> map = this.encoders;
        String lowerCase = name.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        map.put(lowerCase, contentEncoder);
        Map<String, Float> map2 = this.qualityValues;
        if (f == null) {
            map2.remove(name);
        } else {
            map2.put(name, f);
        }
    }

    public final void deflate(Float f) {
        customEncoder(DeflateEncoder.INSTANCE, f);
    }

    public final Map<String, ContentEncoder> getEncoders$ktor_client_encoding() {
        return this.encoders;
    }

    public final Mode getMode() {
        return this.mode;
    }

    public final Map<String, Float> getQualityValues$ktor_client_encoding() {
        return this.qualityValues;
    }

    public final void gzip(Float f) {
        customEncoder(GZipEncoder.INSTANCE, f);
    }

    public final void identity(Float f) {
        customEncoder(IdentityEncoder.INSTANCE, f);
    }

    public final void setMode(Mode mode) {
        mode.getClass();
        this.mode = mode;
    }
}
