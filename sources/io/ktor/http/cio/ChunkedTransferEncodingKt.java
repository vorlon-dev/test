package io.ktor.http.cio;

import androidx.media3.extractor.p003ts.TsExtractor;
import com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.p007io.ByteChannel;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteReadChannelOperationsKt;
import io.ktor.utils.p007io.ByteWriteChannel;
import io.ktor.utils.p007io.ByteWriteChannelOperationsKt;
import io.ktor.utils.p007io.ReaderJob;
import io.ktor.utils.p007io.ReaderScope;
import io.ktor.utils.p007io.WriterJob;
import io.ktor.utils.p007io.WriterScope;
import io.ktor.utils.p007io.core.StringsKt;
import io.ktor.utils.p007io.pool.DefaultPool;
import io.ktor.utils.p007io.pool.ObjectPool;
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
public final class ChunkedTransferEncodingKt {
    private static final int CHUNK_BUFFER_POOL_SIZE = 2048;
    private static final short CrLfShort = 3338;
    private static final int MAX_CHUNK_SIZE_LENGTH = 128;
    private static final ObjectPool<StringBuilder> ChunkSizeBufferPool = new DefaultPool<StringBuilder>() { // from class: io.ktor.http.cio.ChunkedTransferEncodingKt$ChunkSizeBufferPool$1
        @Override // io.ktor.utils.p007io.pool.DefaultPool
        public StringBuilder clearInstance(StringBuilder sb) {
            sb.getClass();
            sb.setLength(0);
            return sb;
        }

        @Override // io.ktor.utils.p007io.pool.DefaultPool
        public StringBuilder produceInstance() {
            return new StringBuilder(128);
        }
    };
    private static final byte[] CrLf = StringsKt.toByteArray$default(ServerSentEventKt.END_OF_LINE, null, 1, null);
    private static final byte[] LastChunkBytes = StringsKt.toByteArray$default("0\r\n\r\n", null, 1, null);

    /* JADX INFO: renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$1", m6770f = "ChunkedTransferEncoding.kt", m6771l = {54}, m6772m = "invokeSuspend")
    public static final class C19621 extends pa4 implements ba1 {
        final /* synthetic */ ByteReadChannel $input;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19621(ByteReadChannel byteReadChannel, Continuation<? super C19621> continuation) {
            super(2, continuation);
            this.$input = byteReadChannel;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C19621 c19621 = new C19621(this.$input, continuation);
            c19621.L$0 = obj;
            return c19621;
        }

