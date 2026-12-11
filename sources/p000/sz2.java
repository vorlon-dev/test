package p000;

import java.io.IOException;
import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sz2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f15771a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ yy2 f15772b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List f15773c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sz2(String str, yy2 yy2Var, List<on1> list, Continuation<? super sz2> continuation) {
        super(2, continuation);
        this.f15771a = str;
        this.f15772b = yy2Var;
        this.f15773c = list;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new sz2(this.f15771a, this.f15772b, this.f15773c, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((sz2) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws IOException {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        String str = this.f15771a;
        d13 d13VarM1955a = ((ch0) this.f15772b.f20151c).m1955a();
        yy2.Companion.getClass();
        AbstractC2606oe.m8066U(d13VarM1955a, "notification", yy2.f20148f, "group_id = ? AND dismissed = 0 AND opened = 0 AND is_summary = 0", new String[]{str}, "_id DESC", null, new rz2(this.f15773c, str), 176);
        return Unit.INSTANCE;
    }
}
