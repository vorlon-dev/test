package p000;

import android.database.Cursor;
import java.util.Set;
import kotlin.Unit;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sv1 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Set f15711a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Set f15712b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv1(Set<String> set, Set<String> set2) {
        super(1);
        this.f15711a = set;
        this.f15712b = set2;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) throws JSONException {
        bh0 bh0Var = (bh0) obj;
        bh0Var.getClass();
        Cursor cursor = bh0Var.f1537a;
        if (cursor.getCount() == 0) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, "Attempted to clean 6 month old IAM data, but none exists!", null);
        } else if (cursor.moveToFirst()) {
            do {
                String strM1465b = bh0Var.m1465b("message_id");
                String strM1465b2 = bh0Var.m1465b("click_ids");
                this.f15711a.add(strM1465b);
                z02 z02Var = z02.f20195a;
                JSONArray jSONArray = new JSONArray(strM1465b2);
                z02Var.getClass();
                this.f15712b.addAll(z02.m11855e(jSONArray));
            } while (cursor.moveToNext());
        }
        return Unit.INSTANCE;
    }
}
