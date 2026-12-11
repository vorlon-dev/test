package io.ktor.utils.p007io;

import kotlin.Unit;
import p000.C2885ut;
import p000.f12;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ByteChannelUtilsKt {
    public static final void attachJob(ByteChannel byteChannel, f12 f12Var) {
        byteChannel.getClass();
        f12Var.getClass();
        f12Var.invokeOnCompletion(new C2885ut(byteChannel, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit attachJob$lambda$0(ByteChannel byteChannel, Throwable th) {
        if (th != null) {
            byteChannel.cancel(th);
        }
        return Unit.INSTANCE;
    }

    public static final void attachJob(ByteChannel byteChannel, ChannelJob channelJob) {
        byteChannel.getClass();
        channelJob.getClass();
        attachJob(byteChannel, channelJob.getJob());
    }
}
