package io.ktor.util.cio;

import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteWriteChannelOperationsKt;
import io.ktor.utils.p007io.WriterScope;
import java.io.Closeable;
import java.nio.channels.SeekableByteChannel;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.AbstractC3062yw;
import p000.C0522cg;
import p000.ba0;
import p000.ba1;
import p000.cj0;
import p000.fa0;
import p000.in0;
import p000.kh0;
import p000.kj0;
import p000.la0;
import p000.n32;
import p000.pa4;
import p000.qa0;
import p000.u30;
import p000.vz1;
import p008j$.nio.file.Files;
import p008j$.nio.file.OpenOption;
import p008j$.nio.file.Path;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class FileChannelsAtNioPathKt {

    /* JADX INFO: renamed from: io.ktor.util.cio.FileChannelsAtNioPathKt$readChannel$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.util.cio.FileChannelsAtNioPathKt$readChannel$1", m6770f = "FileChannelsAtNioPath.kt", m6771l = {36}, m6772m = "invokeSuspend")
    public static final class C20331 extends pa4 implements ba1 {
        final /* synthetic */ long $endInclusive;
        final /* synthetic */ long $fileLength;
        final /* synthetic */ long $start;
        final /* synthetic */ Path $this_readChannel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20331(long j, long j2, long j3, Path path, Continuation<? super C20331> continuation) {
            super(2, continuation);
            this.$start = j;
            this.$endInclusive = j2;
            this.$fileLength = j3;
            this.$this_readChannel = path;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C20331 c20331 = new C20331(this.$start, this.$endInclusive, this.$fileLength, this.$this_readChannel, continuation);
            c20331.L$0 = obj;
            return c20331;
        }

        @Override // p000.ba1
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((C20331) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            Closeable closeable;
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                WriterScope writerScope = (WriterScope) this.L$0;
                long j = this.$start;
                if (!(j >= 0)) {
                    C0522cg.m1951k(ba0.m1372k(j, "start position shouldn't be negative but it is "));
                    return null;
                }
                long j2 = this.$endInclusive;
                long j3 = this.$fileLength;
                if (!(j2 <= j3 - 1)) {
                    StringBuilder sbM7640p = n32.m7640p(j3, "endInclusive points to the position out of the file: file size = ", ", endInclusive = ");
                    sbM7640p.append(j2);
                    throw new IllegalArgumentException(sbM7640p.toString().toString());
                }
                SeekableByteChannel seekableByteChannelNewByteChannel = Files.newByteChannel(this.$this_readChannel, new OpenOption[0]);
                long j4 = this.$start;
                long j5 = this.$endInclusive;
                try {
                    seekableByteChannelNewByteChannel.getClass();
                    this.L$0 = seekableByteChannelNewByteChannel;
                    this.label = 1;
                    if (FileChannelsKt.writeToScope(seekableByteChannelNewByteChannel, writerScope, j4, j5, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    closeable = seekableByteChannelNewByteChannel;
                } catch (Throwable th2) {
                    th = th2;
                    closeable = seekableByteChannelNewByteChannel;
                    throw th;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                closeable = (Closeable) this.L$0;
                try {
                    AbstractC2425a.m6890b(obj);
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
            Unit unit = Unit.INSTANCE;
            AbstractC3062yw.m11776e(closeable, null);
            return Unit.INSTANCE;
        }
    }

    public static final ByteReadChannel readChannel(Path path, long j, long j2, fa0 fa0Var) {
        path.getClass();
        fa0Var.getClass();
        return ByteWriteChannelOperationsKt.writer((qa0) u30.m10266a(fa0Var), new la0("file-reader").plus(fa0Var), false, (ba1) new C20331(j, j2, Files.size(path), path, null)).getChannel();
    }

    public static ByteReadChannel readChannel$default(Path path, long j, long j2, fa0 fa0Var, int i, Object obj) {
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
        return readChannel(path, j3, j4, fa0Var);
    }
}
