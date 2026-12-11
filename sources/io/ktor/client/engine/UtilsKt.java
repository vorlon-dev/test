package io.ktor.client.engine;

import io.ktor.client.utils.HeadersKt;
import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.PlatformUtils;
import io.ktor.utils.p007io.InternalAPI;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C2845ts;
import p000.ba1;
import p000.da0;
import p000.f12;
import p000.fa0;
import p000.h10;
import p000.i15;
import p000.l74;
import p000.n91;
import p000.nz1;
import p000.on0;
import p000.xp0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class UtilsKt {
    private static final Set<String> DATE_HEADERS;
    private static final String KTOR_DEFAULT_USER_AGENT = "ktor-client";

    static {
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        DATE_HEADERS = i15.m4789u(httpHeaders.getDate(), httpHeaders.getExpires(), httpHeaders.getLastModified(), httpHeaders.getIfModifiedSince(), httpHeaders.getIfUnmodifiedSince());
    }

    public static final Object attachToUserJob(f12 f12Var, Continuation<? super Unit> continuation) {
        f12 f12Var2 = (f12) continuation.getContext().get(xp0.f19105d);
        if (f12Var2 == null) {
            return Unit.INSTANCE;
        }
        f12Var.invokeOnCompletion(new C18122(f12Var2.invokeOnCompletion(true, true, new UtilsKt$attachToUserJob$cleanupHandler$1(f12Var))));
        return Unit.INSTANCE;
    }

    private static final Object attachToUserJob$$forInline(f12 f12Var, Continuation<? super Unit> continuation) {
        throw null;
    }

    @InternalAPI
    public static final Object callContext(Continuation<? super fa0> continuation) {
        da0 da0Var = continuation.getContext().get(KtorCallContextElement.Companion);
        da0Var.getClass();
        return ((KtorCallContextElement) da0Var).getCallContext();
    }

    public static final String getKTOR_DEFAULT_USER_AGENT() {
        return KTOR_DEFAULT_USER_AGENT;
    }

    @InternalAPI
    public static final void mergeHeaders(Headers headers, OutgoingContent outgoingContent, ba1 ba1Var) {
        String string;
        String string2;
        headers.getClass();
        outgoingContent.getClass();
        ba1Var.getClass();
        HeadersKt.buildHeaders(new C2845ts(14, headers, outgoingContent)).forEach(new l74(ba1Var, 1));
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        if (headers.get(httpHeaders.getUserAgent()) == null && outgoingContent.getHeaders().get(httpHeaders.getUserAgent()) == null && needUserAgent()) {
            ba1Var.invoke(httpHeaders.getUserAgent(), KTOR_DEFAULT_USER_AGENT);
        }
        ContentType contentType = outgoingContent.getContentType();
        if ((contentType == null || (string = contentType.toString()) == null) && (string = outgoingContent.getHeaders().get(httpHeaders.getContentType())) == null) {
            string = headers.get(httpHeaders.getContentType());
        }
        Long contentLength = outgoingContent.getContentLength();
        if ((contentLength == null || (string2 = contentLength.toString()) == null) && (string2 = outgoingContent.getHeaders().get(httpHeaders.getContentLength())) == null) {
            string2 = headers.get(httpHeaders.getContentLength());
        }
        if (string != null) {
            ba1Var.invoke(httpHeaders.getContentType(), string);
        }
        if (string2 != null) {
            ba1Var.invoke(httpHeaders.getContentLength(), string2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mergeHeaders$lambda$0(Headers headers, OutgoingContent outgoingContent, HeadersBuilder headersBuilder) {
        headersBuilder.getClass();
        headersBuilder.appendAll(headers);
        headersBuilder.appendAll(outgoingContent.getHeaders());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mergeHeaders$lambda$2(ba1 ba1Var, String str, List list) {
        str.getClass();
        list.getClass();
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        if (nz1.m7903b(httpHeaders.getContentLength(), str)) {
            return Unit.INSTANCE;
        }
        if (nz1.m7903b(httpHeaders.getContentType(), str)) {
            return Unit.INSTANCE;
        }
        if (DATE_HEADERS.contains(str)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ba1Var.invoke(str, (String) it.next());
            }
        } else {
            ba1Var.invoke(str, h10.m4367I0(list, nz1.m7903b(httpHeaders.getCookie(), str) ? "; " : ",", null, null, null, 62));
        }
        return Unit.INSTANCE;
    }

    private static final boolean needUserAgent() {
        return !PlatformUtils.INSTANCE.getIS_BROWSER();
    }

    /* JADX INFO: renamed from: io.ktor.client.engine.UtilsKt$attachToUserJob$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C18122 implements n91 {
        final /* synthetic */ on0 $cleanupHandler;

        public C18122(on0 on0Var) {
            this.$cleanupHandler = on0Var;
        }

        @Override // p000.n91
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th) {
            this.$cleanupHandler.dispose();
        }
    }

    @InternalAPI
    public static /* synthetic */ void getKTOR_DEFAULT_USER_AGENT$annotations() {
    }
}
