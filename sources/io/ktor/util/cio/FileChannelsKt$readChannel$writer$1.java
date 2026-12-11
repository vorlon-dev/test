package io.ktor.util.cio;

import io.ktor.utils.p007io.WriterScope;
import java.io.Closeable;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.AbstractC3062yw;
import p000.C0522cg;
import p000.ba0;
import p000.ba1;
import p000.kh0;
import p000.n32;
import p000.pa4;
import p000.vz1;
import p000.w52;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.util.cio.FileChannelsKt$readChannel$writer$1", m6770f = "FileChannels.kt", m6771l = {42}, m6772m = "invokeSuspend")
public final class FileChannelsKt$readChannel$writer$1 extends pa4 implements ba1 {
    final /* synthetic */ long $endInclusive;
    final /* synthetic */ long $fileLength;
    final /* synthetic */ w52 $randomAccessFile$delegate;
    final /* synthetic */ long $start;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileChannelsKt$readChannel$writer$1(long j, long j2, long j3, w52 w52Var, Continuation<? super FileChannelsKt$readChannel$writer$1> continuation) {
        super(2, continuation);
        this.$start = j;
        this.$endInclusive = j2;
        this.$fileLength = j3;
        this.$randomAccessFile$delegate = w52Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FileChannelsKt$readChannel$writer$1 fileChannelsKt$readChannel$writer$1 = new FileChannelsKt$readChannel$writer$1(this.$start, this.$endInclusive, this.$fileLength, this.$randomAccessFile$delegate, continuation);
        fileChannelsKt$readChannel$writer$1.L$0 = obj;
        return fileChannelsKt$readChannel$writer$1;
    }

    @Override // p000.ba1
    public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
        return ((FileChannelsKt$readChannel$writer$1) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            RandomAccessFile channel$lambda$1 = FileChannelsKt.readChannel$lambda$1(this.$randomAccessFile$delegate);
            long j4 = this.$start;
            long j5 = this.$endInclusive;
            try {
                FileChannel channel = channel$lambda$1.getChannel();
                channel.getClass();
                this.L$0 = channel$lambda$1;
                this.label = 1;
                if (FileChannelsKt.writeToScope(channel, writerScope, j4, j5, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                closeable = channel$lambda$1;
            } catch (Throwable th2) {
                th = th2;
                closeable = channel$lambda$1;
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
