package p000;

import io.ktor.client.plugins.observer.DelegatedCall;
import io.ktor.client.plugins.observer.DelegatedResponse;
import io.ktor.utils.p007io.ByteReadChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class il0 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7290a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ByteReadChannel f7291b;

    public /* synthetic */ il0(ByteReadChannel byteReadChannel, int i) {
        this.f7290a = i;
        this.f7291b = byteReadChannel;
    }

    @Override // p000.l91
    public final Object invoke() {
        int i = this.f7290a;
        ByteReadChannel byteReadChannel = this.f7291b;
        switch (i) {
            case 0:
                return DelegatedCall._init_$lambda$0(byteReadChannel);
            default:
                return DelegatedResponse._init_$lambda$0(byteReadChannel);
        }
    }
}
