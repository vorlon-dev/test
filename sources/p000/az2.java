package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class az2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1229a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ yy2 f1230b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f1231c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az2(int i, yy2 yy2Var, int i2, Continuation<? super az2> continuation) {
        super(2, continuation);
        this.f1229a = i;
        this.f1230b = yy2Var;
        this.f1231c = i2;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new az2(this.f1229a, this.f1230b, this.f1231c, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((az2) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        int i = this.f1231c;
        yy2 yy2Var = this.f1230b;
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        int i2 = this.f1229a;
        String strValueOf = String.valueOf(i2);
        try {
            AbstractC2606oe.m8066U(((ch0) yy2Var.f20151c).m1955a(), "notification", new String[]{"android_notification_id"}, ((wy2) yy2Var.f20150b).m11138a().toString(), null, "_id", strValueOf + i, new zy2(i2, i, yy2Var), 56);
        } catch (Throwable th) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.WARN, "Error clearing oldest notifications over limit! ", th);
        }
        return Unit.INSTANCE;
    }
}
