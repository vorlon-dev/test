package io.ktor.http.content;

import io.ktor.http.ContentType;
import io.ktor.http.ContentTypesKt;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.cio.OutputStreamAdaptersKt;
import io.ktor.utils.p007io.ByteWriteChannel;
import java.io.Closeable;
import java.io.Writer;
import java.nio.charset.Charset;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.AbstractC3062yw;
import p000.C0522cg;
import p000.C2542my;
import p000.ba1;
import p000.kh0;
import p000.n91;
import p000.pa4;
import p000.si0;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class WriterContent extends OutgoingContent.WriteChannelContent {
    private final ba1 body;
    private final Long contentLength;
    private final ContentType contentType;
    private final HttpStatusCode status;

    /* JADX INFO: renamed from: io.ktor.http.content.WriterContent$writeTo$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.content.WriterContent$writeTo$2", m6770f = "WriterContent.kt", m6771l = {28}, m6772m = "invokeSuspend")
    public static final class C19842 extends pa4 implements n91 {
        final /* synthetic */ ByteWriteChannel $channel;
        final /* synthetic */ Charset $charset;
        Object L$0;
        int label;
        final /* synthetic */ WriterContent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19842(ByteWriteChannel byteWriteChannel, Charset charset, WriterContent writerContent, Continuation<? super C19842> continuation) {
            super(1, continuation);
            this.$channel = byteWriteChannel;
            this.$charset = charset;
            this.this$0 = writerContent;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C19842(this.$channel, this.$charset, this.this$0, continuation);
        }

        @Override // p000.n91
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C19842) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            Closeable closeable;
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                Writer writer = OutputStreamAdaptersKt.writer(this.$channel, this.$charset);
                try {
                    ba1 ba1Var = this.this$0.body;
                    this.L$0 = writer;
                    this.label = 1;
                    if (ba1Var.invoke(writer, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    closeable = writer;
                } catch (Throwable th2) {
                    th = th2;
                    closeable = writer;
                    throw th;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                closeable = (Closeable) this.L$0;
                try {
                    AbstractC2425a.m6890b(obj);
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        AbstractC3062yw.m11776e(closeable, th);
                        throw th4;
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
            AbstractC3062yw.m11776e(closeable, null);
            return Unit.INSTANCE;
        }
    }

    public WriterContent(ba1 ba1Var, ContentType contentType, HttpStatusCode httpStatusCode, Long l) {
        ba1Var.getClass();
        contentType.getClass();
        this.body = ba1Var;
        this.contentType = contentType;
        this.status = httpStatusCode;
        this.contentLength = l;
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
    public Object writeTo(ByteWriteChannel byteWriteChannel, Continuation<? super Unit> continuation) throws Throwable {
        Charset charset = ContentTypesKt.charset(getContentType());
        if (charset == null) {
            charset = C2542my.f10865b;
        }
        Object objWithBlocking = BlockingBridgeKt.withBlocking(new C19842(byteWriteChannel, charset, this, null), continuation);
        return objWithBlocking == vz1.getCOROUTINE_SUSPENDED() ? objWithBlocking : Unit.INSTANCE;
    }

    public /* synthetic */ WriterContent(ba1 ba1Var, ContentType contentType, HttpStatusCode httpStatusCode, Long l, int i, si0 si0Var) {
        this(ba1Var, contentType, (i & 4) != 0 ? null : httpStatusCode, (i & 8) != 0 ? null : l);
    }
}
