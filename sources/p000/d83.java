package p000;

import android.content.ContentValues;
import java.util.ArrayList;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class d83 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ g73 f3507a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ e83 f3508b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d83(g73 g73Var, e83 e83Var, Continuation<? super d83> continuation) {
        super(2, continuation);
        this.f3507a = g73Var;
        this.f3508b = e83Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new d83(this.f3507a, this.f3508b, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((d83) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        g73 g73Var = this.f3507a;
        String str = g73Var.f5673a;
        ArrayList<C2761ru> arrayList = new ArrayList();
        f83 f83Var = g73Var.f5674b;
        g83 g83Var = f83Var != null ? f83Var.f4882a : null;
        g83 g83Var2 = f83Var != null ? f83Var.f4883b : null;
        e83 e83Var = this.f3508b;
        e83Var.getClass();
        if (g83Var != null) {
            JSONArray jSONArray = g83Var.f5693b;
            JSONArray jSONArray2 = g83Var.f5692a;
            e83.m3332b(arrayList, jSONArray, kw1.IAM);
            e83.m3332b(arrayList, jSONArray2, kw1.NOTIFICATION);
        }
        if (g83Var2 != null) {
            JSONArray jSONArray3 = g83Var2.f5693b;
            JSONArray jSONArray4 = g83Var2.f5692a;
            e83.m3332b(arrayList, jSONArray3, kw1.IAM);
            e83.m3332b(arrayList, jSONArray4, kw1.NOTIFICATION);
        }
        for (C2761ru c2761ru : arrayList) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("channel_influence_id", c2761ru.f15012a);
            contentValues.put("channel_type", c2761ru.f15013b.toString());
            contentValues.put("name", str);
            ((ch0) e83Var.f4147a).m1955a().m2851p("cached_unique_outcome", contentValues);
        }
        return Unit.INSTANCE;
    }
}
