package p000;

import io.flutter.plugins.videoplayer.VideoPlayerInstanceApi;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lr4 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10150a;

    public /* synthetic */ lr4(int i) {
        this.f10150a = i;
    }

    @Override // p000.l91
    public final Object invoke() {
        switch (this.f10150a) {
            case 0:
                return VideoPlayerInstanceApi.Companion.codec_delegate$lambda$0();
            case 1:
                return new yt4();
            case 2:
                return new C0020ae(BuiltinSerializersKt.m6900b(bz4.INSTANCE), 0);
            case 3:
                return new C0020ae(BuiltinSerializersKt.m6900b(dz4.INSTANCE), 0);
            case 4:
                return new C0020ae(qz4.INSTANCE, 0);
            case 5:
                return new C0020ae(ae4.INSTANCE, 0);
            default:
                return new C0020ae(k05.INSTANCE, 0);
        }
    }
}
