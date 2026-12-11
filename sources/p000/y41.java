package p000;

import io.flutter.embedding.android.FlutterView;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y41 implements n70 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19374a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19375b;

    public /* synthetic */ y41(Object obj, int i) {
        this.f19374a = i;
        this.f19375b = obj;
    }

    @Override // p000.n70
    public final void accept(Object obj) {
        int i = this.f19374a;
        Object obj2 = this.f19375b;
        switch (i) {
            case 0:
                ((FlutterView) obj2).setWindowInfoListenerDisplayFeatures((lw4) obj);
                break;
            default:
                ((AbstractC2580nw) ((pg3) obj2)).mo12216trySendJP2dKIU((lw4) obj);
                break;
        }
    }
}
