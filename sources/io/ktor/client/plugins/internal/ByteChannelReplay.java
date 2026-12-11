package io.ktor.client.plugins.internal;

import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteWriteChannelOperationsKt;
import io.ktor.utils.p007io.WriterJob;
import io.ktor.utils.p007io.WriterScope;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.ba1;
import p000.bb4;
import p000.bm3;
import p000.d40;
import p000.e40;
import p000.fa0;
import p000.in0;
import p000.kh0;
import p000.l91;
import p000.nd1;
import p000.pa4;
import p000.qa0;
import p000.si0;
import p000.tx3;
import p000.w52;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ByteChannelReplay {
    private static final /* synthetic */ AtomicReferenceFieldUpdater content$FU = AtomicReferenceFieldUpdater.newUpdater(ByteChannelReplay.class, Object.class, "content");
    private volatile /* synthetic */ Object content;
    private final ByteReadChannel origin;

    /* JADX INFO: renamed from: io.ktor.client.plugins.internal.ByteChannelReplay$replay$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.internal.ByteChannelReplay$replay$1", m6770f = "ByteChannelReplay.kt", m6771l = {35, 36}, m6772m = "invokeSuspend")
    public static final class C18761 extends pa4 implements ba1 {
        final /* synthetic */ bm3 $copyTask;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18761(bm3 bm3Var, Continuation<? super C18761> continuation) {
            super(2, continuation);
            this.$copyTask = bm3Var;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C18761 c18761 = new C18761(this.$copyTask, continuation);
            c18761.L$0 = obj;
            return c18761;
        }

        @Override // p000.ba1
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((C18761) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
        
            if (io.ktor.utils.p007io.ByteWriteChannelOperationsKt.writeFully$default(r3, (byte[]) r11, 0, 0, r10, 6, null) == r0) goto L15;
         */
        @Override // p000.AbstractC2620on
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L21
                if (r1 == r3) goto L19
                if (r1 != r2) goto L12
                kotlin.AbstractC2425a.m6890b(r11)
                goto L52
            L12:
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                p000.C0522cg.m1953m(r10)
                r10 = 0
                return r10
            L19:
                java.lang.Object r1 = r10.L$0
                io.ktor.utils.io.WriterScope r1 = (io.ktor.utils.p007io.WriterScope) r1
                kotlin.AbstractC2425a.m6890b(r11)
                goto L3a
            L21:
                kotlin.AbstractC2425a.m6890b(r11)
                java.lang.Object r11 = r10.L$0
                r1 = r11
                io.ktor.utils.io.WriterScope r1 = (io.ktor.utils.p007io.WriterScope) r1
                bm3 r11 = r10.$copyTask
                java.lang.Object r11 = r11.f1638a
                io.ktor.client.plugins.internal.ByteChannelReplay$CopyFromSourceTask r11 = (io.ktor.client.plugins.internal.ByteChannelReplay.CopyFromSourceTask) r11
                r10.L$0 = r1
                r10.label = r3
                java.lang.Object r11 = r11.awaitImpatiently(r10)
                if (r11 != r0) goto L3a
                goto L51
            L3a:
                r4 = r11
                byte[] r4 = (byte[]) r4
                io.ktor.utils.io.ByteWriteChannel r3 = r1.getChannel()
                r11 = 0
                r10.L$0 = r11
                r10.label = r2
                r5 = 0
                r6 = 0
                r8 = 6
                r9 = 0
                r7 = r10
                java.lang.Object r10 = io.ktor.utils.p007io.ByteWriteChannelOperationsKt.writeFully$default(r3, r4, r5, r6, r7, r8, r9)
                if (r10 != r0) goto L52
            L51:
                return r0
            L52:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.internal.ByteChannelReplay.C18761.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public ByteChannelReplay(ByteReadChannel byteReadChannel) {
        byteReadChannel.getClass();
        this.origin = byteReadChannel;
        this.content = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ByteReadChannel replay() throws Throwable {
        if (this.origin.getClosedCause() != null) {
            Throwable closedCause = this.origin.getClosedCause();
            closedCause.getClass();
            throw closedCause;
        }
        bm3 bm3Var = new bm3();
        Object obj = this.content;
        bm3Var.f1638a = obj;
        d40 d40Var = null;
        Object[] objArr = 0;
        if (obj == null) {
            CopyFromSourceTask copyFromSourceTask = new CopyFromSourceTask(this, d40Var, 1, objArr == true ? 1 : 0);
            bm3Var.f1638a = copyFromSourceTask;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = content$FU;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, copyFromSourceTask)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    Object obj2 = this.content;
                    obj2.getClass();
                    bm3Var.f1638a = obj2;
                }
            }
            return ((CopyFromSourceTask) bm3Var.f1638a).start();
        }
        return ByteWriteChannelOperationsKt.writer$default((qa0) nd1.f11104a, (fa0) null, false, (ba1) new C18761(bm3Var, null), 3, (Object) null).getChannel();
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class CopyFromSourceTask {
        private final d40 savedResponse;
        final /* synthetic */ ByteChannelReplay this$0;
        private final w52 writerJob$delegate;

        public CopyFromSourceTask(ByteChannelReplay byteChannelReplay, d40 d40Var) {
            d40Var.getClass();
            this.this$0 = byteChannelReplay;
            this.savedResponse = d40Var;
            this.writerJob$delegate = new bb4(new l91() { // from class: io.ktor.client.plugins.internal.a
                @Override // p000.l91
                public final Object invoke() {
                    return this.f7410a.receiveBody();
                }
            });
        }

        private final WriterJob getWriterJob() {
            return (WriterJob) this.writerJob$delegate.getValue();
        }

        public final Object awaitImpatiently(Continuation<? super byte[]> continuation) {
            if (!ByteWriteChannelOperationsKt.isCompleted(getWriterJob())) {
                getWriterJob().getChannel().cancel(new SaveBodyAbandonedReadException());
            }
            return ((e40) this.savedResponse).await(continuation);
        }

        public final d40 getSavedResponse() {
            return this.savedResponse;
        }

        public final WriterJob receiveBody() {
            return ByteWriteChannelOperationsKt.writer$default((qa0) nd1.f11104a, (fa0) in0.f7321b, false, (ba1) new ByteChannelReplay$CopyFromSourceTask$receiveBody$1(this.this$0, this, null), 2, (Object) null);
        }

        public final ByteReadChannel start() {
            return getWriterJob().getChannel();
        }

        public /* synthetic */ CopyFromSourceTask(ByteChannelReplay byteChannelReplay, d40 d40Var, int i, si0 si0Var) {
            this(byteChannelReplay, (i & 1) != 0 ? tx3.m10176a() : d40Var);
        }
    }
}
