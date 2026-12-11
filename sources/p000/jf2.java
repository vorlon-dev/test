package p000;

import io.flutter.plugin.common.MethodChannel;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jf2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8392a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MethodChannel.Result f8393b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List f8394c;

    public /* synthetic */ jf2(MethodChannel.Result result, List list, int i) {
        this.f8392a = i;
        this.f8393b = result;
        this.f8394c = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8392a) {
            case 0:
                this.f8393b.success(this.f8394c);
                break;
            default:
                this.f8393b.success(this.f8394c);
                break;
        }
    }
}
