package io.ktor.util;

import androidx.media3.extractor.p003ts.TsExtractor;
import com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteWriteChannel;
import io.ktor.utils.p007io.ByteWriteChannelOperationsKt;
import io.ktor.utils.p007io.ByteWriteChannelOperations_jvmKt;
import io.ktor.utils.p007io.WriterScope;
import io.ktor.utils.p007io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.util.zip.Checksum;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.ba1;
import p000.fa0;
import p000.kh0;
import p000.nd1;
import p000.pa4;
import p000.qa0;
import p000.vz1;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class EncodersJvmKt {
    private static final int GZIP_HEADER_SIZE = 10;
    private static final Encoder Deflate = new Encoder() { // from class: io.ktor.util.EncodersJvmKt$Deflate$1
        @Override // io.ktor.util.Encoder
        public ByteReadChannel decode(ByteReadChannel byteReadChannel, fa0 fa0Var) {
            byteReadChannel.getClass();
            fa0Var.getClass();
            return EncodersJvmKt.inflate(byteReadChannel, false, fa0Var);
        }

        @Override // io.ktor.util.Encoder
        public ByteReadChannel encode(ByteReadChannel byteReadChannel, fa0 fa0Var) {
            byteReadChannel.getClass();
            fa0Var.getClass();
            return DeflaterKt.deflated$default(byteReadChannel, false, (ObjectPool) null, fa0Var, 2, (Object) null);
        }

        @Override // io.ktor.util.Encoder
        public ByteWriteChannel encode(ByteWriteChannel byteWriteChannel, fa0 fa0Var) {
            byteWriteChannel.getClass();
            fa0Var.getClass();
            return DeflaterKt.deflated$default(byteWriteChannel, false, (ObjectPool) null, fa0Var, 2, (Object) null);
        }
    };
    private static final Encoder GZip = new Encoder() { // from class: io.ktor.util.EncodersJvmKt$GZip$1
        @Override // io.ktor.util.Encoder
        public ByteReadChannel decode(ByteReadChannel byteReadChannel, fa0 fa0Var) {
            byteReadChannel.getClass();
            fa0Var.getClass();
            return EncodersJvmKt.inflate$default(byteReadChannel, false, fa0Var, 2, null);
        }

        @Override // io.ktor.util.Encoder
        public ByteReadChannel encode(ByteReadChannel byteReadChannel, fa0 fa0Var) {
            byteReadChannel.getClass();
            fa0Var.getClass();
            return DeflaterKt.deflated$default(byteReadChannel, true, (ObjectPool) null, fa0Var, 2, (Object) null);
        }

        @Override // io.ktor.util.Encoder
        public ByteWriteChannel encode(ByteWriteChannel byteWriteChannel, fa0 fa0Var) {
            byteWriteChannel.getClass();
            fa0Var.getClass();
            return DeflaterKt.deflated$default(byteWriteChannel, true, (ObjectPool) null, fa0Var, 2, (Object) null);
        }
    };

    /* JADX INFO: renamed from: io.ktor.util.EncodersJvmKt$inflate$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.util.EncodersJvmKt$inflate$1", m6770f = "EncodersJvm.kt", m6771l = {82, 99, ChromeCustomTabsActivity.CHROME_CUSTOM_TAB_REQUEST_CODE, 110, 117, 123, TsExtractor.TS_STREAM_TYPE_E_AC3}, m6772m = "invokeSuspend")
    public static final class C20271 extends pa4 implements ba1 {
        final /* synthetic */ boolean $gzip;
        final /* synthetic */ ByteReadChannel $source;
        byte B$0;
        byte B$1;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        short S$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20271(boolean z, ByteReadChannel byteReadChannel, Continuation<? super C20271> continuation) {
            super(2, continuation);
            this.$gzip = z;
            this.$source = byteReadChannel;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C20271 c20271 = new C20271(this.$gzip, this.$source, continuation);
            c20271.L$0 = obj;
            return c20271;
        }

        @Override // p000.ba1
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((C20271) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:68:0x022f A[Catch: all -> 0x003a, TRY_ENTER, TryCatch #2 {all -> 0x003a, blocks: (B:7:0x0032, B:94:0x02eb, B:88:0x02c4, B:90:0x02ca, B:95:0x0302, B:97:0x0306, B:99:0x030e, B:101:0x032e, B:104:0x0333, B:105:0x0357, B:106:0x0358, B:107:0x035f, B:108:0x0360, B:109:0x0383, B:110:0x0384, B:114:0x039e, B:115:0x03a5, B:74:0x0262, B:76:0x0268, B:78:0x026e, B:84:0x02b3, B:65:0x0225, B:68:0x022f, B:71:0x0248, B:73:0x0250, B:85:0x02b8, B:87:0x02be, B:116:0x03a6, B:17:0x0083, B:64:0x021c), top: B:125:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:70:0x0246  */
        /* JADX WARN: Code duplicated, block: B:71:0x0248 A[Catch: all -> 0x003a, PHI: r2 r3 r5 r7 r8 r9 r10
  0x0248: PHI (r2v25 zl3) = (r2v24 zl3), (r2v26 zl3) binds: [B:18:0x0086, B:69:0x0244] A[DONT_GENERATE, DONT_INLINE]
  0x0248: PHI (r3v12 java.util.zip.CRC32) = (r3v11 java.util.zip.CRC32), (r3v13 java.util.zip.CRC32) binds: [B:18:0x0086, B:69:0x0244] A[DONT_GENERATE, DONT_INLINE]
  0x0248: PHI (r5v17 java.lang.Object) = (r5v16 java.lang.Object), (r5v24 java.lang.Object) binds: [B:18:0x0086, B:69:0x0244] A[DONT_GENERATE, DONT_INLINE]
  0x0248: PHI (r7v20 io.ktor.utils.io.WriterScope) = (r7v19 io.ktor.utils.io.WriterScope), (r7v21 io.ktor.utils.io.WriterScope) binds: [B:18:0x0086, B:69:0x0244] A[DONT_GENERATE, DONT_INLINE]
  0x0248: PHI (r8v22 java.util.zip.Inflater) = (r8v20 java.util.zip.Inflater), (r8v23 java.util.zip.Inflater) binds: [B:18:0x0086, B:69:0x0244] A[DONT_GENERATE, DONT_INLINE]
  0x0248: PHI (r9v25 java.nio.ByteBuffer) = (r9v22 java.nio.ByteBuffer), (r9v26 java.nio.ByteBuffer) binds: [B:18:0x0086, B:69:0x0244] A[DONT_GENERATE, DONT_INLINE]
  0x0248: PHI (r10v22 java.nio.ByteBuffer) = (r10v19 java.nio.ByteBuffer), (r10v23 java.nio.ByteBuffer) binds: [B:18:0x0086, B:69:0x0244] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x003a, blocks: (B:7:0x0032, B:94:0x02eb, B:88:0x02c4, B:90:0x02ca, B:95:0x0302, B:97:0x0306, B:99:0x030e, B:101:0x032e, B:104:0x0333, B:105:0x0357, B:106:0x0358, B:107:0x035f, B:108:0x0360, B:109:0x0383, B:110:0x0384, B:114:0x039e, B:115:0x03a5, B:74:0x0262, B:76:0x0268, B:78:0x026e, B:84:0x02b3, B:65:0x0225, B:68:0x022f, B:71:0x0248, B:73:0x0250, B:85:0x02b8, B:87:0x02be, B:116:0x03a6, B:17:0x0083, B:64:0x021c), top: B:125:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:73:0x0250 A[Catch: all -> 0x003a, TryCatch #2 {all -> 0x003a, blocks: (B:7:0x0032, B:94:0x02eb, B:88:0x02c4, B:90:0x02ca, B:95:0x0302, B:97:0x0306, B:99:0x030e, B:101:0x032e, B:104:0x0333, B:105:0x0357, B:106:0x0358, B:107:0x035f, B:108:0x0360, B:109:0x0383, B:110:0x0384, B:114:0x039e, B:115:0x03a5, B:74:0x0262, B:76:0x0268, B:78:0x026e, B:84:0x02b3, B:65:0x0225, B:68:0x022f, B:71:0x0248, B:73:0x0250, B:85:0x02b8, B:87:0x02be, B:116:0x03a6, B:17:0x0083, B:64:0x021c), top: B:125:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:76:0x0268 A[Catch: all -> 0x003a, TryCatch #2 {all -> 0x003a, blocks: (B:7:0x0032, B:94:0x02eb, B:88:0x02c4, B:90:0x02ca, B:95:0x0302, B:97:0x0306, B:99:0x030e, B:101:0x032e, B:104:0x0333, B:105:0x0357, B:106:0x0358, B:107:0x035f, B:108:0x0360, B:109:0x0383, B:110:0x0384, B:114:0x039e, B:115:0x03a5, B:74:0x0262, B:76:0x0268, B:78:0x026e, B:84:0x02b3, B:65:0x0225, B:68:0x022f, B:71:0x0248, B:73:0x0250, B:85:0x02b8, B:87:0x02be, B:116:0x03a6, B:17:0x0083, B:64:0x021c), top: B:125:0x000b }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x024e -> B:65:0x0225). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x0250 -> B:74:0x0262). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x028f -> B:82:0x0297). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:93:0x02ea -> B:94:0x02eb). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p000.AbstractC2620on
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 976
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.EncodersJvmKt.C20271.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.util.EncodersJvmKt$inflateTo$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.util.EncodersJvmKt", m6770f = "EncodersJvm.kt", m6771l = {171}, m6772m = "inflateTo")
    public static final class C20281 extends z80 {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C20281(Continuation<? super C20281> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EncodersJvmKt.inflateTo(null, null, null, null, this);
        }
    }

    public static final Encoder getDeflate() {
        return Deflate;
    }

    public static final Encoder getGZip() {
        return GZip;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean has(int i, int i2) {
        return (i & i2) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteReadChannel inflate(ByteReadChannel byteReadChannel, boolean z, fa0 fa0Var) {
        return ByteWriteChannelOperationsKt.writer$default((qa0) nd1.f11104a, fa0Var, false, (ba1) new C20271(z, byteReadChannel, null), 2, (Object) null).getChannel();
    }

    public static /* synthetic */ ByteReadChannel inflate$default(ByteReadChannel byteReadChannel, boolean z, fa0 fa0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return inflate(byteReadChannel, z, fa0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object inflateTo(Inflater inflater, ByteWriteChannel byteWriteChannel, ByteBuffer byteBuffer, Checksum checksum, Continuation<? super Integer> continuation) throws DataFormatException {
        C20281 c20281;
        int iInflate;
        if (continuation instanceof C20281) {
            c20281 = (C20281) continuation;
            int i = c20281.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20281.label = i - Integer.MIN_VALUE;
            } else {
                c20281 = new C20281(continuation);
            }
        } else {
            c20281 = new C20281(continuation);
        }
        Object obj = c20281.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20281.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            byteBuffer.clear();
            iInflate = inflater.inflate(byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining());
            byteBuffer.position(byteBuffer.position() + iInflate);
            byteBuffer.flip();
            DeflaterKt.updateKeepPosition(checksum, byteBuffer);
            c20281.I$0 = iInflate;
            c20281.label = 1;
            if (ByteWriteChannelOperations_jvmKt.writeFully(byteWriteChannel, byteBuffer, c20281) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iInflate = c20281.I$0;
            AbstractC2425a.m6890b(obj);
        }
        return new Integer(iInflate);
    }
}
