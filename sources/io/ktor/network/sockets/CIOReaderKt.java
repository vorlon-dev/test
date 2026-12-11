package io.ktor.network.sockets;

import com.google.firebase.firestore.index.FirestoreIndexValueWriter;
import com.google.protobuf.DescriptorProtos;
import io.ktor.network.selector.SelectInterest;
import io.ktor.network.selector.Selectable;
import io.ktor.network.selector.SelectorManager;
import io.ktor.utils.p007io.ByteChannel;
import io.ktor.utils.p007io.ByteWriteChannel;
import io.ktor.utils.p007io.ByteWriteChannelOperationsKt;
import io.ktor.utils.p007io.ByteWriteChannelOperations_jvmKt;
import io.ktor.utils.p007io.WriterJob;
import io.ktor.utils.p007io.WriterScope;
import io.ktor.utils.p007io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C2884us;
import p000.ba1;
import p000.cj0;
import p000.in0;
import p000.kh0;
import p000.kj0;
import p000.la0;
import p000.pa4;
import p000.qa0;
import p000.vz1;
import p000.z80;
import p000.zl3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CIOReaderKt {

    /* JADX INFO: renamed from: io.ktor.network.sockets.CIOReaderKt$attachForReadingDirectImpl$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.network.sockets.CIOReaderKt$attachForReadingDirectImpl$1", m6770f = "CIOReader.kt", m6771l = {96, 105, 108, 109, 96, 105, 108, 109}, m6772m = "invokeSuspend")
    public static final class C19921 extends pa4 implements ba1 {
        final /* synthetic */ ByteChannel $channel;
        final /* synthetic */ ReadableByteChannel $nioChannel;
        final /* synthetic */ Selectable $selectable;
        final /* synthetic */ SelectorManager $selector;
        final /* synthetic */ SocketOptions.TCPClientSocketOptions $socketOptions;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19921(Selectable selectable, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, ByteChannel byteChannel, ReadableByteChannel readableByteChannel, SelectorManager selectorManager, Continuation<? super C19921> continuation) {
            super(2, continuation);
            this.$selectable = selectable;
            this.$socketOptions = tCPClientSocketOptions;
            this.$channel = byteChannel;
            this.$nioChannel = readableByteChannel;
            this.$selector = selectorManager;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C19921 c19921 = new C19921(this.$selectable, this.$socketOptions, this.$channel, this.$nioChannel, this.$selector, continuation);
            c19921.L$0 = obj;
            return c19921;
        }

        @Override // p000.ba1
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((C19921) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:58:0x017d A[Catch: all -> 0x00a2, PHI: r1 r4 r5 r6 r7
  0x017d: PHI (r1v19 io.ktor.network.selector.SelectorManager) = 
  (r1v5 io.ktor.network.selector.SelectorManager)
  (r1v17 io.ktor.network.selector.SelectorManager)
  (r1v20 io.ktor.network.selector.SelectorManager)
 binds: [B:29:0x00d3, B:65:0x01ad, B:56:0x0179] A[DONT_GENERATE, DONT_INLINE]
  0x017d: PHI (r4v19 io.ktor.network.selector.Selectable) = 
  (r4v5 io.ktor.network.selector.Selectable)
  (r4v17 io.ktor.network.selector.Selectable)
  (r4v20 io.ktor.network.selector.Selectable)
 binds: [B:29:0x00d3, B:65:0x01ad, B:56:0x0179] A[DONT_GENERATE, DONT_INLINE]
  0x017d: PHI (r5v20 java.nio.channels.ReadableByteChannel) = 
  (r5v6 java.nio.channels.ReadableByteChannel)
  (r5v18 java.nio.channels.ReadableByteChannel)
  (r5v21 java.nio.channels.ReadableByteChannel)
 binds: [B:29:0x00d3, B:65:0x01ad, B:56:0x0179] A[DONT_GENERATE, DONT_INLINE]
  0x017d: PHI (r6v18 io.ktor.utils.io.ByteChannel) = (r6v4 io.ktor.utils.io.ByteChannel), (r6v16 io.ktor.utils.io.ByteChannel), (r6v19 io.ktor.utils.io.ByteChannel) binds: [B:29:0x00d3, B:65:0x01ad, B:56:0x0179] A[DONT_GENERATE, DONT_INLINE]
  0x017d: PHI (r7v19 io.ktor.network.util.Timeout) = (r7v5 io.ktor.network.util.Timeout), (r7v17 io.ktor.network.util.Timeout), (r7v20 io.ktor.network.util.Timeout) binds: [B:29:0x00d3, B:65:0x01ad, B:56:0x0179] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x00a2, blocks: (B:88:0x022c, B:43:0x012b, B:45:0x0133, B:47:0x013d, B:51:0x015a, B:53:0x0162, B:55:0x0168, B:58:0x017d, B:61:0x0192, B:64:0x01a7, B:67:0x01b1, B:92:0x0238, B:93:0x023b, B:95:0x0243, B:105:0x0268, B:89:0x0232, B:90:0x0235, B:21:0x009d, B:26:0x00ba, B:29:0x00d3, B:32:0x00ec, B:35:0x00f9, B:37:0x0105, B:40:0x0112, B:7:0x0029, B:85:0x0222, B:79:0x01f5, B:82:0x020b, B:87:0x022a, B:68:0x01b4, B:72:0x01d1, B:74:0x01d9, B:76:0x01df, B:12:0x004a, B:15:0x0067, B:18:0x0084), top: B:116:0x0008, inners: #3 }] */
        /* JADX WARN: Code duplicated, block: B:60:0x0190  */
        /* JADX WARN: Code duplicated, block: B:61:0x0192 A[Catch: all -> 0x00a2, PHI: r1 r4 r5 r6 r7
  0x0192: PHI (r1v18 io.ktor.network.selector.SelectorManager) = (r1v7 io.ktor.network.selector.SelectorManager), (r1v19 io.ktor.network.selector.SelectorManager) binds: [B:26:0x00ba, B:59:0x018e] A[DONT_GENERATE, DONT_INLINE]
  0x0192: PHI (r4v18 io.ktor.network.selector.Selectable) = (r4v7 io.ktor.network.selector.Selectable), (r4v19 io.ktor.network.selector.Selectable) binds: [B:26:0x00ba, B:59:0x018e] A[DONT_GENERATE, DONT_INLINE]
  0x0192: PHI (r5v19 java.nio.channels.ReadableByteChannel) = (r5v8 java.nio.channels.ReadableByteChannel), (r5v20 java.nio.channels.ReadableByteChannel) binds: [B:26:0x00ba, B:59:0x018e] A[DONT_GENERATE, DONT_INLINE]
  0x0192: PHI (r6v17 io.ktor.utils.io.ByteChannel) = (r6v6 io.ktor.utils.io.ByteChannel), (r6v18 io.ktor.utils.io.ByteChannel) binds: [B:26:0x00ba, B:59:0x018e] A[DONT_GENERATE, DONT_INLINE]
  0x0192: PHI (r7v18 io.ktor.network.util.Timeout) = (r7v7 io.ktor.network.util.Timeout), (r7v19 io.ktor.network.util.Timeout) binds: [B:26:0x00ba, B:59:0x018e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x00a2, blocks: (B:88:0x022c, B:43:0x012b, B:45:0x0133, B:47:0x013d, B:51:0x015a, B:53:0x0162, B:55:0x0168, B:58:0x017d, B:61:0x0192, B:64:0x01a7, B:67:0x01b1, B:92:0x0238, B:93:0x023b, B:95:0x0243, B:105:0x0268, B:89:0x0232, B:90:0x0235, B:21:0x009d, B:26:0x00ba, B:29:0x00d3, B:32:0x00ec, B:35:0x00f9, B:37:0x0105, B:40:0x0112, B:7:0x0029, B:85:0x0222, B:79:0x01f5, B:82:0x020b, B:87:0x022a, B:68:0x01b4, B:72:0x01d1, B:74:0x01d9, B:76:0x01df, B:12:0x004a, B:15:0x0067, B:18:0x0084), top: B:116:0x0008, inners: #3 }] */
        /* JADX WARN: Code duplicated, block: B:63:0x01a5  */
        /* JADX WARN: Code duplicated, block: B:64:0x01a7 A[Catch: all -> 0x00a2, PHI: r1 r4 r5 r6 r7 r14
  0x01a7: PHI (r1v17 io.ktor.network.selector.SelectorManager) = (r1v9 io.ktor.network.selector.SelectorManager), (r1v18 io.ktor.network.selector.SelectorManager) binds: [B:21:0x009d, B:62:0x01a3] A[DONT_GENERATE, DONT_INLINE]
  0x01a7: PHI (r4v17 io.ktor.network.selector.Selectable) = (r4v9 io.ktor.network.selector.Selectable), (r4v18 io.ktor.network.selector.Selectable) binds: [B:21:0x009d, B:62:0x01a3] A[DONT_GENERATE, DONT_INLINE]
  0x01a7: PHI (r5v18 java.nio.channels.ReadableByteChannel) = (r5v10 java.nio.channels.ReadableByteChannel), (r5v19 java.nio.channels.ReadableByteChannel) binds: [B:21:0x009d, B:62:0x01a3] A[DONT_GENERATE, DONT_INLINE]
  0x01a7: PHI (r6v16 io.ktor.utils.io.ByteChannel) = (r6v8 io.ktor.utils.io.ByteChannel), (r6v17 io.ktor.utils.io.ByteChannel) binds: [B:21:0x009d, B:62:0x01a3] A[DONT_GENERATE, DONT_INLINE]
  0x01a7: PHI (r7v17 io.ktor.network.util.Timeout) = (r7v9 io.ktor.network.util.Timeout), (r7v18 io.ktor.network.util.Timeout) binds: [B:21:0x009d, B:62:0x01a3] A[DONT_GENERATE, DONT_INLINE]
  0x01a7: PHI (r14v19 java.lang.Object) = (r14v0 java.lang.Object), (r14v23 java.lang.Object) binds: [B:21:0x009d, B:62:0x01a3] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x00a2, blocks: (B:88:0x022c, B:43:0x012b, B:45:0x0133, B:47:0x013d, B:51:0x015a, B:53:0x0162, B:55:0x0168, B:58:0x017d, B:61:0x0192, B:64:0x01a7, B:67:0x01b1, B:92:0x0238, B:93:0x023b, B:95:0x0243, B:105:0x0268, B:89:0x0232, B:90:0x0235, B:21:0x009d, B:26:0x00ba, B:29:0x00d3, B:32:0x00ec, B:35:0x00f9, B:37:0x0105, B:40:0x0112, B:7:0x0029, B:85:0x0222, B:79:0x01f5, B:82:0x020b, B:87:0x022a, B:68:0x01b4, B:72:0x01d1, B:74:0x01d9, B:76:0x01df, B:12:0x004a, B:15:0x0067, B:18:0x0084), top: B:116:0x0008, inners: #3 }] */
        /* JADX WARN: Code duplicated, block: B:66:0x01af  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0162 -> B:43:0x012b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0166 -> B:43:0x012b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x01ad -> B:58:0x017d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x01af -> B:43:0x012b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x01d9 -> B:87:0x022a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x01dd -> B:87:0x022a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x021f -> B:85:0x0222). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p000.AbstractC2620on
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 670
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.CIOReaderKt.C19921.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.network.sockets.CIOReaderKt$attachForReadingImpl$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.network.sockets.CIOReaderKt$attachForReadingImpl$1", m6770f = "CIOReader.kt", m6771l = {42, DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER, 42, DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER, FirestoreIndexValueWriter.INDEX_TYPE_MAP}, m6772m = "invokeSuspend")
    public static final class C19931 extends pa4 implements ba1 {
        final /* synthetic */ ByteBuffer $buffer;
        final /* synthetic */ ByteChannel $channel;
        final /* synthetic */ ReadableByteChannel $nioChannel;
        final /* synthetic */ ObjectPool<ByteBuffer> $pool;
        final /* synthetic */ Selectable $selectable;
        final /* synthetic */ SelectorManager $selector;
        final /* synthetic */ SocketOptions.TCPClientSocketOptions $socketOptions;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19931(SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, ByteChannel byteChannel, Selectable selectable, ByteBuffer byteBuffer, ObjectPool<ByteBuffer> objectPool, ReadableByteChannel readableByteChannel, SelectorManager selectorManager, Continuation<? super C19931> continuation) {
            super(2, continuation);
            this.$socketOptions = tCPClientSocketOptions;
            this.$channel = byteChannel;
            this.$selectable = selectable;
            this.$buffer = byteBuffer;
            this.$pool = objectPool;
            this.$nioChannel = readableByteChannel;
            this.$selector = selectorManager;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C19931 c19931 = new C19931(this.$socketOptions, this.$channel, this.$selectable, this.$buffer, this.$pool, this.$nioChannel, this.$selector, continuation);
            c19931.L$0 = obj;
            return c19931;
        }

        @Override // p000.ba1
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((C19931) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:105:0x01e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:55:0x0165 A[Catch: all -> 0x0051, PHI: r2 r9 r10 r11 r12 r13 r14 r15
  0x0165: PHI (r2v18 io.ktor.network.util.Timeout) = (r2v14 io.ktor.network.util.Timeout), (r2v28 io.ktor.network.util.Timeout) binds: [B:66:0x01c6, B:54:0x0162] A[DONT_GENERATE, DONT_INLINE]
  0x0165: PHI (r9v6 zl3) = (r9v2 zl3), (r9v18 zl3) binds: [B:66:0x01c6, B:54:0x0162] A[DONT_GENERATE, DONT_INLINE]
  0x0165: PHI (r10v6 java.nio.channels.ReadableByteChannel) = (r10v2 java.nio.channels.ReadableByteChannel), (r10v15 java.nio.channels.ReadableByteChannel) binds: [B:66:0x01c6, B:54:0x0162] A[DONT_GENERATE, DONT_INLINE]
  0x0165: PHI (r11v4 java.nio.ByteBuffer) = (r11v1 java.nio.ByteBuffer), (r11v9 java.nio.ByteBuffer) binds: [B:66:0x01c6, B:54:0x0162] A[DONT_GENERATE, DONT_INLINE]
  0x0165: PHI (r12v4 io.ktor.utils.io.ByteChannel) = (r12v0 io.ktor.utils.io.ByteChannel), (r12v12 io.ktor.utils.io.ByteChannel) binds: [B:66:0x01c6, B:54:0x0162] A[DONT_GENERATE, DONT_INLINE]
  0x0165: PHI (r13v5 io.ktor.network.util.Timeout) = (r13v2 io.ktor.network.util.Timeout), (r13v13 io.ktor.network.util.Timeout) binds: [B:66:0x01c6, B:54:0x0162] A[DONT_GENERATE, DONT_INLINE]
  0x0165: PHI (r14v5 io.ktor.network.selector.Selectable) = (r14v1 io.ktor.network.selector.Selectable), (r14v14 io.ktor.network.selector.Selectable) binds: [B:66:0x01c6, B:54:0x0162] A[DONT_GENERATE, DONT_INLINE]
  0x0165: PHI (r15v5 io.ktor.network.selector.SelectorManager) = (r15v1 io.ktor.network.selector.SelectorManager), (r15v12 io.ktor.network.selector.SelectorManager) binds: [B:66:0x01c6, B:54:0x0162] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #1 {all -> 0x0051, blocks: (B:55:0x0165, B:57:0x016d, B:61:0x0196, B:65:0x01c4, B:67:0x01c8, B:17:0x004c, B:22:0x0074), top: B:102:0x000e, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x016d A[Catch: all -> 0x0051, TryCatch #1 {all -> 0x0051, blocks: (B:55:0x0165, B:57:0x016d, B:61:0x0196, B:65:0x01c4, B:67:0x01c8, B:17:0x004c, B:22:0x0074), top: B:102:0x000e, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:59:0x0185  */
        /* JADX WARN: Code duplicated, block: B:60:0x0187  */
        /* JADX WARN: Code duplicated, block: B:63:0x01b3  */
        /* JADX WARN: Code duplicated, block: B:64:0x01b5 A[PHI: r2 r9 r10 r11 r12 r13 r14 r15
  0x01b5: PHI (r2v15 io.ktor.network.selector.SelectorManager) = (r2v17 io.ktor.network.selector.SelectorManager), (r2v37 io.ktor.network.selector.SelectorManager) binds: [B:62:0x01b1, B:17:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x01b5: PHI (r9v3 io.ktor.network.selector.Selectable) = (r9v5 io.ktor.network.selector.Selectable), (r9v26 io.ktor.network.selector.Selectable) binds: [B:62:0x01b1, B:17:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x01b5: PHI (r10v3 io.ktor.utils.io.ByteChannel) = (r10v5 io.ktor.utils.io.ByteChannel), (r10v23 io.ktor.utils.io.ByteChannel) binds: [B:62:0x01b1, B:17:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x01b5: PHI (r11v2 java.nio.ByteBuffer) = (r11v3 java.nio.ByteBuffer), (r11v17 java.nio.ByteBuffer) binds: [B:62:0x01b1, B:17:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x01b5: PHI (r12v1 java.nio.channels.ReadableByteChannel) = (r12v3 java.nio.channels.ReadableByteChannel), (r12v20 java.nio.channels.ReadableByteChannel) binds: [B:62:0x01b1, B:17:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x01b5: PHI (r13v3 io.ktor.network.util.Timeout) = (r13v4 io.ktor.network.util.Timeout), (r13v21 io.ktor.network.util.Timeout) binds: [B:62:0x01b1, B:17:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x01b5: PHI (r14v2 zl3) = (r14v4 zl3), (r14v22 zl3) binds: [B:62:0x01b1, B:17:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x01b5: PHI (r15v2 io.ktor.network.util.Timeout) = (r15v4 io.ktor.network.util.Timeout), (r15v16 io.ktor.network.util.Timeout) binds: [B:62:0x01b1, B:17:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:67:0x01c8 A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #1 {all -> 0x0051, blocks: (B:55:0x0165, B:57:0x016d, B:61:0x0196, B:65:0x01c4, B:67:0x01c8, B:17:0x004c, B:22:0x0074), top: B:102:0x000e, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:71:0x01d2 A[Catch: all -> 0x0023, TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:86:0x022d, B:38:0x00ed, B:40:0x00fe, B:42:0x0106, B:46:0x012d, B:50:0x0159, B:69:0x01cd, B:71:0x01d2, B:73:0x01d9, B:83:0x0203, B:53:0x015f, B:68:0x01ca, B:87:0x0235, B:88:0x0238, B:25:0x0095, B:28:0x00b6, B:31:0x00c3, B:33:0x00c7, B:36:0x00d4, B:55:0x0165, B:57:0x016d, B:61:0x0196, B:65:0x01c4, B:67:0x01c8, B:17:0x004c, B:22:0x0074), top: B:102:0x000e, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:73:0x01d9 A[Catch: all -> 0x0023, TRY_LEAVE, TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:86:0x022d, B:38:0x00ed, B:40:0x00fe, B:42:0x0106, B:46:0x012d, B:50:0x0159, B:69:0x01cd, B:71:0x01d2, B:73:0x01d9, B:83:0x0203, B:53:0x015f, B:68:0x01ca, B:87:0x0235, B:88:0x0238, B:25:0x0095, B:28:0x00b6, B:31:0x00c3, B:33:0x00c7, B:36:0x00d4, B:55:0x0165, B:57:0x016d, B:61:0x0196, B:65:0x01c4, B:67:0x01c8, B:17:0x004c, B:22:0x0074), top: B:102:0x000e, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:79:0x01f1 A[Catch: ClosedChannelException -> 0x0200, TRY_ENTER, TryCatch #3 {ClosedChannelException -> 0x0200, blocks: (B:76:0x01e9, B:79:0x01f1, B:80:0x01f7), top: B:105:0x01e9 }] */
        /* JADX WARN: Code duplicated, block: B:80:0x01f7 A[Catch: ClosedChannelException -> 0x0200, TRY_LEAVE, TryCatch #3 {ClosedChannelException -> 0x0200, blocks: (B:76:0x01e9, B:79:0x01f1, B:80:0x01f7), top: B:105:0x01e9 }] */
        /* JADX WARN: Code duplicated, block: B:83:0x0203 A[Catch: all -> 0x0023, TRY_ENTER, TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:86:0x022d, B:38:0x00ed, B:40:0x00fe, B:42:0x0106, B:46:0x012d, B:50:0x0159, B:69:0x01cd, B:71:0x01d2, B:73:0x01d9, B:83:0x0203, B:53:0x015f, B:68:0x01ca, B:87:0x0235, B:88:0x0238, B:25:0x0095, B:28:0x00b6, B:31:0x00c3, B:33:0x00c7, B:36:0x00d4, B:55:0x0165, B:57:0x016d, B:61:0x0196, B:65:0x01c4, B:67:0x01c8, B:17:0x004c, B:22:0x0074), top: B:102:0x000e, inners: #1 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x015b -> B:40:0x00fe). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x01c6 -> B:55:0x0165). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x022a -> B:86:0x022d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p000.AbstractC2620on
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 606
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.CIOReaderKt.C19931.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.network.sockets.CIOReaderKt$readFrom$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.network.sockets.CIOReaderKt", m6770f = "CIOReader.kt", m6771l = {133}, m6772m = "readFrom")
    public static final class C19941 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C19941(Continuation<? super C19941> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CIOReaderKt.readFrom(null, null, this);
        }
    }

    public static final WriterJob attachForReadingDirectImpl(qa0 qa0Var, ByteChannel byteChannel, ReadableByteChannel readableByteChannel, Selectable selectable, SelectorManager selectorManager, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions) {
        qa0Var.getClass();
        byteChannel.getClass();
        readableByteChannel.getClass();
        selectable.getClass();
        selectorManager.getClass();
        kj0 kj0Var = in0.f7320a;
        return ByteWriteChannelOperationsKt.writer(qa0Var, cj0.f2297b.plus(new la0("cio-from-nio-reader")), byteChannel, new C19921(selectable, tCPClientSocketOptions, byteChannel, readableByteChannel, selectorManager, null));
    }

    public static /* synthetic */ WriterJob attachForReadingDirectImpl$default(qa0 qa0Var, ByteChannel byteChannel, ReadableByteChannel readableByteChannel, Selectable selectable, SelectorManager selectorManager, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, int i, Object obj) {
        if ((i & 16) != 0) {
            tCPClientSocketOptions = null;
        }
        return attachForReadingDirectImpl(qa0Var, byteChannel, readableByteChannel, selectable, selectorManager, tCPClientSocketOptions);
    }

    public static final WriterJob attachForReadingImpl(qa0 qa0Var, ByteChannel byteChannel, ReadableByteChannel readableByteChannel, Selectable selectable, SelectorManager selectorManager, ObjectPool<ByteBuffer> objectPool, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions) {
        qa0Var.getClass();
        byteChannel.getClass();
        readableByteChannel.getClass();
        selectable.getClass();
        selectorManager.getClass();
        objectPool.getClass();
        ByteBuffer byteBufferBorrow = objectPool.borrow();
        kj0 kj0Var = in0.f7320a;
        return ByteWriteChannelOperationsKt.writer(qa0Var, cj0.f2297b.plus(new la0("cio-from-nio-reader")), byteChannel, new C19931(tCPClientSocketOptions, byteChannel, selectable, byteBufferBorrow, objectPool, readableByteChannel, selectorManager, null));
    }

    public static /* synthetic */ WriterJob attachForReadingImpl$default(qa0 qa0Var, ByteChannel byteChannel, ReadableByteChannel readableByteChannel, Selectable selectable, SelectorManager selectorManager, ObjectPool objectPool, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, int i, Object obj) {
        if ((i & 32) != 0) {
            tCPClientSocketOptions = null;
        }
        return attachForReadingImpl(qa0Var, byteChannel, readableByteChannel, selectable, selectorManager, objectPool, tCPClientSocketOptions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object readFrom(ByteWriteChannel byteWriteChannel, ReadableByteChannel readableByteChannel, Continuation<? super Integer> continuation) {
        C19941 c19941;
        zl3 zl3Var;
        if (continuation instanceof C19941) {
            c19941 = (C19941) continuation;
            int i = c19941.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c19941.label = i - Integer.MIN_VALUE;
            } else {
                c19941 = new C19941(continuation);
            }
        } else {
            c19941 = new C19941(continuation);
        }
        C19941 c19942 = c19941;
        Object obj = c19942.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c19942.label;
        int i3 = 1;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            zl3 zl3Var2 = new zl3();
            C2884us c2884us = new C2884us(zl3Var2, readableByteChannel, i3);
            c19942.L$0 = zl3Var2;
            c19942.label = 1;
            if (ByteWriteChannelOperations_jvmKt.write$default(byteWriteChannel, 0, c2884us, c19942, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            zl3Var = zl3Var2;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zl3Var = (zl3) c19942.L$0;
            AbstractC2425a.m6890b(obj);
        }
        return new Integer(zl3Var.f20617a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit readFrom$lambda$0(zl3 zl3Var, ReadableByteChannel readableByteChannel, ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        zl3Var.f20617a = readableByteChannel.read(byteBuffer);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object selectForRead(Selectable selectable, SelectorManager selectorManager, Continuation<? super Unit> continuation) {
        SelectInterest selectInterest = SelectInterest.READ;
        selectable.interestOp(selectInterest, true);
        Object objSelect = selectorManager.select(selectable, selectInterest, continuation);
        return objSelect == vz1.getCOROUTINE_SUSPENDED() ? objSelect : Unit.INSTANCE;
    }
}
