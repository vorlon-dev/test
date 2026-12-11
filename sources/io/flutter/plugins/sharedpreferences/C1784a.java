package io.flutter.plugins.sharedpreferences;

import p000.l91;

/* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1784a implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7380a;

    public /* synthetic */ C1784a(int i) {
        this.f7380a = i;
    }

    @Override // p000.l91
    public final Object invoke() {
        switch (this.f7380a) {
            case 0:
                return MessagesAsyncPigeonEngineKeys.getEngineIdMethod_delegate$lambda$0();
            default:
                return MessagesPigeonEngineKeys.getEngineIdMethod_delegate$lambda$0();
        }
    }
}
