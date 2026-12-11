package p000;

import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pl2 implements p63 {

    /* JADX INFO: renamed from: a */
    public final MethodChannel.Result f13521a;

    public pl2(MethodChannel.Result result) {
        this.f13521a = result;
    }

    @Override // p000.p63
    /* JADX INFO: renamed from: a */
    public final void mo6461a(Object obj, String str) {
        this.f13521a.error("sqlite_error", str, obj);
    }

    @Override // p000.p63
    public final void success(Object obj) {
        this.f13521a.success(obj);
    }
}
