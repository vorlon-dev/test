package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: mw */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2540mw extends AbstractC2675pw {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f10841e = AtomicIntegerFieldUpdater.newUpdater(C2540mw.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;

    /* JADX INFO: renamed from: d */
    public final C2972ws f10842d;

    public C2540mw(C2972ws c2972ws, fa0 fa0Var, int i, EnumC2805ss enumC2805ss) {
        super(fa0Var, i, enumC2805ss);
        this.f10842d = c2972ws;
    }

    @Override // p000.AbstractC2675pw
    /* JADX INFO: renamed from: c */
    public final String mo7586c() {
        return "channel=" + this.f10842d;
    }

    @Override // p000.AbstractC2675pw, p000.x21
    public final Object collect(y21 y21Var, Continuation continuation) throws Throwable {
        if (this.f13721b != -3) {
            Object objCollect = super.collect(y21Var, continuation);
            return objCollect == vz1.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
        if (f10841e.getAndSet(this, 1) != 1) {
            Object objM4780k = i15.m4780k(y21Var, this.f10842d, true, continuation);
            return objM4780k == vz1.getCOROUTINE_SUSPENDED() ? objM4780k : Unit.INSTANCE;
        }
        C0522cg.m1953m("ReceiveChannel.consumeAsFlow can be collected just once");
        return null;
    }

    @Override // p000.AbstractC2675pw
    /* JADX INFO: renamed from: d */
    public final Object mo3948d(pg3 pg3Var, Continuation continuation) throws Throwable {
        Object objM4780k = i15.m4780k(new pw3(pg3Var), this.f10842d, true, continuation);
        return objM4780k == vz1.getCOROUTINE_SUSPENDED() ? objM4780k : Unit.INSTANCE;
    }

    @Override // p000.AbstractC2675pw
    /* JADX INFO: renamed from: e */
    public final AbstractC2675pw mo3949e(fa0 fa0Var, int i, EnumC2805ss enumC2805ss) {
        return new C2540mw(this.f10842d, fa0Var, i, enumC2805ss);
    }

    @Override // p000.AbstractC2675pw
    /* JADX INFO: renamed from: f */
    public final pl3 mo7587f(qa0 qa0Var) {
        if (f10841e.getAndSet(this, 1) != 1) {
            return this.f13721b == -3 ? this.f10842d : super.mo7587f(qa0Var);
        }
        C0522cg.m1953m("ReceiveChannel.consumeAsFlow can be collected just once");
        return null;
    }
}
