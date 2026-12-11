package io.ktor.http.content;

import io.ktor.http.ContentType;
import io.ktor.http.HttpStatusCode;
import io.ktor.utils.p007io.ByteWriteChannel;
import io.ktor.utils.p007io.jvm.javaio.BlockingKt;
import java.io.Closeable;
import java.io.OutputStream;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.AbstractC3062yw;
import p000.C0522cg;
import p000.ba1;
import p000.kh0;
import p000.n91;
import p000.pa4;
import p000.si0;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class OutputStreamContent extends OutgoingContent.WriteChannelContent {
    private final ba1 body;
    private final Long contentLength;
    private final ContentType contentType;
    private final HttpStatusCode status;

    /* JADX INFO: renamed from: io.ktor.http.content.OutputStreamContent$writeTo$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.content.OutputStreamContent$writeTo$2", m6770f = "OutputStreamContent.kt", m6771l = {30}, m6772m = "invokeSuspend")
    public static final class C19832 extends pa4 implements n91 {
        final /* synthetic */ ByteWriteChannel $channel;
        Object L$0;
        int label;
        final /* synthetic */ OutputStreamContent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19832(ByteWriteChannel byteWriteChannel, OutputStreamContent outputStreamContent, Continuation<? super C19832> continuation) {
            super(1, continuation);
            this.$channel = byteWriteChannel;
            this.this$0 = outputStreamContent;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C19832(this.$channel, this.this$0, continuation);
        }

        @Override // p000.n91
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C19832) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            Closeable closeable;
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                OutputStream outputStream = BlockingKt.toOutputStream(this.$channel);
                try {
                    ba1 ba1Var = this.this$0.body;
                    this.L$0 = outputStream;
                    this.label = 1;
                    if (ba1Var.invoke(outputStream, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    closeable = outputStream;
                } catch (Throwable th2) {
                    th = th2;
                    closeable = outputStream;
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

    public OutputStreamContent(ba1 ba1Var, ContentType contentType, HttpStatusCode httpStatusCode, Long l) {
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
        Object objWithBlocking = BlockingBridgeKt.withBlocking(new C19832(byteWriteChannel, this, null), continuation);
        return objWithBlocking == vz1.getCOROUTINE_SUSPENDED() ? objWithBlocking : Unit.INSTANCE;
    }

    public /* synthetic */ OutputStreamContent(ba1 ba1Var, ContentType contentType, HttpStatusCode httpStatusCode, Long l, int i, si0 si0Var) {
        this(ba1Var, contentType, (i & 4) != 0 ? null : httpStatusCode, (i & 8) != 0 ? null : l);
    }
}
