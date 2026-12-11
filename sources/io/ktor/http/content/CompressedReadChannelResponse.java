package io.ktor.http.content;

import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.AttributeKey;
import io.ktor.util.ContentEncoder;
import io.ktor.util.StringValuesKt;
import io.ktor.utils.p007io.ByteReadChannel;
import p000.fa0;
import p000.i62;
import p000.l91;
import p000.n32;
import p000.tx3;
import p000.w52;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
final class CompressedReadChannelResponse extends OutgoingContent.ReadChannelContent {
    private final fa0 coroutineContext;
    private final l91 delegateChannel;
    private final ContentEncoder encoder;
    private final w52 headers$delegate;
    private final OutgoingContent original;

    public CompressedReadChannelResponse(OutgoingContent outgoingContent, l91 l91Var, ContentEncoder contentEncoder, fa0 fa0Var) {
        outgoingContent.getClass();
        l91Var.getClass();
        contentEncoder.getClass();
        fa0Var.getClass();
        this.original = outgoingContent;
        this.delegateChannel = l91Var;
        this.encoder = contentEncoder;
        this.coroutineContext = fa0Var;
        this.headers$delegate = tx3.m10190r(i62.f6986b, new C1985a(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Headers headers_delegate$lambda$2(CompressedReadChannelResponse compressedReadChannelResponse) {
        String acceptEncoding;
        Headers.Companion companion = Headers.Companion;
        int i = 0;
        HeadersBuilder headersBuilder = new HeadersBuilder(i, 1, null);
        StringValuesKt.appendFiltered$default(headersBuilder, compressedReadChannelResponse.original.getHeaders(), false, new C1986b(i), 2, null);
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        headersBuilder.append(httpHeaders.getContentEncoding(), compressedReadChannelResponse.encoder.getName());
        String vary = httpHeaders.getVary();
        String str = compressedReadChannelResponse.original.getHeaders().get(httpHeaders.getVary());
        if (str != null) {
            StringBuilder sbM7641q = n32.m7641q(str, ", ");
            sbM7641q.append(httpHeaders.getAcceptEncoding());
            acceptEncoding = sbM7641q.toString();
        } else {
            acceptEncoding = httpHeaders.getAcceptEncoding();
        }
        headersBuilder.append(vary, acceptEncoding);
        return headersBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean headers_delegate$lambda$2$lambda$1$lambda$0(String str, String str2) {
        str.getClass();
        str2.getClass();
        return !str.equalsIgnoreCase(HttpHeaders.INSTANCE.getContentLength());
    }

    @Override // io.ktor.http.content.OutgoingContent
    public Long getContentLength() {
        Long contentLength = this.original.getContentLength();
        if (contentLength != null) {
            Long lPredictCompressedLength = this.encoder.predictCompressedLength(contentLength.longValue());
            if (lPredictCompressedLength != null && lPredictCompressedLength.longValue() >= 0) {
                return lPredictCompressedLength;
            }
        }
        return null;
    }

    @Override // io.ktor.http.content.OutgoingContent
    public ContentType getContentType() {
        return this.original.getContentType();
    }

    public final fa0 getCoroutineContext() {
        return this.coroutineContext;
    }

    public final l91 getDelegateChannel() {
        return this.delegateChannel;
    }

    public final ContentEncoder getEncoder() {
        return this.encoder;
    }

    @Override // io.ktor.http.content.OutgoingContent
    public Headers getHeaders() {
        return (Headers) this.headers$delegate.getValue();
    }

    public final OutgoingContent getOriginal() {
        return this.original;
    }

    @Override // io.ktor.http.content.OutgoingContent
    public <T> T getProperty(AttributeKey<T> attributeKey) {
        attributeKey.getClass();
        return (T) this.original.getProperty(attributeKey);
    }

    @Override // io.ktor.http.content.OutgoingContent
    public HttpStatusCode getStatus() {
        return this.original.getStatus();
    }

    @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
    public ByteReadChannel readFrom() {
        return this.encoder.encode((ByteReadChannel) this.delegateChannel.invoke(), this.coroutineContext);
    }

    @Override // io.ktor.http.content.OutgoingContent
    public <T> void setProperty(AttributeKey<T> attributeKey, T t) {
        attributeKey.getClass();
        this.original.setProperty(attributeKey, t);
    }
}
