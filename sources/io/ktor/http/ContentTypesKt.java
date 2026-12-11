package io.ktor.http;

import io.ktor.http.auth.HttpAuthHeader;
import io.ktor.utils.p007io.charsets.CharsetJVMKt;
import java.nio.charset.Charset;
import java.util.Locale;
import p000.C2542my;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ContentTypesKt {
    public static final Charset charset(HeaderValueWithParameters headerValueWithParameters) {
        headerValueWithParameters.getClass();
        String strParameter = headerValueWithParameters.parameter(HttpAuthHeader.Parameters.Charset);
        if (strParameter == null) {
            return null;
        }
        try {
            return CharsetJVMKt.forName(C2542my.f10864a, strParameter);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static final ContentType withCharset(ContentType contentType, Charset charset) {
        contentType.getClass();
        charset.getClass();
        return contentType.withParameter(HttpAuthHeader.Parameters.Charset, CharsetJVMKt.getName(charset));
    }

    public static final ContentType withCharsetIfNeeded(ContentType contentType, Charset charset) {
        contentType.getClass();
        charset.getClass();
        String lowerCase = contentType.getContentType().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return !lowerCase.equals("text") ? contentType : contentType.withParameter(HttpAuthHeader.Parameters.Charset, CharsetJVMKt.getName(charset));
    }
}
