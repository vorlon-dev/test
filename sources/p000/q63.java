package p000;

import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class q63 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ r63 f13898a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q63(r63 r63Var) {
        super(0);
        this.f13898a = r63Var;
    }

    @Override // p000.l91
    public final Object invoke() throws Exception {
        r63 r63Var = this.f13898a;
        if (((ViewTreeObserverOnGlobalLayoutListenerC1093a) r63Var.f14612a).m2608e()) {
            ((z53) r63Var.f14614c).m11889g();
        }
        return Unit.INSTANCE;
    }
}
