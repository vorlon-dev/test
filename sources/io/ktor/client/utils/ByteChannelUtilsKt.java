package io.ktor.client.utils;

import io.ktor.client.content.ProgressListener;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteWriteChannelOperationsKt;
import io.ktor.utils.p007io.WriterScope;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.ba1;
import p000.fa0;
import p000.kh0;
import p000.nd1;
import p000.pa4;
import p000.qa0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ByteChannelUtilsKt {

    /* JADX INFO: renamed from: io.ktor.client.utils.ByteChannelUtilsKt$observable$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.utils.ByteChannelUtilsKt$observable$1", m6770f = "ByteChannelUtils.kt", m6771l = {22, 24, 26, 31}, m6772m = "invokeSuspend")
    public static final class C19401 extends pa4 implements ba1 {
        final /* synthetic */ Long $contentLength;
        final /* synthetic */ ProgressListener $listener;
        final /* synthetic */ ByteReadChannel $this_observable;
        int I$0;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19401(ByteReadChannel byteReadChannel, ProgressListener progressListener, Long l, Continuation<? super C19401> continuation) {
            super(2, continuation);
            this.$this_observable = byteReadChannel;
            this.$listener = progressListener;
            this.$contentLength = l;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C19401 c19401 = new C19401(this.$this_observable, this.$listener, this.$contentLength, continuation);
            c19401.L$0 = obj;
            return c19401;
        }

        @Override // p000.ba1
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((C19401) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:38:0x00ec A[Catch: all -> 0x0178, TryCatch #1 {all -> 0x0178, blocks: (B:36:0x00e6, B:38:0x00ec, B:42:0x0115, B:44:0x011d, B:58:0x0185, B:62:0x0196), top: B:75:0x00e6 }] */
        /* JADX WARN: Code duplicated, block: B:40:0x010f  */
        /* JADX WARN: Code duplicated, block: B:41:0x0111  */
        /* JADX WARN: Code duplicated, block: B:44:0x011d A[Catch: all -> 0x0178, TRY_LEAVE, TryCatch #1 {all -> 0x0178, blocks: (B:36:0x00e6, B:38:0x00ec, B:42:0x0115, B:44:0x011d, B:58:0x0185, B:62:0x0196), top: B:75:0x00e6 }] */
        /* JADX WARN: Code duplicated, block: B:47:0x013e  */
        /* JADX WARN: Code duplicated, block: B:52:0x0169  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0169 -> B:18:0x0056). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x017c -> B:75:0x00e6). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p000.AbstractC2620on
        public final java.lang.Object invokeSuspend(java.lang.Object r25) {
            /*
                Method dump skipped, instruction units count: 447
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.utils.ByteChannelUtilsKt.C19401.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final ByteReadChannel observable(ByteReadChannel byteReadChannel, fa0 fa0Var, Long l, ProgressListener progressListener) {
        byteReadChannel.getClass();
        fa0Var.getClass();
        progressListener.getClass();
        return ByteWriteChannelOperationsKt.writer((qa0) nd1.f11104a, fa0Var, true, (ba1) new C19401(byteReadChannel, progressListener, l, null)).getChannel();
    }
}
