package p000;

import android.content.ContentValues;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xv1 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ rv1 f19212a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ContentValues f19213b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ at1 f19214c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xv1(rv1 rv1Var, ContentValues contentValues, at1 at1Var, Continuation<? super xv1> continuation) {
        super(2, continuation);
        this.f19212a = rv1Var;
        this.f19213b = contentValues;
        this.f19214c = at1Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new xv1(this.f19212a, this.f19213b, this.f19214c, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((xv1) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        rv1 rv1Var = this.f19212a;
        d13 d13VarM1955a = ((ch0) rv1Var.f15027a).m1955a();
        String[] strArr = {this.f19214c.f1080a};
        ContentValues contentValues = this.f19213b;
        if (d13VarM1955a.m2846S("in_app_message", contentValues, "message_id = ?", strArr) == 0) {
            ((ch0) rv1Var.f15027a).m1955a().m2851p("in_app_message", contentValues);
        }
        return Unit.INSTANCE;
    }
}
