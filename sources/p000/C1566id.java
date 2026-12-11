package p000;

import android.app.Activity;
import kotlin.Unit;

/* JADX INFO: renamed from: id */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1566id extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Activity f7137a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1566id(Activity activity) {
        super(1);
        this.f7137a = activity;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        zj1 zj1Var = (zj1) obj;
        zj1Var.getClass();
        zj1Var.onActivityStopped(this.f7137a);
        return Unit.INSTANCE;
    }
}
