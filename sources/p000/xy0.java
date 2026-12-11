package p000;

import io.flutter.plugin.common.EventChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xy0 implements EventChannel.StreamHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ uy0 f19276a;

    public xy0(uy0 uy0Var) {
        this.f19276a = uy0Var;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onCancel(Object obj) {
        this.f19276a.f17354v = null;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onListen(Object obj, EventChannel.EventSink eventSink) {
        this.f19276a.f17354v = eventSink;
    }
}
