package io.ktor.network.sockets;

import androidx.media3.container.MdtaMetadataEntry;
import io.ktor.network.selector.Selectable;
import io.ktor.network.selector.SelectorManager;
import io.ktor.network.util.Timeout;
import io.ktor.utils.p007io.ByteChannel;
import io.ktor.utils.p007io.ByteReadChannelOperationsKt;
import io.ktor.utils.p007io.ReaderJob;
import io.ktor.utils.p007io.ReaderScope;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.ba1;
import p000.cj0;
import p000.in0;
import p000.kh0;
import p000.kj0;
import p000.la0;
import p000.pa4;
import p000.qa0;
import p000.zl3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CIOWriterKt {

    /* JADX INFO: renamed from: io.ktor.network.sockets.CIOWriterKt$attachForWritingDirectImpl$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.network.sockets.CIOWriterKt$attachForWritingDirectImpl$1", m6770f = "CIOWriter.kt", m6771l = {33, MdtaMetadataEntry.TYPE_INDICATOR_8_BIT_UNSIGNED_INT, 79, 50}, m6772m = "invokeSuspend")
    public static final class C19951 extends pa4 implements ba1 {
        final /* synthetic */ ByteChannel $channel;
        final /* synthetic */ WritableByteChannel $nioChannel;
        final /* synthetic */ Selectable $selectable;
        final /* synthetic */ SelectorManager $selector;
        final /* synthetic */ SocketOptions.TCPClientSocketOptions $socketOptions;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19951(Selectable selectable, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, ByteChannel byteChannel, SelectorManager selectorManager, WritableByteChannel writableByteChannel, Continuation<? super C19951> continuation) {
            super(2, continuation);
            this.$selectable = selectable;
            this.$socketOptions = tCPClientSocketOptions;
            this.$channel = byteChannel;
            this.$selector = selectorManager;
            this.$nioChannel = writableByteChannel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(Timeout timeout, zl3 zl3Var, WritableByteChannel writableByteChannel, ByteBuffer byteBuffer) {
            while (byteBuffer.hasRemaining()) {
                if (timeout == null) {
                    do {
                        zl3Var.f20617a = writableByteChannel.write(byteBuffer);
                        if (!byteBuffer.hasRemaining()) {
                            break;
                        }
                    } while (zl3Var.f20617a > 0);
                } else {
                    timeout.start();
                    do {
                        try {
                            zl3Var.f20617a = writableByteChannel.write(byteBuffer);
                            if (!byteBuffer.hasRemaining()) {
                                break;
                            }
                        } catch (Throwable th) {
                            timeout.stop();
                            throw th;
                        }
                    } while (zl3Var.f20617a > 0);
                    Unit unit = Unit.INSTANCE;
                    timeout.stop();
                }
            }
            return Unit.INSTANCE;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C19951 c19951 = new C19951(this.$selectable, this.$socketOptions, this.$channel, this.$selector, this.$nioChannel, continuation);
            c19951.L$0 = obj;
            return c19951;
        }

        @Override // p000.ba1
        public final Object invoke(ReaderScope readerScope, Continuation<? super Unit> continuation) {
            return ((C19951) create(readerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00b3 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:10:0x001c, B:34:0x00ab, B:36:0x00b3, B:38:0x00bb, B:41:0x00ce, B:45:0x00f2, B:47:0x00fa, B:48:0x0103, B:50:0x0107, B:53:0x0123, B:54:0x014a, B:56:0x014d, B:17:0x003a, B:19:0x0047, B:22:0x0063, B:26:0x0081, B:28:0x0085, B:31:0x0092), top: B:76:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:38:0x00bb A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:10:0x001c, B:34:0x00ab, B:36:0x00b3, B:38:0x00bb, B:41:0x00ce, B:45:0x00f2, B:47:0x00fa, B:48:0x0103, B:50:0x0107, B:53:0x0123, B:54:0x014a, B:56:0x014d, B:17:0x003a, B:19:0x0047, B:22:0x0063, B:26:0x0081, B:28:0x0085, B:31:0x0092), top: B:76:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:43:0x00ee A[EDGE_INSN: B:43:0x00ee->B:52:0x0122 BREAK  A[LOOP:0: B:34:0x00ab->B:87:?]] */
        /* JADX WARN: Code duplicated, block: B:44:0x00ef  */
        /* JADX WARN: Code duplicated, block: B:47:0x00fa A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:10:0x001c, B:34:0x00ab, B:36:0x00b3, B:38:0x00bb, B:41:0x00ce, B:45:0x00f2, B:47:0x00fa, B:48:0x0103, B:50:0x0107, B:53:0x0123, B:54:0x014a, B:56:0x014d, B:17:0x003a, B:19:0x0047, B:22:0x0063, B:26:0x0081, B:28:0x0085, B:31:0x0092), top: B:76:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:50:0x0107 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:10:0x001c, B:34:0x00ab, B:36:0x00b3, B:38:0x00bb, B:41:0x00ce, B:45:0x00f2, B:47:0x00fa, B:48:0x0103, B:50:0x0107, B:53:0x0123, B:54:0x014a, B:56:0x014d, B:17:0x003a, B:19:0x0047, B:22:0x0063, B:26:0x0081, B:28:0x0085, B:31:0x0092), top: B:76:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:56:0x014d A[Catch: all -> 0x0021, TRY_LEAVE, TryCatch #0 {all -> 0x0021, blocks: (B:10:0x001c, B:34:0x00ab, B:36:0x00b3, B:38:0x00bb, B:41:0x00ce, B:45:0x00f2, B:47:0x00fa, B:48:0x0103, B:50:0x0107, B:53:0x0123, B:54:0x014a, B:56:0x014d, B:17:0x003a, B:19:0x0047, B:22:0x0063, B:26:0x0081, B:28:0x0085, B:31:0x0092), top: B:76:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:62:0x0165 A[Catch: ClosedChannelException -> 0x0174, TRY_ENTER, TryCatch #2 {ClosedChannelException -> 0x0174, blocks: (B:59:0x015d, B:62:0x0165, B:63:0x016b), top: B:81:0x015d }] */
        /* JADX WARN: Code duplicated, block: B:63:0x016b A[Catch: ClosedChannelException -> 0x0174, TRY_LEAVE, TryCatch #2 {ClosedChannelException -> 0x0174, blocks: (B:59:0x015d, B:62:0x0165, B:63:0x016b), top: B:81:0x015d }] */
        /* JADX WARN: Code duplicated, block: B:81:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:83:0x014b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:84:0x00ce A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:86:? A[PHI: r11
  PHI (r11v3 io.ktor.network.util.Timeout) = (r11v0 io.ktor.network.util.Timeout), (r11v0 io.ktor.network.util.Timeout), (r11v5 io.ktor.network.util.Timeout) binds: [B:49:0x0105, B:51:0x0120, B:33:0x00aa] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0105 -> B:34:0x00ab). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0120 -> B:34:0x00ab). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p000.AbstractC2620on
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 412
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.CIOWriterKt.C19951.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final ReaderJob attachForWritingDirectImpl(qa0 qa0Var, ByteChannel byteChannel, WritableByteChannel writableByteChannel, Selectable selectable, SelectorManager selectorManager, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions) {
        qa0Var.getClass();
        byteChannel.getClass();
        writableByteChannel.getClass();
        selectable.getClass();
        selectorManager.getClass();
        kj0 kj0Var = in0.f7320a;
        return ByteReadChannelOperationsKt.reader(qa0Var, cj0.f2297b.plus(new la0("cio-to-nio-writer")), byteChannel, new C19951(selectable, tCPClientSocketOptions, byteChannel, selectorManager, writableByteChannel, null));
    }

    public static /* synthetic */ ReaderJob attachForWritingDirectImpl$default(qa0 qa0Var, ByteChannel byteChannel, WritableByteChannel writableByteChannel, Selectable selectable, SelectorManager selectorManager, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, int i, Object obj) {
        if ((i & 16) != 0) {
            tCPClientSocketOptions = null;
        }
        return attachForWritingDirectImpl(qa0Var, byteChannel, writableByteChannel, selectable, selectorManager, tCPClientSocketOptions);
    }
}
