package p000;

import java.io.IOException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pz2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yy2 f13778a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f13779b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ bm3 f13780c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz2(yy2 yy2Var, int i, bm3 bm3Var, Continuation<? super pz2> continuation) {
        super(2, continuation);
        this.f13778a = yy2Var;
        this.f13779b = i;
        this.f13780c = bm3Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new pz2(this.f13778a, this.f13779b, this.f13780c, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((pz2) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws IOException {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        AbstractC2606oe.m8066U(((ch0) this.f13778a.f20151c).m1955a(), "notification", new String[]{"group_id"}, "android_notification_id = " + this.f13779b, null, null, null, new oz2(this.f13780c), 248);
        return Unit.INSTANCE;
    }
}
