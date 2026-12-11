package p000;

import android.text.TextUtils;
import java.io.IOException;
import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vz2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yy2 f17995a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f17996b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List f17997c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz2(yy2 yy2Var, List<Integer> list, List<on1> list2, Continuation<? super vz2> continuation) {
        super(2, continuation);
        this.f17995a = yy2Var;
        this.f17996b = list;
        this.f17997c = list2;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new vz2(this.f17995a, this.f17996b, this.f17997c, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((vz2) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws IOException {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        yy2 yy2Var = this.f17995a;
        StringBuilder sbM11138a = ((wy2) yy2Var.f20150b).m11138a();
        List list = this.f17996b;
        if (list != null) {
            sbM11138a.append(" AND android_notification_id NOT IN (");
            sbM11138a.append(TextUtils.join(",", list));
            sbM11138a.append(")");
        }
        d13 d13VarM1955a = ((ch0) yy2Var.f20151c).m1955a();
        yy2.Companion.getClass();
        String[] strArr = yy2.f20148f;
        String string = sbM11138a.toString();
        gn1.f6036a.getClass();
        AbstractC2606oe.m8066U(d13VarM1955a, "notification", strArr, string, null, "_id DESC", String.valueOf(gn1.f6037b), new uz2(this.f17997c), 56);
        return Unit.INSTANCE;
    }
}
