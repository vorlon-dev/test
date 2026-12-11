package p000;

import android.database.Cursor;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vv1 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ rv1 f17881a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f17882b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv1(rv1 rv1Var, List<at1> list) {
        super(1);
        this.f17881a = rv1Var;
        this.f17882b = list;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) throws JSONException {
        bh0 bh0Var = (bh0) obj;
        bh0Var.getClass();
        Cursor cursor = bh0Var.f1537a;
        if (cursor.moveToFirst()) {
            do {
                String strM1465b = bh0Var.m1465b("message_id");
                String strM1465b2 = bh0Var.m1465b("click_ids");
                int i = cursor.getInt(cursor.getColumnIndex("display_quantity"));
                long j = cursor.getLong(cursor.getColumnIndex("last_display"));
                boolean z = cursor.getInt(cursor.getColumnIndex("displayed_in_session")) == 1;
                z02 z02Var = z02.f20195a;
                JSONArray jSONArray = new JSONArray(strM1465b2);
                z02Var.getClass();
                LinkedHashSet linkedHashSetM11855e = z02.m11855e(jSONArray);
                rv1 rv1Var = this.f17881a;
                this.f17882b.add(new at1(strM1465b, linkedHashSetM11855e, z, new rt1(i, j, rv1Var.f15028b), rv1Var.f15028b));
            } while (cursor.moveToNext());
        }
        return Unit.INSTANCE;
    }
}
