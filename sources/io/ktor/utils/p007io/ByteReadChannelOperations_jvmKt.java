package io.ktor.utils.p007io;

import androidx.media3.extractor.p003ts.PsExtractor;
import io.ktor.utils.p007io.ByteReadChannelOperations_jvmKt;
import io.ktor.utils.p007io.core.BytePacketBuilderExtensions_jvmKt;
import io.ktor.utils.p007io.core.ByteReadPacketExtensions_jvmKt;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectableChannel;
import java.nio.channels.WritableByteChannel;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C1496gu;
import p000.C2757rs;
import p000.am3;
import p000.ba0;
import p000.kh0;
import p000.n32;
import p000.n91;
import p000.vx5;
import p000.vz1;
import p000.xv3;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ByteReadChannelOperations_jvmKt {

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperations_jvmKt$copyTo$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperations_jvmKt", m6770f = "ByteReadChannelOperations.jvm.kt", m6771l = {205, 209}, m6772m = "copyTo")
    public static final class C20791 extends z80 {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C20791(Continuation<? super C20791> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperations_jvmKt.copyTo(null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperations_jvmKt$read$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperations_jvmKt", m6770f = "ByteReadChannelOperations.jvm.kt", m6771l = {PsExtractor.AUDIO_STREAM, 196}, m6772m = "read")
    public static final class C20801 extends z80 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C20801(Continuation<? super C20801> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperations_jvmKt.read(null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperations_jvmKt$readAvailable$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperations_jvmKt", m6770f = "ByteReadChannelOperations.jvm.kt", m6771l = {40}, m6772m = "readAvailable")
    public static final class C20811 extends z80 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C20811(Continuation<? super C20811> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperations_jvmKt.readAvailable(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperations_jvmKt$readFully$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperations_jvmKt", m6770f = "ByteReadChannelOperations.jvm.kt", m6771l = {125}, m6772m = "readFully")
    public static final class C20821 extends z80 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C20821(Continuation<? super C20821> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperations_jvmKt.readFully(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperations_jvmKt$skipDelimiter$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperations_jvmKt", m6770f = "ByteReadChannelOperations.jvm.kt", m6771l = {114}, m6772m = "skipDelimiter")
    public static final class C20832 extends z80 {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C20832(Continuation<? super C20832> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperations_jvmKt.skipDelimiter((ByteReadChannel) null, (C1496gu) null, this);
        }
    }

    public static final ByteReadChannel ByteReadChannel(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        C2757rs c2757rs = new C2757rs();
        BytePacketBuilderExtensions_jvmKt.writeFully(c2757rs, byteBuffer);
        return ByteChannelCtorKt.ByteReadChannel(c2757rs);
    }

    public static final C1496gu ByteString(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.mark();
        byteBuffer.get(bArr);
        byteBuffer.reset();
        return new C1496gu(bArr, 0, iRemaining);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:51:0x0109  */
    /* JADX WARN: Code duplicated, block: B:53:0x0111  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00e8 -> B:45:0x00ef). Please report as a decompilation issue!!! */
    public static final Object copyTo(ByteReadChannel byteReadChannel, final WritableByteChannel writableByteChannel, final long j, Continuation<? super Long> continuation) throws Throwable {
        C20791 c20791;
        final am3 am3Var;
        n91 n91Var;
        Throwable closedCause;
        ByteReadChannel byteReadChannel2;
        ByteReadChannel byteReadChannel3;
        n91 n91Var2;
        am3 am3Var2;
        long j2;
        if (continuation instanceof C20791) {
            c20791 = (C20791) continuation;
            int i = c20791.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20791.label = i - Integer.MIN_VALUE;
            } else {
                c20791 = new C20791(continuation);
            }
        } else {
            c20791 = new C20791(continuation);
        }
        Object obj = c20791.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20791.label;
        if (i2 != 0) {
            if (i2 == 1) {
                int i3 = c20791.I$0;
                long j3 = c20791.J$0;
                ByteReadChannel byteReadChannel4 = (ByteReadChannel) c20791.L$3;
                n91Var = (n91) c20791.L$2;
                am3 am3Var3 = (am3) c20791.L$1;
                ByteReadChannel byteReadChannel5 = (ByteReadChannel) c20791.L$0;
                AbstractC2425a.m6890b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    StringBuilder sbM7639o = n32.m7639o(i3, "Not enough bytes available: required ", " but ");
                    sbM7639o.append(ByteReadChannelOperationsKt.getAvailableForRead(byteReadChannel4));
                    sbM7639o.append(" available");
                    throw new EOFException(sbM7639o.toString());
                }
                ByteReadPacketExtensions_jvmKt.read(byteReadChannel4.getReadBuffer(), n91Var);
                j = j3;
                am3Var = am3Var3;
                byteReadChannel = byteReadChannel5;
            } else {
                if (i2 != 2) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j2 = c20791.J$0;
                byteReadChannel3 = (ByteReadChannel) c20791.L$3;
                n91Var2 = (n91) c20791.L$2;
                am3Var2 = (am3) c20791.L$1;
                byteReadChannel2 = (ByteReadChannel) c20791.L$0;
                AbstractC2425a.m6890b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                ByteReadPacketExtensions_jvmKt.read(byteReadChannel3.getReadBuffer(), n91Var2);
            }
            am3Var = am3Var2;
            n91Var = n91Var2;
            j = j2;
            byteReadChannel = byteReadChannel2;
        } else {
            AbstractC2425a.m6890b(obj);
            if (j < 0) {
                C0522cg.m1951k(ba0.m1372k(j, "Limit shouldn't be negative: "));
                return null;
            }
            if ((writableByteChannel instanceof SelectableChannel) && !((SelectableChannel) writableByteChannel).isBlocking()) {
                C0522cg.m1952l("Non-blocking channels are not supported");
                return null;
            }
            if (byteReadChannel.isClosedForRead()) {
                Throwable closedCause2 = byteReadChannel.getClosedCause();
                if (closedCause2 == null) {
                    return new Long(0L);
                }
                throw closedCause2;
            }
            am3Var = new am3();
            n91Var = new n91() { // from class: wt
                @Override // p000.n91
                public final Object invoke(Object obj2) {
                    return ByteReadChannelOperations_jvmKt.copyTo$lambda$3(j, am3Var, writableByteChannel, (ByteBuffer) obj2);
                }
            };
        }
        if (am3Var.f429a < j || byteReadChannel.isClosedForRead()) {
            closedCause = byteReadChannel.getClosedCause();
            if (closedCause == null) {
                return new Long(am3Var.f429a);
            }
            throw closedCause;
        }
        c20791.L$0 = byteReadChannel;
        c20791.L$1 = am3Var;
        c20791.L$2 = n91Var;
        c20791.L$3 = byteReadChannel;
        c20791.J$0 = j;
        c20791.label = 2;
        Object objAwaitContent$default = ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c20791, 1, null);
        if (objAwaitContent$default == coroutine_suspended) {
            return coroutine_suspended;
        }
        byteReadChannel2 = byteReadChannel;
        long j4 = j;
        byteReadChannel3 = byteReadChannel2;
        n91Var2 = n91Var;
        am3Var2 = am3Var;
        obj = objAwaitContent$default;
        j2 = j4;
        if (((Boolean) obj).booleanValue()) {
            ByteReadPacketExtensions_jvmKt.read(byteReadChannel3.getReadBuffer(), n91Var2);
        }
        am3Var = am3Var2;
        n91Var = n91Var2;
        j = j2;
        byteReadChannel = byteReadChannel2;
        if (am3Var.f429a < j) {
        }
        closedCause = byteReadChannel.getClosedCause();
        if (closedCause == null) {
            return new Long(am3Var.f429a);
        }
        throw closedCause;
    }

    public static /* synthetic */ Object copyTo$default(ByteReadChannel byteReadChannel, WritableByteChannel writableByteChannel, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j = Long.MAX_VALUE;
        }
        return copyTo(byteReadChannel, writableByteChannel, j, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit copyTo$lambda$3(long j, am3 am3Var, WritableByteChannel writableByteChannel, ByteBuffer byteBuffer) throws IOException {
        byteBuffer.getClass();
        long j2 = j - am3Var.f429a;
        if (j2 < byteBuffer.remaining()) {
            int iLimit = byteBuffer.limit();
            byteBuffer.limit(byteBuffer.position() + ((int) j2));
            while (byteBuffer.hasRemaining()) {
                writableByteChannel.write(byteBuffer);
            }
            byteBuffer.limit(iLimit);
            am3Var.f429a += j2;
        } else {
            long jWrite = 0;
            while (byteBuffer.hasRemaining()) {
                jWrite += (long) writableByteChannel.write(byteBuffer);
            }
            am3Var.f429a += jWrite;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
    
        if (r9 == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009a, code lost:
    
        if (r9 == r1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object read(io.ktor.utils.p007io.ByteReadChannel r6, int r7, p000.n91 r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) throws java.io.EOFException {
        /*
            boolean r0 = r9 instanceof io.ktor.utils.p007io.ByteReadChannelOperations_jvmKt.C20801
            if (r0 == 0) goto L13
            r0 = r9
            io.ktor.utils.io.ByteReadChannelOperations_jvmKt$read$1 r0 = (io.ktor.utils.p007io.ByteReadChannelOperations_jvmKt.C20801) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteReadChannelOperations_jvmKt$read$1 r0 = new io.ktor.utils.io.ByteReadChannelOperations_jvmKt$read$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4b
            if (r2 == r5) goto L3c
            if (r2 != r4) goto L36
            java.lang.Object r6 = r0.L$1
            r8 = r6
            n91 r8 = (p000.n91) r8
            java.lang.Object r6 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r6 = (io.ktor.utils.p007io.ByteReadChannel) r6
            kotlin.AbstractC2425a.m6890b(r9)
            goto L9d
        L36:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r6)
            return r3
        L3c:
            int r7 = r0.I$0
            java.lang.Object r6 = r0.L$1
            r8 = r6
            n91 r8 = (p000.n91) r8
            java.lang.Object r6 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r6 = (io.ktor.utils.p007io.ByteReadChannel) r6
            kotlin.AbstractC2425a.m6890b(r9)
            goto L61
        L4b:
            kotlin.AbstractC2425a.m6890b(r9)
            if (r7 < 0) goto Laf
            if (r7 <= 0) goto L8f
            r0.L$0 = r6
            r0.L$1 = r8
            r0.I$0 = r7
            r0.label = r5
            java.lang.Object r9 = r6.awaitContent(r7, r0)
            if (r9 != r1) goto L61
            goto L9c
        L61:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L71
            i44 r6 = r6.getReadBuffer()
            io.ktor.utils.p007io.core.ByteReadPacketExtensions_jvmKt.read(r6, r8)
            goto Lac
        L71:
            java.io.EOFException r8 = new java.io.EOFException
            java.lang.String r9 = "Not enough bytes available: required "
            java.lang.String r0 = " but "
            java.lang.StringBuilder r7 = p000.n32.m7639o(r7, r9, r0)
            int r6 = io.ktor.utils.p007io.ByteReadChannelOperationsKt.getAvailableForRead(r6)
            r7.append(r6)
            java.lang.String r6 = " available"
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            r8.<init>(r6)
            throw r8
        L8f:
            r0.L$0 = r6
            r0.L$1 = r8
            r0.label = r4
            r7 = 0
            java.lang.Object r9 = io.ktor.utils.io.ByteReadChannel.DefaultImpls.awaitContent$default(r6, r7, r0, r5, r3)
            if (r9 != r1) goto L9d
        L9c:
            return r1
        L9d:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r7 = r9.booleanValue()
            if (r7 == 0) goto Lac
            i44 r6 = r6.getReadBuffer()
            io.ktor.utils.p007io.core.ByteReadPacketExtensions_jvmKt.read(r6, r8)
        Lac:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        Laf:
            java.lang.String r6 = "min should be positive or zero"
            p000.C0522cg.m1952l(r6)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p007io.ByteReadChannelOperations_jvmKt.read(io.ktor.utils.io.ByteReadChannel, int, n91, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final Object read$$forInline(ByteReadChannel byteReadChannel, int i, n91 n91Var, Continuation<? super Unit> continuation) throws EOFException {
        if (i < 0) {
            C0522cg.m1952l("min should be positive or zero");
            return null;
        }
        if (i > 0) {
            if (!((Boolean) byteReadChannel.awaitContent(i, continuation)).booleanValue()) {
                StringBuilder sbM7639o = n32.m7639o(i, "Not enough bytes available: required ", " but ");
                sbM7639o.append(ByteReadChannelOperationsKt.getAvailableForRead(byteReadChannel));
                sbM7639o.append(" available");
                throw new EOFException(sbM7639o.toString());
            }
            ByteReadPacketExtensions_jvmKt.read(byteReadChannel.getReadBuffer(), n91Var);
        } else if (((Boolean) ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, continuation, 1, null)).booleanValue()) {
            ByteReadPacketExtensions_jvmKt.read(byteReadChannel.getReadBuffer(), n91Var);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object read$default(ByteReadChannel byteReadChannel, int i, n91 n91Var, Continuation continuation, int i2, Object obj) throws EOFException {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        if (i < 0) {
            C0522cg.m1952l("min should be positive or zero");
            return null;
        }
        if (i > 0) {
            if (!((Boolean) byteReadChannel.awaitContent(i, continuation)).booleanValue()) {
                StringBuilder sbM7639o = n32.m7639o(i, "Not enough bytes available: required ", " but ");
                sbM7639o.append(ByteReadChannelOperationsKt.getAvailableForRead(byteReadChannel));
                sbM7639o.append(" available");
                throw new EOFException(sbM7639o.toString());
            }
            ByteReadPacketExtensions_jvmKt.read(byteReadChannel.getReadBuffer(), n91Var);
        } else if (((Boolean) ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, continuation, 1, null)).booleanValue()) {
            ByteReadPacketExtensions_jvmKt.read(byteReadChannel.getReadBuffer(), n91Var);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readAvailable(ByteReadChannel byteReadChannel, ByteBuffer byteBuffer, Continuation<? super Integer> continuation) {
        C20811 c20811;
        if (continuation instanceof C20811) {
            c20811 = (C20811) continuation;
            int i = c20811.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20811.label = i - Integer.MIN_VALUE;
            } else {
                c20811 = new C20811(continuation);
            }
        } else {
            c20811 = new C20811(continuation);
        }
        Object obj = c20811.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20811.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            if (byteReadChannel.isClosedForRead()) {
                return new Integer(-1);
            }
            if (byteReadChannel.getReadBuffer().mo4810e()) {
                c20811.L$0 = byteReadChannel;
                c20811.L$1 = byteBuffer;
                c20811.label = 1;
                if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c20811, 1, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteBuffer = (ByteBuffer) c20811.L$1;
            byteReadChannel = (ByteReadChannel) c20811.L$0;
            AbstractC2425a.m6890b(obj);
        }
        return byteReadChannel.isClosedForRead() ? new Integer(-1) : new Integer(vx5.m10771l(byteReadChannel.getReadBuffer(), byteBuffer));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0041  */
    /* JADX WARN: Code duplicated, block: B:19:0x0047  */
    /* JADX WARN: Code duplicated, block: B:21:0x0054 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    /* JADX WARN: Code duplicated, block: B:25:0x0063  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0045 -> B:24:0x005b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0055 -> B:23:0x0058). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:19:0x0047
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object readFully(io.ktor.utils.p007io.ByteReadChannel r6, java.nio.ByteBuffer r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            boolean r0 = r8 instanceof io.ktor.utils.p007io.ByteReadChannelOperations_jvmKt.C20821
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.utils.io.ByteReadChannelOperations_jvmKt$readFully$1 r0 = (io.ktor.utils.p007io.ByteReadChannelOperations_jvmKt.C20821) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteReadChannelOperations_jvmKt$readFully$1 r0 = new io.ktor.utils.io.ByteReadChannelOperations_jvmKt$readFully$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L32
            java.lang.Object r6 = r0.L$1
            java.nio.ByteBuffer r6 = (java.nio.ByteBuffer) r6
            java.lang.Object r7 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r7 = (io.ktor.utils.p007io.ByteReadChannel) r7
            kotlin.AbstractC2425a.m6890b(r8)
            goto L58
        L32:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r6)
            return r3
        L38:
            kotlin.AbstractC2425a.m6890b(r8)
        L3b:
            boolean r8 = r7.hasRemaining()
            if (r8 == 0) goto L63
            int r8 = io.ktor.utils.p007io.ByteReadChannelOperationsKt.getAvailableForRead(r6)
            if (r8 != 0) goto L5b
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            r8 = 0
            java.lang.Object r8 = io.ktor.utils.io.ByteReadChannel.DefaultImpls.awaitContent$default(r6, r8, r0, r4, r3)
            if (r8 != r1) goto L55
            return r1
        L55:
            r5 = r7
            r7 = r6
            r6 = r5
        L58:
            r5 = r7
            r7 = r6
            r6 = r5
        L5b:
            i44 r8 = r6.getReadBuffer()
            p000.vx5.m10771l(r8, r7)
            goto L3b
        L63:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p007io.ByteReadChannelOperations_jvmKt.readFully(io.ktor.utils.io.ByteReadChannel, java.nio.ByteBuffer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX WARN: Code duplicated, block: B:18:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    /* JADX WARN: Code duplicated, block: B:22:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005a -> B:20:0x005f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object skipDelimiter(io.ktor.utils.p007io.ByteReadChannel r8, p000.C1496gu r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) throws java.io.EOFException {
        /*
            boolean r0 = r10 instanceof io.ktor.utils.p007io.ByteReadChannelOperations_jvmKt.C20832
            if (r0 == 0) goto L13
            r0 = r10
            io.ktor.utils.io.ByteReadChannelOperations_jvmKt$skipDelimiter$2 r0 = (io.ktor.utils.p007io.ByteReadChannelOperations_jvmKt.C20832) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteReadChannelOperations_jvmKt$skipDelimiter$2 r0 = new io.ktor.utils.io.ByteReadChannelOperations_jvmKt$skipDelimiter$2
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 != r4) goto L36
            int r8 = r0.I$1
            int r9 = r0.I$0
            java.lang.Object r2 = r0.L$1
            gu r2 = (p000.C1496gu) r2
            java.lang.Object r5 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r5 = (io.ktor.utils.p007io.ByteReadChannel) r5
            kotlin.AbstractC2425a.m6890b(r10)
            goto L5f
        L36:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r8)
            return r3
        L3c:
            kotlin.AbstractC2425a.m6890b(r10)
            byte[] r10 = r9.f6134a
            int r10 = r10.length
            r2 = 0
            r7 = r9
            r9 = r8
            r8 = r10
            r10 = r7
        L47:
            if (r2 >= r8) goto L77
            r0.L$0 = r9
            r0.L$1 = r10
            r0.I$0 = r2
            r0.I$1 = r8
            r0.label = r4
            java.lang.Object r5 = io.ktor.utils.p007io.ByteReadChannelOperationsKt.readByte(r9, r0)
            if (r5 != r1) goto L5a
            return r1
        L5a:
            r7 = r5
            r5 = r9
            r9 = r2
            r2 = r10
            r10 = r7
        L5f:
            java.lang.Number r10 = (java.lang.Number) r10
            byte r10 = r10.byteValue()
            byte r6 = r2.m4309a(r9)
            if (r10 != r6) goto L71
            int r9 = r9 + 1
            r10 = r2
            r2 = r9
            r9 = r5
            goto L47
        L71:
            java.lang.String r8 = "Delimiter is not found"
            p000.C0522cg.m1953m(r8)
            return r3
        L77:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p007io.ByteReadChannelOperations_jvmKt.skipDelimiter(io.ktor.utils.io.ByteReadChannel, gu, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object skipDelimiter(ByteReadChannel byteReadChannel, ByteBuffer byteBuffer, Continuation<? super Unit> continuation) throws EOFException {
        Object objSkipDelimiter = skipDelimiter(byteReadChannel, ByteString(byteBuffer), continuation);
        return objSkipDelimiter == vz1.getCOROUTINE_SUSPENDED() ? objSkipDelimiter : Unit.INSTANCE;
    }

    public static final int readAvailable(ByteReadChannel byteReadChannel, n91 n91Var) {
        byteReadChannel.getClass();
        n91Var.getClass();
        if (byteReadChannel.isClosedForRead() || byteReadChannel.getReadBuffer().mo4810e()) {
            return -1;
        }
        C2757rs c2757rsMo4808a = byteReadChannel.getReadBuffer().mo4808a();
        if (!c2757rsMo4808a.mo4810e()) {
            xv3 xv3Var = c2757rsMo4808a.f14973a;
            xv3Var.getClass();
            byte[] bArr = xv3Var.f19216a;
            int i = xv3Var.f19217b;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, xv3Var.f19218c - i);
            byteBufferWrap.getClass();
            int iIntValue = ((Number) n91Var.invoke(byteBufferWrap)).intValue();
            if (iIntValue == 0) {
                return iIntValue;
            }
            if (iIntValue >= 0) {
                if (iIntValue <= xv3Var.m11419b()) {
                    c2757rsMo4808a.skip(iIntValue);
                    return iIntValue;
                }
                C0522cg.m1953m("Returned too many bytes");
                return 0;
            }
            C0522cg.m1953m("Returned negative read bytes count");
            return 0;
        }
        C0522cg.m1952l("Buffer is empty");
        return 0;
    }
}
