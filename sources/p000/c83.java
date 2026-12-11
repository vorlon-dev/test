package p000;

import android.content.ContentValues;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Locale;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class c83 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ g73 f2112a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ e83 f2113b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c83(g73 g73Var, e83 e83Var, Continuation<? super c83> continuation) {
        super(2, continuation);
        this.f2112a = g73Var;
        this.f2113b = e83Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new c83(this.f2112a, this.f2113b, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((c83) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        qw1 qw1Var;
        g83 g83Var;
        g83 g83Var2;
        qw1 qw1Var2;
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        qw1 qw1Var3 = qw1.UNATTRIBUTED;
        g73 g73Var = this.f2112a;
        f83 f83Var = g73Var.f5674b;
        if (f83Var == null || (g83Var2 = f83Var.f4882a) == null) {
            qw1Var = qw1Var3;
        } else {
            JSONArray jSONArray3 = g83Var2.f5692a;
            if (jSONArray3 == null || jSONArray3.length() <= 0) {
                qw1Var2 = qw1Var3;
            } else {
                qw1Var2 = qw1.DIRECT;
                jSONArray = jSONArray3;
            }
            JSONArray jSONArray4 = g83Var2.f5693b;
            if (jSONArray4 != null && jSONArray4.length() > 0) {
                qw1Var3 = qw1.DIRECT;
                jSONArray2 = jSONArray4;
            }
            qw1Var = qw1Var3;
            qw1Var3 = qw1Var2;
        }
        f83 f83Var2 = g73Var.f5674b;
        if (f83Var2 != null && (g83Var = f83Var2.f4883b) != null) {
            JSONArray jSONArray5 = g83Var.f5692a;
            if (jSONArray5 != null && jSONArray5.length() > 0) {
                qw1Var3 = qw1.INDIRECT;
                jSONArray = jSONArray5;
            }
            JSONArray jSONArray6 = g83Var.f5693b;
            if (jSONArray6 != null && jSONArray6.length() > 0) {
                qw1Var = qw1.INDIRECT;
                jSONArray2 = jSONArray6;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("notification_ids", jSONArray.toString());
        contentValues.put("iam_ids", jSONArray2.toString());
        String string = qw1Var3.toString();
        Locale locale = Locale.ROOT;
        locale.getClass();
        String lowerCase = string.toLowerCase(locale);
        lowerCase.getClass();
        contentValues.put("notification_influence_type", lowerCase);
        String lowerCase2 = qw1Var.toString().toLowerCase(locale);
        lowerCase2.getClass();
        contentValues.put("iam_influence_type", lowerCase2);
        contentValues.put("name", g73Var.f5673a);
        contentValues.put("weight", new Float(g73Var.f5675c));
        contentValues.put(Constants.TIMESTAMP, new Long(g73Var.f5677e));
        contentValues.put("session_time", new Long(g73Var.f5676d));
        ((ch0) this.f2113b.f4147a).m1955a().m2851p("outcome", contentValues);
        return contentValues;
    }
}
