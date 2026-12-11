package p000;

import android.content.ContentValues;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class cz2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3335a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f3336b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ yy2 f3337c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz2(int i, String str, yy2 yy2Var, Continuation<? super cz2> continuation) {
        super(2, continuation);
        this.f3335a = i;
        this.f3336b = str;
        this.f3337c = yy2Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new cz2(this.f3335a, this.f3336b, this.f3337c, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((cz2) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        ContentValues contentValues = new ContentValues();
        contentValues.put("android_notification_id", new Integer(this.f3335a));
        contentValues.put("group_id", this.f3336b);
        contentValues.put("is_summary", new Integer(1));
        ((ch0) this.f3337c.f20151c).m1955a().m2852z(contentValues);
        return Unit.INSTANCE;
    }
}
