package p000;

import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class if2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7173a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MethodChannel.Result f7174b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f7175c;

    public /* synthetic */ if2(MethodChannel.Result result, String str, int i) {
        this.f7173a = i;
        this.f7174b = result;
        this.f7175c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7173a) {
            case 0:
                this.f7174b.success(this.f7175c);
                break;
            default:
                this.f7174b.success(this.f7175c);
                break;
        }
    }
}