        @Override // p000.ba1
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((C19621) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                WriterScope writerScope = (WriterScope) this.L$0;
                ByteReadChannel byteReadChannel = this.$input;
                ByteWriteChannel channel = writerScope.getChannel();
                this.label = 1;
                if (ChunkedTransferEncodingKt.decodeChunked(byteReadChannel, channel, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.cio.ChunkedTransferEncodingKt", m6770f = "ChunkedTransferEncoding.kt", m6771l = {72, 81, 82, 87, ChromeCustomTabsActivity.NO_HISTORY_CHROME_CUSTOM_TAB_REQUEST_CODE, ChromeCustomTabsActivity.NO_HISTORY_CHROME_CUSTOM_TAB_REQUEST_CODE}, m6772m = "decodeChunked")
    public static final class C19632 extends z80 {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C19632(Continuation<? super C19632> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChunkedTransferEncodingKt.decodeChunked((ByteReadChannel) null, (ByteWriteChannel) null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$encodeChunked$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.cio.ChunkedTransferEncodingKt$encodeChunked$1", m6770f = "ChunkedTransferEncoding.kt", m6771l = {122}, m6772m = "invokeSuspend")
    public static final class C19641 extends pa4 implements ba1 {
        final /* synthetic */ ByteWriteChannel $output;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19641(ByteWriteChannel byteWriteChannel, Continuation<? super C19641> continuation) {
            super(2, continuation);
            this.$output = byteWriteChannel;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C19641 c19641 = new C19641(this.$output, continuation);
            c19641.L$0 = obj;
            return c19641;
        }

        @Override // p000.ba1
        public final Object invoke(ReaderScope readerScope, Continuation<? super Unit> continuation) {
            return ((C19641) create(readerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                ReaderScope readerScope = (ReaderScope) this.L$0;
                ByteWriteChannel byteWriteChannel = this.$output;
                ByteReadChannel channel = readerScope.getChannel();
                this.label = 1;
                if (ChunkedTransferEncodingKt.encodeChunked(byteWriteChannel, channel, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$encodeChunked$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.cio.ChunkedTransferEncodingKt", m6770f = "ChunkedTransferEncoding.kt", m6771l = {175, TsExtractor.TS_STREAM_TYPE_E_AC3, 140, 146, 146}, m6772m = "encodeChunked")
    public static final class C19652 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C19652(Continuation<? super C19652> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChunkedTransferEncodingKt.encodeChunked(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$writeChunk$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.cio.ChunkedTransferEncodingKt", m6770f = "ChunkedTransferEncoding.kt", m6771l = {164, 165, 167, 168, 169}, m6772m = "writeChunk")
    public static final class C19661 extends z80 {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C19661(Continuation<? super C19661> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChunkedTransferEncodingKt.writeChunk(null, null, 0, 0, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6 A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:15:0x004d, B:34:0x00ce, B:36:0x00d6, B:38:0x00dc, B:40:0x00e2, B:47:0x00f9, B:51:0x0110, B:54:0x0125, B:56:0x012e, B:44:0x00ef, B:74:0x019c, B:75:0x01a3, B:21:0x006c, B:24:0x0083, B:27:0x0099), top: B:91:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00dc A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:15:0x004d, B:34:0x00ce, B:36:0x00d6, B:38:0x00dc, B:40:0x00e2, B:47:0x00f9, B:51:0x0110, B:54:0x0125, B:56:0x012e, B:44:0x00ef, B:74:0x019c, B:75:0x01a3, B:21:0x006c, B:24:0x0083, B:27:0x0099), top: B:91:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00e2 A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:15:0x004d, B:34:0x00ce, B:36:0x00d6, B:38:0x00dc, B:40:0x00e2, B:47:0x00f9, B:51:0x0110, B:54:0x0125, B:56:0x012e, B:44:0x00ef, B:74:0x019c, B:75:0x01a3, B:21:0x006c, B:24:0x0083, B:27:0x0099), top: B:91:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ef A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:15:0x004d, B:34:0x00ce, B:36:0x00d6, B:38:0x00dc, B:40:0x00e2, B:47:0x00f9, B:51:0x0110, B:54:0x0125, B:56:0x012e, B:44:0x00ef, B:74:0x019c, B:75:0x01a3, B:21:0x006c, B:24:0x0083, B:27:0x0099), top: B:91:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f9 A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:15:0x004d, B:34:0x00ce, B:36:0x00d6, B:38:0x00dc, B:40:0x00e2, B:47:0x00f9, B:51:0x0110, B:54:0x0125, B:56:0x012e, B:44:0x00ef, B:74:0x019c, B:75:0x01a3, B:21:0x006c, B:24:0x0083, B:27:0x0099), top: B:91:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x010b  */
    /* JADX WARN: Code duplicated, block: B:50:0x010d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0123  */
    /* JADX WARN: Code duplicated, block: B:54:0x0125 A[Catch: all -> 0x0059, PHI: r1 r3 r10 r12 r14 r15 r17
  0x0125: PHI (r1v9 io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$2) = 
  (r1v2 io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$2)
  (r1v10 io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$2)
 binds: [B:22:0x006f, B:52:0x0121] A[DONT_GENERATE, DONT_INLINE]
  0x0125: PHI (r3v12 ??) = (r3v27 ??), (r3v28 ??) binds: [B:22:0x006f, B:52:0x0121] A[DONT_GENERATE, DONT_INLINE]
  0x0125: PHI (r10v6 long) = (r10v3 long), (r10v7 long) binds: [B:22:0x006f, B:52:0x0121] A[DONT_GENERATE, DONT_INLINE]
  0x0125: PHI (r12v6 long) = (r12v4 long), (r12v9 long) binds: [B:22:0x006f, B:52:0x0121] A[DONT_GENERATE, DONT_INLINE]
  0x0125: PHI (r14v9 io.ktor.utils.io.ByteWriteChannel) = (r14v7 io.ktor.utils.io.ByteWriteChannel), (r14v10 io.ktor.utils.io.ByteWriteChannel) binds: [B:22:0x006f, B:52:0x0121] A[DONT_GENERATE, DONT_INLINE]
  0x0125: PHI (r15v5 io.ktor.utils.io.ByteReadChannel) = (r15v3 io.ktor.utils.io.ByteReadChannel), (r15v6 io.ktor.utils.io.ByteReadChannel) binds: [B:22:0x006f, B:52:0x0121] A[DONT_GENERATE, DONT_INLINE]
  0x0125: PHI (r17v3 long) = (r17v1 long), (r17v4 long) binds: [B:22:0x006f, B:52:0x0121] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0059, blocks: (B:15:0x004d, B:34:0x00ce, B:36:0x00d6, B:38:0x00dc, B:40:0x00e2, B:47:0x00f9, B:51:0x0110, B:54:0x0125, B:56:0x012e, B:44:0x00ef, B:74:0x019c, B:75:0x01a3, B:21:0x006c, B:24:0x0083, B:27:0x0099), top: B:91:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x014d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0161 A[Catch: all -> 0x017b, TryCatch #2 {all -> 0x017b, blocks: (B:60:0x0159, B:62:0x0161, B:30:0x00b0, B:68:0x0173, B:69:0x017a, B:72:0x0180, B:73:0x019b), top: B:93:0x0159 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0167  */
    /* JADX WARN: Code duplicated, block: B:66:0x016b  */
    /* JADX WARN: Code duplicated, block: B:67:0x016f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0173 A[Catch: all -> 0x017b, TryCatch #2 {all -> 0x017b, blocks: (B:60:0x0159, B:62:0x0161, B:30:0x00b0, B:68:0x0173, B:69:0x017a, B:72:0x0180, B:73:0x019b), top: B:93:0x0159 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0180 A[Catch: all -> 0x017b, TryCatch #2 {all -> 0x017b, blocks: (B:60:0x0159, B:62:0x0161, B:30:0x00b0, B:68:0x0173, B:69:0x017a, B:72:0x0180, B:73:0x019b), top: B:93:0x0159 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x019c A[Catch: all -> 0x0059, TRY_ENTER, TryCatch #1 {all -> 0x0059, blocks: (B:15:0x004d, B:34:0x00ce, B:36:0x00d6, B:38:0x00dc, B:40:0x00e2, B:47:0x00f9, B:51:0x0110, B:54:0x0125, B:56:0x012e, B:44:0x00ef, B:74:0x019c, B:75:0x01a3, B:21:0x006c, B:24:0x0083, B:27:0x0099), top: B:91:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.lang.Appendable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Appendable, java.lang.Object, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.CharSequence, java.lang.Object, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x014d -> B:17:0x0055). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object decodeChunked(io.ktor.utils.p007io.ByteReadChannel r22, io.ktor.utils.p007io.ByteWriteChannel r23, kotlin.coroutines.Continuation<? super kotlin.Unit> r24) {
        /*
            Method dump skipped, instruction units count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.ChunkedTransferEncodingKt.decodeChunked(io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:117:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:? A[LOOP:0: B:105:0x0098->B:124:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ae A[Catch: all -> 0x00cd, TRY_LEAVE, TryCatch #7 {all -> 0x00cd, blocks: (B:37:0x009e, B:39:0x00a4, B:41:0x00ae), top: B:117:0x009e }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00db A[Catch: all -> 0x015a, TryCatch #4 {all -> 0x015a, blocks: (B:50:0x00d5, B:52:0x00db, B:54:0x00ee, B:56:0x00fb, B:58:0x0107, B:78:0x015c, B:79:0x0163), top: B:111:0x00d5 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ee A[Catch: all -> 0x015a, TryCatch #4 {all -> 0x015a, blocks: (B:50:0x00d5, B:52:0x00db, B:54:0x00ee, B:56:0x00fb, B:58:0x0107, B:78:0x015c, B:79:0x0163), top: B:111:0x00d5 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00fb A[Catch: all -> 0x015a, TryCatch #4 {all -> 0x015a, blocks: (B:50:0x00d5, B:52:0x00db, B:54:0x00ee, B:56:0x00fb, B:58:0x0107, B:78:0x015c, B:79:0x0163), top: B:111:0x00d5 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0107 A[Catch: all -> 0x015a, TRY_LEAVE, TryCatch #4 {all -> 0x015a, blocks: (B:50:0x00d5, B:52:0x00db, B:54:0x00ee, B:56:0x00fb, B:58:0x0107, B:78:0x015c, B:79:0x0163), top: B:111:0x00d5 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x011d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0134  */
    /* JADX WARN: Code duplicated, block: B:66:0x0136 A[Catch: all -> 0x0141, TryCatch #0 {all -> 0x0141, blocks: (B:63:0x0128, B:66:0x0136, B:68:0x013c, B:71:0x0145, B:72:0x014c, B:73:0x014d, B:74:0x0154), top: B:104:0x0128 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x013c A[Catch: all -> 0x0141, TryCatch #0 {all -> 0x0141, blocks: (B:63:0x0128, B:66:0x0136, B:68:0x013c, B:71:0x0145, B:72:0x014c, B:73:0x014d, B:74:0x0154), top: B:104:0x0128 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0145 A[Catch: all -> 0x0141, TryCatch #0 {all -> 0x0141, blocks: (B:63:0x0128, B:66:0x0136, B:68:0x013c, B:71:0x0145, B:72:0x014c, B:73:0x014d, B:74:0x0154), top: B:104:0x0128 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x014d A[Catch: all -> 0x0141, TryCatch #0 {all -> 0x0141, blocks: (B:63:0x0128, B:66:0x0136, B:68:0x013c, B:71:0x0145, B:72:0x014c, B:73:0x014d, B:74:0x0154), top: B:104:0x0128 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x015c A[Catch: all -> 0x015a, TRY_ENTER, TryCatch #4 {all -> 0x015a, blocks: (B:50:0x00d5, B:52:0x00db, B:54:0x00ee, B:56:0x00fb, B:58:0x0107, B:78:0x015c, B:79:0x0163), top: B:111:0x00d5 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:80:0x0164  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00fb -> B:104:0x0128). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x011d -> B:62:0x0124). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x0164 -> B:105:0x0098). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:71:0x0145
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object encodeChunked(io.ktor.utils.p007io.ByteWriteChannel r20, io.ktor.utils.p007io.ByteReadChannel r21, kotlin.coroutines.Continuation<? super kotlin.Unit> r22) {
        /*
            Method dump skipped, instruction units count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.ChunkedTransferEncodingKt.encodeChunked(io.ktor.utils.io.ByteWriteChannel, io.ktor.utils.io.ByteReadChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final void rethrowCloseCause(ByteReadChannel byteReadChannel) throws Throwable {
        Throwable closedCause = byteReadChannel instanceof ByteChannel ? ((ByteChannel) byteReadChannel).getClosedCause() : null;
        if (closedCause != null) {
            throw closedCause;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0055 A[PHI: r11 r12
  0x0055: PHI (r11v4 int) = (r11v3 int), (r11v10 int) binds: [B:32:0x00bf, B:20:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x0055: PHI (r12v4 io.ktor.utils.io.ByteWriteChannel) = (r12v3 io.ktor.utils.io.ByteWriteChannel), (r12v16 io.ktor.utils.io.ByteWriteChannel) binds: [B:32:0x00bf, B:20:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e0, code lost:
    
        if (r12.flush(r5) == r0) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object writeChunk(io.ktor.utils.p007io.ByteWriteChannel r11, byte[] r12, int r13, int r14, kotlin.coroutines.Continuation<? super java.lang.Integer> r15) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.ChunkedTransferEncodingKt.writeChunk(io.ktor.utils.io.ByteWriteChannel, byte[], int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final ReaderJob encodeChunked(ByteWriteChannel byteWriteChannel, fa0 fa0Var) {
        byteWriteChannel.getClass();
        fa0Var.getClass();
        return ByteReadChannelOperationsKt.reader((qa0) nd1.f11104a, fa0Var, false, (ba1) new C19641(byteWriteChannel, null));
    }

    public static final WriterJob decodeChunked(qa0 qa0Var, ByteReadChannel byteReadChannel, long j) {
        qa0Var.getClass();
        byteReadChannel.getClass();
        return ByteWriteChannelOperationsKt.writer$default(qa0Var, qa0Var.getCoroutineContext(), false, (ba1) new C19621(byteReadChannel, null), 2, (Object) null);
    }

    public static final WriterJob decodeChunked(qa0 qa0Var, ByteReadChannel byteReadChannel) {
        qa0Var.getClass();
        byteReadChannel.getClass();
        return decodeChunked(qa0Var, byteReadChannel, -1L);
    }
}
