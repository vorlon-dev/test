package io.ktor.util.cio;

import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteReadChannelOperationsKt;
import io.ktor.utils.p007io.ByteReadChannelOperations_jvmKt;
import io.ktor.utils.p007io.ByteWriteChannel;
import io.ktor.utils.p007io.ByteWriteChannelOperationsKt;
import io.ktor.utils.p007io.ReaderScope;
import io.ktor.utils.p007io.WriterJob;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.AbstractC3062yw;
import p000.C0522cg;
import p000.C2465le;
import p000.ba1;
import p000.bb4;
import p000.cj0;
import p000.fa0;
import p000.hy0;
import p000.in0;
import p000.kh0;
import p000.kj0;
import p000.la0;
import p000.nd1;
import p000.pa4;
import p000.qa0;
import p000.u30;
import p000.vz1;
import p000.w52;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class FileChannelsKt {

    /* JADX INFO: renamed from: io.ktor.util.cio.FileChannelsKt$writeChannel$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.util.cio.FileChannelsKt$writeChannel$1", m6770f = "FileChannels.kt", m6771l = {106}, m6772m = "invokeSuspend")
    public static final class C20341 extends pa4 implements ba1 {
        final /* synthetic */ File $this_writeChannel;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20341(File file, Continuation<? super C20341> continuation) {
            super(2, continuation);
            this.$this_writeChannel = file;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C20341 c20341 = new C20341(this.$this_writeChannel, continuation);
            c20341.L$0 = obj;
            return c20341;
        }

        @Override // p000.ba1
        public final Object invoke(ReaderScope readerScope, Continuation<? super Unit> continuation) {
            return ((C20341) create(readerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            Closeable closeable;
            RandomAccessFile randomAccessFile;
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                ReaderScope readerScope = (ReaderScope) this.L$0;
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(this.$this_writeChannel, "rw");
                try {
                    ByteReadChannel channel = readerScope.getChannel();
                    FileChannel channel2 = randomAccessFile2.getChannel();
                    channel2.getClass();
                    this.L$0 = randomAccessFile2;
                    this.L$1 = randomAccessFile2;
                    this.label = 1;
                    obj = ByteReadChannelOperations_jvmKt.copyTo$default(channel, channel2, 0L, this, 2, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    closeable = randomAccessFile2;
                    randomAccessFile = closeable;
                } catch (Throwable th2) {
                    th = th2;
                    closeable = randomAccessFile2;
                    throw th;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                RandomAccessFile randomAccessFile3 = (RandomAccessFile) this.L$1;
                closeable = (Closeable) this.L$0;
                try {
                    AbstractC2425a.m6890b(obj);
                    randomAccessFile = randomAccessFile3;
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
            randomAccessFile.setLength(((Number) obj).longValue());
            Unit unit = Unit.INSTANCE;
            AbstractC3062yw.m11776e(closeable, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.ktor.util.cio.FileChannelsKt$writeToScope$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.util.cio.FileChannelsKt", m6770f = "FileChannels.kt", m6771l = {144, 180}, m6772m = "writeToScope")
    public static final class C20351 extends z80 {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C20351(Continuation<? super C20351> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileChannelsKt.writeToScope(null, null, 0L, 0L, this);
        }
    }

    public static final ByteReadChannel readChannel(File file, long j, long j2, fa0 fa0Var) {
        file.getClass();
        fa0Var.getClass();
        long length = file.length();
        bb4 bb4Var = new bb4(new hy0(file, 0));
        WriterJob writerJobWriter = ByteWriteChannelOperationsKt.writer((qa0) u30.m10266a(fa0Var), new la0("file-reader").plus(fa0Var), false, (ba1) new FileChannelsKt$readChannel$writer$1(j, j2, length, bb4Var, null));
        ByteWriteChannelOperationsKt.invokeOnCompletion(writerJobWriter, new C2465le(bb4Var, 3));
        return writerJobWriter.getChannel();
    }

    public static ByteReadChannel readChannel$default(File file, long j, long j2, fa0 fa0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = -1;
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            kj0 kj0Var = in0.f7320a;
            fa0Var = cj0.f2297b;
        }
        return readChannel(file, j3, j4, fa0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RandomAccessFile readChannel$lambda$0(File file) {
        return new RandomAccessFile(file, "r");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RandomAccessFile readChannel$lambda$1(w52 w52Var) {
        return (RandomAccessFile) w52Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit readChannel$lambda$2(w52 w52Var) throws IOException {
        readChannel$lambda$1(w52Var).close();
        return Unit.INSTANCE;
    }

    public static final ByteWriteChannel writeChannel(File file, fa0 fa0Var) {
        file.getClass();
        fa0Var.getClass();
        return ByteReadChannelOperationsKt.reader((qa0) nd1.f11104a, new la0("file-writer").plus(fa0Var), true, (ba1) new C20341(file, null)).getChannel();
    }

    public static ByteWriteChannel writeChannel$default(File file, fa0 fa0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            kj0 kj0Var = in0.f7320a;
            fa0Var = cj0.f2297b;
        }
        return writeChannel(file, fa0Var);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0123  */
    /* JADX WARN: Code duplicated, block: B:53:0x0158  */
    /* JADX WARN: Code duplicated, block: B:54:0x016d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0173  */
    /* JADX WARN: Code duplicated, block: B:58:0x0180  */
    /* JADX WARN: Code duplicated, block: B:60:0x0185  */
    /* JADX WARN: Code duplicated, block: B:63:0x018e  */
    /* JADX WARN: Code duplicated, block: B:66:0x019d  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:78:0x01de  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00f5 -> B:43:0x00f9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x01de -> B:79:0x01df). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object writeToScope(java.nio.channels.SeekableByteChannel r20, io.ktor.utils.p007io.WriterScope r21, long r22, long r24, kotlin.coroutines.Continuation<? super kotlin.Unit> r26) {
        /*
            Method dump skipped, instruction units count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.cio.FileChannelsKt.writeToScope(java.nio.channels.SeekableByteChannel, io.ktor.utils.io.WriterScope, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
