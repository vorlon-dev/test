package p000;

import io.ktor.utils.p007io.ByteChannel;
import io.ktor.utils.p007io.ByteChannelUtilsKt;
import io.ktor.utils.p007io.ByteReadChannelOperationsKt;
import io.ktor.utils.p007io.ByteWriteChannelOperationsKt;

/* JADX INFO: renamed from: ut */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2885ut implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17163a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ByteChannel f17164b;

    public /* synthetic */ C2885ut(ByteChannel byteChannel, int i) {
        this.f17163a = i;
        this.f17164b = byteChannel;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        int i = this.f17163a;
        ByteChannel byteChannel = this.f17164b;
        Throwable th = (Throwable) obj;
        switch (i) {
            case 0:
                return ByteChannelUtilsKt.attachJob$lambda$0(byteChannel, th);
            case 1:
                return ByteReadChannelOperationsKt.reader$lambda$6$lambda$5(byteChannel, th);
            default:
                return ByteWriteChannelOperationsKt.writer$lambda$2$lambda$1(byteChannel, th);
        }
    }
}
