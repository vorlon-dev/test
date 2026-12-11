package p000;

import android.database.Cursor;
import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.Unit;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class rz2 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List f15093a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f15094b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rz2(List<on1> list, String str) {
        super(1);
        this.f15093a = list;
        this.f15094b = str;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        bh0 bh0Var = (bh0) obj;
        bh0Var.getClass();
        Cursor cursor = bh0Var.f1537a;
        if (cursor.moveToFirst()) {
            do {
                try {
                    String strM1464a = bh0Var.m1464a(LinkHeader.Parameters.Title);
                    String strM1464a2 = bh0Var.m1464a("message");
                    this.f15093a.add(new on1(cursor.getInt(cursor.getColumnIndex("android_notification_id")), bh0Var.m1465b("notification_id"), bh0Var.m1465b("full_data"), cursor.getLong(cursor.getColumnIndex("created_time")), strM1464a, strM1464a2));
                } catch (JSONException unused) {
                    String str = "Could not parse JSON of sub notification in group: " + this.f15094b;
                    qd2 qd2Var = qd2.f14085a;
                    qd2.m9188c(gc2.ERROR, str, null);
                }
            } while (cursor.moveToNext());
        }
        return Unit.INSTANCE;
    }
}
