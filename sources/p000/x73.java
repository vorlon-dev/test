package p000;

import android.database.Cursor;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.List;
import kotlin.Unit;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class x73 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ e83 f18781a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f18782b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x73(e83 e83Var, List<g73> list) {
        super(1);
        this.f18781a = e83Var;
        this.f18782b = list;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00a7 A[Catch: JSONException -> 0x00ae, TryCatch #0 {JSONException -> 0x00ae, blocks: (B:12:0x0064, B:20:0x00a0, B:22:0x00a7, B:26:0x00b0, B:17:0x0085, B:19:0x0093), top: B:33:0x0064 }] */
    @Override // p000.n91
    public final Object invoke(Object obj) {
        f83 f83Var;
        f83 f83Var2;
        bh0 bh0Var = (bh0) obj;
        bh0Var.getClass();
        Cursor cursor = bh0Var.f1537a;
        if (cursor.moveToFirst()) {
            do {
                String strM1465b = bh0Var.m1465b("notification_influence_type");
                qw1.Companion.getClass();
                qw1 qw1VarM9408a = qw1.C2719a.m9408a(strM1465b);
                qw1 qw1VarM9408a2 = qw1.C2719a.m9408a(bh0Var.m1465b("iam_influence_type"));
                String strM1464a = bh0Var.m1464a("notification_ids");
                if (strM1464a == null) {
                    strM1464a = "[]";
                }
                String strM1464a2 = bh0Var.m1464a("iam_ids");
                String str = strM1464a2 == null ? "[]" : strM1464a2;
                String strM1465b2 = bh0Var.m1465b("name");
                float f = cursor.getFloat(cursor.getColumnIndex("weight"));
                long j = cursor.getLong(cursor.getColumnIndex(Constants.TIMESTAMP));
                long j2 = cursor.getLong(cursor.getColumnIndex("session_time"));
                try {
                    g83 g83Var = new g83(null, null, 3, null);
                    g83 g83Var2 = new g83(null, null, 3, null);
                    this.f18781a.getClass();
                    int i = t73.f15929a[qw1VarM9408a.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            f83Var2 = null;
                        } else {
                            g83Var2.f5692a = new JSONArray(strM1464a);
                            f83Var = new f83(null, g83Var2);
                        }
                        e83.m3331a(this.f18781a, qw1VarM9408a2, g83Var, g83Var2, str, f83Var2);
                        if (f83Var2 == null) {
                            f83Var2 = new f83(null, null);
                        }
                        this.f18782b.add(new g73(strM1465b2, f83Var2, f, j2, j));
                    } else {
                        g83Var.f5692a = new JSONArray(strM1464a);
                        f83Var = new f83(g83Var, null);
                    }
                    f83Var2 = f83Var;
                    e83.m3331a(this.f18781a, qw1VarM9408a2, g83Var, g83Var2, str, f83Var2);
                    if (f83Var2 == null) {
                        f83Var2 = new f83(null, null);
                    }
                    this.f18782b.add(new g73(strM1465b2, f83Var2, f, j2, j));
                } catch (JSONException e) {
                    qd2 qd2Var = qd2.f14085a;
                    qd2.m9188c(gc2.ERROR, "Generating JSONArray from notifications ids outcome:JSON Failed.", e);
                }
            } while (cursor.moveToNext());
        }
        return Unit.INSTANCE;
    }
}
