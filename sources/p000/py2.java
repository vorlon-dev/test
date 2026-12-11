package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class py2 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ iy2 f13760a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py2(iy2 iy2Var) {
        super(0);
        this.f13760a = iy2Var;
    }

    @Override // p000.l91
    public final Object invoke() throws Exception {
        iy2 iy2Var = this.f13760a;
        iy2Var.f7627x = ((e60) iy2Var.f7623e.m10556a()).getForegroundFetchNotificationPermissionInterval();
        iy2Var.f7626w.m7827a();
        return Unit.INSTANCE;
    }
}
