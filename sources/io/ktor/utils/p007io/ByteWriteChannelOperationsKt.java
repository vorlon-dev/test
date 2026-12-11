package io.ktor.utils.p007io;

import io.ktor.utils.p007io.core.BytePacketBuilderKt;
import io.ktor.utils.p007io.core.ByteReadPacketKt;
import io.ktor.utils.p007io.core.StringsKt;
import java.nio.charset.Charset;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC2425a;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C2130iu;
import p000.C2757rs;
import p000.C2885ut;
import p000.a34;
import p000.ba1;
import p000.da1;
import p000.fa0;
import p000.i44;
import p000.jr0;
import p000.kh0;
import p000.l91;
import p000.lh0;
import p000.n32;
import p000.n54;
import p000.n91;
import p000.nl3;
import p000.oa1;
import p000.oq4;
import p000.qa0;
import p000.rl5;
import p000.uz1;
import p000.vk3;
import p000.vz1;
import p000.xv3;
import p000.y34;
import p000.ym4;
import p000.z34;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ByteWriteChannelOperationsKt {
    private static final ByteWriteChannelOperationsKt$NO_CALLBACK$1 NO_CALLBACK = new Continuation<Object>() { // from class: io.ktor.utils.io.ByteWriteChannelOperationsKt$NO_CALLBACK$1
        private final fa0 context = jr0.f8629a;

        @Override // kotlin.coroutines.Continuation
        public fa0 getContext() {
            return this.context;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object obj) {
        }
    };

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteWriteChannelOperationsKt$close$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public /* synthetic */ class C20861 extends oa1 implements n91 {
        public C20861(Object obj) {
            super(1, obj, ByteWriteChannel.class, "flushAndClose", "flushAndClose(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // p000.n91
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((ByteWriteChannel) this.receiver).flushAndClose(continuation);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteWriteChannelOperationsKt$write$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteWriteChannelOperationsKt", m6770f = "ByteWriteChannelOperations.kt", m6771l = {218}, m6772m = "write")
    public static final class C20871 extends z80 {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C20871(Continuation<? super C20871> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteWriteChannelOperationsKt.write(null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteWriteChannelOperationsKt$writePacket$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteWriteChannelOperationsKt", m6770f = "ByteWriteChannelOperations.kt", m6771l = {114}, m6772m = "writePacket")
    public static final class C20882 extends z80 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C20882(Continuation<? super C20882> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteWriteChannelOperationsKt.writePacket((ByteWriteChannel) null, (i44) null, this);
        }
    }

    public static final Object awaitFreeSpace(ByteWriteChannel byteWriteChannel, Continuation<? super Unit> continuation) {
        Object objFlush = byteWriteChannel.flush(continuation);
        return objFlush == vz1.getCOROUTINE_SUSPENDED() ? objFlush : Unit.INSTANCE;
    }

    public static final void cancel(ChannelJob channelJob) {
        channelJob.getClass();
        channelJob.getJob().cancel(null);
    }

    public static final void close(ByteWriteChannel byteWriteChannel, Throwable th) {
        byteWriteChannel.getClass();
        if (th == null) {
            fireAndForget(new C20861(byteWriteChannel));
        } else {
            byteWriteChannel.cancel(th);
        }
    }

    public static final <R> void fireAndForget(n91 n91Var) {
        n91Var.getClass();
        ByteWriteChannelOperationsKt$NO_CALLBACK$1 byteWriteChannelOperationsKt$NO_CALLBACK$1 = NO_CALLBACK;
        try {
            oq4.m8571K(Result.m12273constructorimpl(Unit.INSTANCE), uz1.intercepted(uz1.createCoroutineUnintercepted(n91Var, byteWriteChannelOperationsKt$NO_CALLBACK$1)));
        } catch (Throwable th) {
            rl5.m9589d(th, byteWriteChannelOperationsKt$NO_CALLBACK$1);
            throw null;
        }
    }

    public static final CancellationException getCancellationException(ChannelJob channelJob) {
        channelJob.getClass();
        return channelJob.getJob().getCancellationException();
    }

    public static final void invokeOnCompletion(ChannelJob channelJob, l91 l91Var) {
        channelJob.getClass();
        l91Var.getClass();
        channelJob.getJob().invokeOnCompletion(new C2130iu(l91Var, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeOnCompletion$lambda$0(l91 l91Var, Throwable th) {
        l91Var.invoke();
        return Unit.INSTANCE;
    }

    public static final boolean isCancelled(ChannelJob channelJob) {
        channelJob.getClass();
        return channelJob.getJob().isCancelled();
    }

    public static final boolean isCompleted(ChannelJob channelJob) {
        channelJob.getClass();
        return channelJob.getJob().isCompleted();
    }

    public static final Object join(ChannelJob channelJob, Continuation<? super Unit> continuation) {
        Object objJoin = channelJob.getJob().join(continuation);
        return objJoin == vz1.getCOROUTINE_SUSPENDED() ? objJoin : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object write(ByteWriteChannel byteWriteChannel, int i, da1 da1Var, Continuation<? super Integer> continuation) {
        C20871 c20871;
        int i2;
        if (continuation instanceof C20871) {
            c20871 = (C20871) continuation;
            int i3 = c20871.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c20871.label = i3 - Integer.MIN_VALUE;
            } else {
                c20871 = new C20871(continuation);
            }
        } else {
            c20871 = new C20871(continuation);
        }
        Object obj = c20871.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i4 = c20871.label;
        if (i4 == 0) {
            AbstractC2425a.m6890b(obj);
            int size = BytePacketBuilderKt.getSize(byteWriteChannel.getWriteBuffer());
            C2757rs c2757rsMo7528a = byteWriteChannel.getWriteBuffer().mo7528a();
            xv3 xv3VarM9637L = c2757rsMo7528a.m9637L(i);
            byte[] bArr = xv3VarM9637L.f19216a;
            int iIntValue = ((Number) da1Var.invoke(bArr, new Integer(xv3VarM9637L.f19218c), new Integer(bArr.length))).intValue();
            if (iIntValue == i) {
                xv3VarM9637L.f19218c += iIntValue;
                c2757rsMo7528a.f14975c += (long) iIntValue;
            } else {
                if (iIntValue < 0 || iIntValue > xv3VarM9637L.m11418a()) {
                    a34.m134g(xv3VarM9637L.m11418a(), n32.m7639o(iIntValue, "Invalid number of bytes written: ", ". Should be in 0.."));
                    return null;
                }
                if (iIntValue != 0) {
                    xv3VarM9637L.f19218c += iIntValue;
                    c2757rsMo7528a.f14975c += (long) iIntValue;
                } else if (lh0.m7206E(xv3VarM9637L)) {
                    c2757rsMo7528a.m9641p();
                }
            }
            int size2 = BytePacketBuilderKt.getSize(byteWriteChannel.getWriteBuffer()) - size;
            c20871.I$0 = size2;
            c20871.label = 1;
            if (ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, c20871) == coroutine_suspended) {
                return coroutine_suspended;
            }
            i2 = size2;
        } else {
            if (i4 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = c20871.I$0;
            AbstractC2425a.m6890b(obj);
        }
        return new Integer(i2);
    }

    public static /* synthetic */ Object write$default(ByteWriteChannel byteWriteChannel, int i, da1 da1Var, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return write(byteWriteChannel, i, da1Var, continuation);
    }

    public static final Object writeBuffer(ByteWriteChannel byteWriteChannel, vk3 vk3Var, Continuation<? super Unit> continuation) {
        vk3Var.getClass();
        Object objWritePacket = writePacket(byteWriteChannel, new nl3(vk3Var), continuation);
        return objWritePacket == vz1.getCOROUTINE_SUSPENDED() ? objWritePacket : Unit.INSTANCE;
    }

    public static final Object writeByte(ByteWriteChannel byteWriteChannel, byte b, Continuation<? super Unit> continuation) {
        byteWriteChannel.getWriteBuffer().mo7526F(b);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, continuation);
        return objFlushIfNeeded == vz1.getCOROUTINE_SUSPENDED() ? objFlushIfNeeded : Unit.INSTANCE;
    }

    public static final Object writeByteArray(ByteWriteChannel byteWriteChannel, byte[] bArr, Continuation<? super Unit> continuation) {
        byteWriteChannel.getWriteBuffer().write(bArr, 0, bArr.length);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, continuation);
        return objFlushIfNeeded == vz1.getCOROUTINE_SUSPENDED() ? objFlushIfNeeded : Unit.INSTANCE;
    }

    public static final Object writeDouble(ByteWriteChannel byteWriteChannel, double d, Continuation<? super Unit> continuation) {
        y34 writeBuffer = byteWriteChannel.getWriteBuffer();
        int i = z34.f20270a;
        writeBuffer.getClass();
        writeBuffer.writeLong(Double.doubleToLongBits(d));
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, continuation);
        return objFlushIfNeeded == vz1.getCOROUTINE_SUSPENDED() ? objFlushIfNeeded : Unit.INSTANCE;
    }

    public static final Object writeFloat(ByteWriteChannel byteWriteChannel, float f, Continuation<? super Unit> continuation) {
        y34 writeBuffer = byteWriteChannel.getWriteBuffer();
        int i = z34.f20270a;
        writeBuffer.getClass();
        writeBuffer.writeInt(Float.floatToIntBits(f));
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, continuation);
        return objFlushIfNeeded == vz1.getCOROUTINE_SUSPENDED() ? objFlushIfNeeded : Unit.INSTANCE;
    }

    public static final Object writeFully(ByteWriteChannel byteWriteChannel, byte[] bArr, int i, int i2, Continuation<? super Unit> continuation) {
        byteWriteChannel.getWriteBuffer().write(bArr, i, i2);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, continuation);
        return objFlushIfNeeded == vz1.getCOROUTINE_SUSPENDED() ? objFlushIfNeeded : Unit.INSTANCE;
    }

    public static /* synthetic */ Object writeFully$default(ByteWriteChannel byteWriteChannel, byte[] bArr, int i, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        return writeFully(byteWriteChannel, bArr, i, i2, continuation);
    }

    public static final Object writeInt(ByteWriteChannel byteWriteChannel, int i, Continuation<? super Unit> continuation) {
        byteWriteChannel.getWriteBuffer().writeInt(i);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, continuation);
        return objFlushIfNeeded == vz1.getCOROUTINE_SUSPENDED() ? objFlushIfNeeded : Unit.INSTANCE;
    }

    public static final Object writeLong(ByteWriteChannel byteWriteChannel, long j, Continuation<? super Unit> continuation) {
        byteWriteChannel.getWriteBuffer().writeLong(j);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, continuation);
        return objFlushIfNeeded == vz1.getCOROUTINE_SUSPENDED() ? objFlushIfNeeded : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object writePacket(ByteWriteChannel byteWriteChannel, i44 i44Var, Continuation<? super Unit> continuation) {
        C20882 c20882;
        if (continuation instanceof C20882) {
            c20882 = (C20882) continuation;
            int i = c20882.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20882.label = i - Integer.MIN_VALUE;
            } else {
                c20882 = new C20882(continuation);
            }
        } else {
            c20882 = new C20882(continuation);
        }
        Object obj = c20882.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20882.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i44 i44Var2 = (i44) c20882.L$1;
            ByteWriteChannel byteWriteChannel2 = (ByteWriteChannel) c20882.L$0;
            AbstractC2425a.m6890b(obj);
            i44Var = i44Var2;
            byteWriteChannel = byteWriteChannel2;
        }
        while (!i44Var.mo4810e()) {
            byteWriteChannel.getWriteBuffer().mo7527M(i44Var, ByteReadPacketKt.getRemaining(i44Var));
            c20882.L$0 = byteWriteChannel;
            c20882.L$1 = i44Var;
            c20882.label = 1;
            if (ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, c20882) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object writeShort(ByteWriteChannel byteWriteChannel, short s, Continuation<? super Unit> continuation) {
        byteWriteChannel.getWriteBuffer().mo7525C(s);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, continuation);
        return objFlushIfNeeded == vz1.getCOROUTINE_SUSPENDED() ? objFlushIfNeeded : Unit.INSTANCE;
    }

    public static final Object writeSource(ByteWriteChannel byteWriteChannel, i44 i44Var, Continuation<? super Unit> continuation) {
        Object objWritePacket = writePacket(byteWriteChannel, i44Var, continuation);
        return objWritePacket == vz1.getCOROUTINE_SUSPENDED() ? objWritePacket : Unit.INSTANCE;
    }

    public static final Object writeString(ByteWriteChannel byteWriteChannel, String str, Continuation<? super Unit> continuation) {
        StringsKt.writeText$default(byteWriteChannel.getWriteBuffer(), str, 0, 0, (Charset) null, 14, (Object) null);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, continuation);
        return objFlushIfNeeded == vz1.getCOROUTINE_SUSPENDED() ? objFlushIfNeeded : Unit.INSTANCE;
    }

    public static final Object writeStringUtf8(ByteWriteChannel byteWriteChannel, String str, Continuation<? super Unit> continuation) {
        StringsKt.writeText$default(byteWriteChannel.getWriteBuffer(), str, 0, 0, (Charset) null, 14, (Object) null);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, continuation);
        return objFlushIfNeeded == vz1.getCOROUTINE_SUSPENDED() ? objFlushIfNeeded : Unit.INSTANCE;
    }

    public static final WriterJob writer(qa0 qa0Var, fa0 fa0Var, ByteChannel byteChannel, ba1 ba1Var) {
        qa0Var.getClass();
        fa0Var.getClass();
        byteChannel.getClass();
        ba1Var.getClass();
        n54 n54VarM11704s = ym4.m11704s(qa0Var, fa0Var, new ByteWriteChannelOperationsKt$writer$job$1(ba1Var, byteChannel, null), 2);
        n54VarM11704s.invokeOnCompletion(new C2885ut(byteChannel, 2));
        return new WriterJob(byteChannel, n54VarM11704s);
    }

    public static /* synthetic */ WriterJob writer$default(qa0 qa0Var, fa0 fa0Var, boolean z, ba1 ba1Var, int i, Object obj) {
        if ((i & 1) != 0) {
            fa0Var = jr0.f8629a;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return writer(qa0Var, fa0Var, z, ba1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writer$lambda$2$lambda$1(ByteChannel byteChannel, Throwable th) {
        if (th != null && !byteChannel.isClosedForWrite()) {
            byteChannel.cancel(th);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ WriterJob writer$default(qa0 qa0Var, fa0 fa0Var, ByteChannel byteChannel, ba1 ba1Var, int i, Object obj) {
        if ((i & 1) != 0) {
            fa0Var = jr0.f8629a;
        }
        return writer(qa0Var, fa0Var, byteChannel, ba1Var);
    }

    public static final WriterJob writer(qa0 qa0Var, fa0 fa0Var, boolean z, ba1 ba1Var) {
        qa0Var.getClass();
        fa0Var.getClass();
        ba1Var.getClass();
        return writer(qa0Var, fa0Var, new ByteChannel(false, 1, null), ba1Var);
    }

    public static final Object writePacket(ByteWriteChannel byteWriteChannel, C2757rs c2757rs, Continuation<? super Unit> continuation) {
        byteWriteChannel.getWriteBuffer().mo7530r(c2757rs);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, continuation);
        return objFlushIfNeeded == vz1.getCOROUTINE_SUSPENDED() ? objFlushIfNeeded : Unit.INSTANCE;
    }
}
