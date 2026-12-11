package io.ktor.http.content;

import io.ktor.http.ContentType;
import io.ktor.http.HttpStatusCode;
import io.ktor.utils.p007io.ByteWriteChannel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.ba1;
import p000.si0;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ChannelWriterContent extends OutgoingContent.WriteChannelContent {
    private final ba1 body;
    private final Long contentLength;
    private final ContentType contentType;
    private final HttpStatusCode status;

    public /* synthetic */ ChannelWriterContent(ba1 ba1Var, ContentType contentType, HttpStatusCode httpStatusCode, Long l, int i, si0 si0Var) {
        this(ba1Var, contentType, (i & 4) != 0 ? null : httpStatusCode, (i & 8) != 0 ? null : l);
    }

    @Override // io.ktor.http.content.OutgoingContent
    public Long getContentLength() {
        return this.contentLength;
    }

    @Override // io.ktor.http.content.OutgoingContent
    public ContentType getContentType() {
        return this.contentType;
    }

    @Override // io.ktor.http.content.OutgoingContent
    public HttpStatusCode getStatus() {
        return this.status;
    }

    @Override // io.ktor.http.content.OutgoingContent.WriteChannelContent
    public Object writeTo(ByteWriteChannel byteWriteChannel, Continuation<? super Unit> continuation) {
        Object objInvoke = this.body.invoke(byteWriteChannel, continuation);
        return objInvoke == vz1.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
    }

    public ChannelWriterContent(ba1 ba1Var, ContentType contentType, HttpStatusCode httpStatusCode, Long l) {
        ba1Var.getClass();
        this.body = ba1Var;
        this.contentType = contentType;
        this.status = httpStatusCode;
        this.contentLength = l;
    }
}
