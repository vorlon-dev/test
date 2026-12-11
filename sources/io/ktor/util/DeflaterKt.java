package io.ktor.util;

import androidx.media3.extractor.flac.FlacConstants;
import com.google.protobuf.DescriptorProtos;
import com.ryanheise.audioservice.AudioService;
import io.ktor.util.cio.ByteBufferPoolKt;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteReadChannelOperationsKt;
import io.ktor.utils.p007io.ByteWriteChannel;
import io.ktor.utils.p007io.ByteWriteChannelOperationsKt;
import io.ktor.utils.p007io.ByteWriteChannelOperations_jvmKt;
import io.ktor.utils.p007io.ReaderScope;
import io.ktor.utils.p007io.WriterScope;
import io.ktor.utils.p007io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.util.zip.Checksum;
import java.util.zip.Deflater;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.ba1;
import p000.fa0;
import p000.in0;
import p000.kh0;
import p000.l91;
import p000.nd1;
import p000.pa4;
import p000.qa0;
import p000.vz1;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DeflaterKt {
    private static final byte[] GZIP_HEADER_PADDING = new byte[7];
    public static final short GZIP_MAGIC = -29921;

    /* JADX INFO: renamed from: io.ktor.util.DeflaterKt$deflateTo$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.util.DeflaterKt", m6770f = "Deflater.kt", m6771l = {72, 77, 82, 88, AudioService.KEYCODE_BYPASS_PLAY}, m6772m = "deflateTo")
    public static final class C20201 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C20201(Continuation<? super C20201> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeflaterKt.deflateTo(null, null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.util.DeflaterKt$deflateWhile$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.util.DeflaterKt", m6770f = "Deflater.kt", m6771l = {52}, m6772m = "deflateWhile")
    public static final class C20211 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C20211(Continuation<? super C20211> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeflaterKt.deflateWhile(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.util.DeflaterKt$deflated$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.util.DeflaterKt$deflated$1", m6770f = "Deflater.kt", m6771l = {112}, m6772m = "invokeSuspend")
    public static final class C20221 extends pa4 implements ba1 {
        final /* synthetic */ boolean $gzip;
        final /* synthetic */ ObjectPool<ByteBuffer> $pool;
        final /* synthetic */ ByteReadChannel $this_deflated;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20221(ByteReadChannel byteReadChannel, boolean z, ObjectPool<ByteBuffer> objectPool, Continuation<? super C20221> continuation) {
            super(2, continuation);
            this.$this_deflated = byteReadChannel;
            this.$gzip = z;
            this.$pool = objectPool;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C20221 c20221 = new C20221(this.$this_deflated, this.$gzip, this.$pool, continuation);
            c20221.L$0 = obj;
            return c20221;
        }

        @Override // p000.ba1
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((C20221) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                WriterScope writerScope = (WriterScope) this.L$0;
                ByteReadChannel byteReadChannel = this.$this_deflated;
                ByteWriteChannel channel = writerScope.getChannel();
                boolean z = this.$gzip;
                ObjectPool<ByteBuffer> objectPool = this.$pool;
                this.label = 1;
                if (DeflaterKt.deflateTo(byteReadChannel, channel, z, objectPool, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.ktor.util.DeflaterKt$deflated$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.util.DeflaterKt$deflated$2", m6770f = "Deflater.kt", m6771l = {127}, m6772m = "invokeSuspend")
    public static final class C20232 extends pa4 implements ba1 {
        final /* synthetic */ boolean $gzip;
        final /* synthetic */ ObjectPool<ByteBuffer> $pool;
        final /* synthetic */ ByteWriteChannel $this_deflated;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20232(ByteWriteChannel byteWriteChannel, boolean z, ObjectPool<ByteBuffer> objectPool, Continuation<? super C20232> continuation) {
            super(2, continuation);
            this.$this_deflated = byteWriteChannel;
            this.$gzip = z;
            this.$pool = objectPool;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C20232 c20232 = new C20232(this.$this_deflated, this.$gzip, this.$pool, continuation);
            c20232.L$0 = obj;
            return c20232;
        }

        @Override // p000.ba1
        public final Object invoke(ReaderScope readerScope, Continuation<? super Unit> continuation) {
            return ((C20232) create(readerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                ByteReadChannel channel = ((ReaderScope) this.L$0).getChannel();
                ByteWriteChannel byteWriteChannel = this.$this_deflated;
                boolean z = this.$gzip;
                ObjectPool<ByteBuffer> objectPool = this.$pool;
                this.label = 1;
                if (DeflaterKt.deflateTo(channel, byteWriteChannel, z, objectPool, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.ktor.util.DeflaterKt$putGzipHeader$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.util.DeflaterKt", m6770f = "Deflater.kt", m6771l = {37, FlacConstants.STREAM_INFO_BLOCK_SIZE, 39}, m6772m = "putGzipHeader")
    public static final class C20241 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C20241(Continuation<? super C20241> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeflaterKt.putGzipHeader(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.util.DeflaterKt$putGzipTrailer$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.util.DeflaterKt", m6770f = "Deflater.kt", m6771l = {43, DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER}, m6772m = "putGzipTrailer")
    public static final class C20251 extends z80 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C20251(Continuation<? super C20251> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeflaterKt.putGzipTrailer(null, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:58:0x0170 A[Catch: all -> 0x01da, TRY_LEAVE, TryCatch #4 {all -> 0x01da, blocks: (B:81:0x0208, B:56:0x016a, B:58:0x0170, B:74:0x01dd, B:76:0x01e3, B:88:0x0230), top: B:98:0x016a }] */
    /* JADX WARN: Code duplicated, block: B:61:0x018d  */
    /* JADX WARN: Code duplicated, block: B:64:0x019e A[Catch: all -> 0x01ce, TRY_LEAVE, TryCatch #6 {all -> 0x01ce, blocks: (B:62:0x0196, B:64:0x019e), top: B:101:0x0196 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x00e4: MOVE (r1 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]), block:B:37:0x00e1 */
    /* JADX WARN: Path cross not found for [B:91:0x002e, B:41:0x010d], limit reached: 102 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v22, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r19v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.util.zip.Deflater] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x01d4 -> B:98:0x016a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object deflateTo(io.ktor.utils.p007io.ByteReadChannel r17, io.ktor.utils.p007io.ByteWriteChannel r18, boolean r19, io.ktor.utils.p007io.pool.ObjectPool<java.nio.ByteBuffer> r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instruction units count: 571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.DeflaterKt.deflateTo(io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel, boolean, io.ktor.utils.io.pool.ObjectPool, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object deflateTo$default(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, boolean z, ObjectPool objectPool, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            objectPool = ByteBufferPoolKt.getKtorDefaultPool();
        }
        return deflateTo(byteReadChannel, byteWriteChannel, z, objectPool, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean deflateTo$lambda$2(Deflater deflater) {
        return !deflater.needsInput();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean deflateTo$lambda$4(Deflater deflater) {
        return !deflater.finished();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object deflateWhile(ByteWriteChannel byteWriteChannel, Deflater deflater, ByteBuffer byteBuffer, l91 l91Var, Continuation<? super Unit> continuation) {
        C20211 c20211;
        if (continuation instanceof C20211) {
            c20211 = (C20211) continuation;
            int i = c20211.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20211.label = i - Integer.MIN_VALUE;
            } else {
                c20211 = new C20211(continuation);
            }
        } else {
            c20211 = new C20211(continuation);
        }
        Object obj = c20211.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20211.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l91 l91Var2 = (l91) c20211.L$3;
            ByteBuffer byteBuffer2 = (ByteBuffer) c20211.L$2;
            Deflater deflater2 = (Deflater) c20211.L$1;
            ByteWriteChannel byteWriteChannel2 = (ByteWriteChannel) c20211.L$0;
            AbstractC2425a.m6890b(obj);
            l91Var = l91Var2;
            byteWriteChannel = byteWriteChannel2;
            byteBuffer = byteBuffer2;
            deflater = deflater2;
        }
        while (((Boolean) l91Var.invoke()).booleanValue()) {
            byteBuffer.clear();
            deflateTo(deflater, byteBuffer);
            byteBuffer.flip();
            c20211.L$0 = byteWriteChannel;
            c20211.L$1 = deflater;
            c20211.L$2 = byteBuffer;
            c20211.L$3 = l91Var;
            c20211.label = 1;
            if (ByteWriteChannelOperations_jvmKt.writeFully(byteWriteChannel, byteBuffer, c20211) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    public static final ByteReadChannel deflated(ByteReadChannel byteReadChannel, boolean z, ObjectPool<ByteBuffer> objectPool, fa0 fa0Var) {
        byteReadChannel.getClass();
        objectPool.getClass();
        fa0Var.getClass();
        return ByteWriteChannelOperationsKt.writer((qa0) nd1.f11104a, fa0Var, true, (ba1) new C20221(byteReadChannel, z, objectPool, null)).getChannel();
    }

    public static ByteReadChannel deflated$default(ByteReadChannel byteReadChannel, boolean z, ObjectPool objectPool, fa0 fa0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            objectPool = ByteBufferPoolKt.getKtorDefaultPool();
        }
        if ((i & 4) != 0) {
            fa0Var = in0.f7321b;
        }
        return deflated(byteReadChannel, z, (ObjectPool<ByteBuffer>) objectPool, fa0Var);
    }

    public static final byte[] getGZIP_HEADER_PADDING() {
        return GZIP_HEADER_PADDING;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0079, code lost:
    
        if (io.ktor.utils.p007io.ByteWriteChannelOperationsKt.writeFully$default(r1, r2, 0, 0, r5, 6, null) == r0) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object putGzipHeader(io.ktor.utils.p007io.ByteWriteChannel r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            boolean r0 = r9 instanceof io.ktor.util.DeflaterKt.C20241
            if (r0 == 0) goto L14
            r0 = r9
            io.ktor.util.DeflaterKt$putGzipHeader$1 r0 = (io.ktor.util.DeflaterKt.C20241) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r5 = r0
            goto L1a
        L14:
            io.ktor.util.DeflaterKt$putGzipHeader$1 r0 = new io.ktor.util.DeflaterKt$putGzipHeader$1
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r9 = r5.result
            java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 0
            r3 = 3
            r4 = 2
            r6 = 1
            if (r1 == 0) goto L4a
            if (r1 == r6) goto L42
            if (r1 == r4) goto L38
            if (r1 != r3) goto L32
            kotlin.AbstractC2425a.m6890b(r9)
            goto L7c
        L32:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r8)
            return r2
        L38:
            java.lang.Object r8 = r5.L$0
            io.ktor.utils.io.ByteWriteChannel r8 = (io.ktor.utils.p007io.ByteWriteChannel) r8
            kotlin.AbstractC2425a.m6890b(r9)
        L3f:
            r1 = r8
            r8 = r2
            goto L6b
        L42:
            java.lang.Object r8 = r5.L$0
            io.ktor.utils.io.ByteWriteChannel r8 = (io.ktor.utils.p007io.ByteWriteChannel) r8
            kotlin.AbstractC2425a.m6890b(r9)
            goto L5e
        L4a:
            kotlin.AbstractC2425a.m6890b(r9)
            r9 = -29921(0xffffffffffff8b1f, float:NaN)
            short r9 = java.lang.Short.reverseBytes(r9)
            r5.L$0 = r8
            r5.label = r6
            java.lang.Object r9 = io.ktor.utils.p007io.ByteWriteChannelOperationsKt.writeShort(r8, r9, r5)
            if (r9 != r0) goto L5e
            goto L7b
        L5e:
            r5.L$0 = r8
            r5.label = r4
            r9 = 8
            java.lang.Object r9 = io.ktor.utils.p007io.ByteWriteChannelOperationsKt.writeByte(r8, r9, r5)
            if (r9 != r0) goto L3f
            goto L7b
        L6b:
            byte[] r2 = io.ktor.util.DeflaterKt.GZIP_HEADER_PADDING
            r5.L$0 = r8
            r5.label = r3
            r3 = 0
            r4 = 0
            r6 = 6
            r7 = 0
            java.lang.Object r8 = io.ktor.utils.p007io.ByteWriteChannelOperationsKt.writeFully$default(r1, r2, r3, r4, r5, r6, r7)
            if (r8 != r0) goto L7c
        L7b:
            return r0
        L7c:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.DeflaterKt.putGzipHeader(io.ktor.utils.io.ByteWriteChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006b, code lost:
    
        if (io.ktor.utils.p007io.ByteWriteChannelOperationsKt.writeInt(r8, r9, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object putGzipTrailer(io.ktor.utils.p007io.ByteWriteChannel r8, java.util.zip.Checksum r9, java.util.zip.Deflater r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            boolean r0 = r11 instanceof io.ktor.util.DeflaterKt.C20251
            if (r0 == 0) goto L13
            r0 = r11
            io.ktor.util.DeflaterKt$putGzipTrailer$1 r0 = (io.ktor.util.DeflaterKt.C20251) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.util.DeflaterKt$putGzipTrailer$1 r0 = new io.ktor.util.DeflaterKt$putGzipTrailer$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L40
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            kotlin.AbstractC2425a.m6890b(r11)
            goto L6e
        L2d:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r8)
            return r3
        L33:
            java.lang.Object r8 = r0.L$1
            r10 = r8
            java.util.zip.Deflater r10 = (java.util.zip.Deflater) r10
            java.lang.Object r8 = r0.L$0
            io.ktor.utils.io.ByteWriteChannel r8 = (io.ktor.utils.p007io.ByteWriteChannel) r8
            kotlin.AbstractC2425a.m6890b(r11)
            goto L59
        L40:
            kotlin.AbstractC2425a.m6890b(r11)
            long r6 = r9.getValue()
            int r9 = (int) r6
            int r9 = java.lang.Integer.reverseBytes(r9)
            r0.L$0 = r8
            r0.L$1 = r10
            r0.label = r5
            java.lang.Object r9 = io.ktor.utils.p007io.ByteWriteChannelOperationsKt.writeInt(r8, r9, r0)
            if (r9 != r1) goto L59
            goto L6d
        L59:
            int r9 = r10.getTotalIn()
            int r9 = java.lang.Integer.reverseBytes(r9)
            r0.L$0 = r3
            r0.L$1 = r3
            r0.label = r4
            java.lang.Object r8 = io.ktor.utils.p007io.ByteWriteChannelOperationsKt.writeInt(r8, r9, r0)
            if (r8 != r1) goto L6e
        L6d:
            return r1
        L6e:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.DeflaterKt.putGzipTrailer(io.ktor.utils.io.ByteWriteChannel, java.util.zip.Checksum, java.util.zip.Deflater, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final void setInputBuffer(Deflater deflater, ByteBuffer byteBuffer) {
        if (!byteBuffer.hasArray()) {
            C0522cg.m1952l("buffer need to be array-backed");
            return;
        }
        deflater.setInput(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining());
    }

    public static final void updateKeepPosition(Checksum checksum, ByteBuffer byteBuffer) {
        checksum.getClass();
        byteBuffer.getClass();
        if (!byteBuffer.hasArray()) {
            C0522cg.m1952l("buffer need to be array-backed");
            return;
        }
        checksum.update(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining());
    }

    public static ByteWriteChannel deflated$default(ByteWriteChannel byteWriteChannel, boolean z, ObjectPool objectPool, fa0 fa0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            objectPool = ByteBufferPoolKt.getKtorDefaultPool();
        }
        if ((i & 4) != 0) {
            fa0Var = in0.f7321b;
        }
        return deflated(byteWriteChannel, z, (ObjectPool<ByteBuffer>) objectPool, fa0Var);
    }

    private static final void deflateTo(Deflater deflater, ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            byteBuffer.position(byteBuffer.position() + deflater.deflate(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining()));
        }
    }

    public static final ByteWriteChannel deflated(ByteWriteChannel byteWriteChannel, boolean z, ObjectPool<ByteBuffer> objectPool, fa0 fa0Var) {
        byteWriteChannel.getClass();
        objectPool.getClass();
        fa0Var.getClass();
        return ByteReadChannelOperationsKt.reader((qa0) nd1.f11104a, fa0Var, true, (ba1) new C20232(byteWriteChannel, z, objectPool, null)).getChannel();
    }
}
