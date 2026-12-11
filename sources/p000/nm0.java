package p000;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nm0 {

    /* JADX INFO: renamed from: a */
    public static final String f11267a = xc2.m11247j("DiagnosticsWrkr");

    /* JADX INFO: renamed from: a */
    public static final String m7801a(kx4 kx4Var, wx4 wx4Var, lb4 lb4Var, ArrayList arrayList) throws IOException {
        String str;
        StringBuilder sb = new StringBuilder("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            tx4 tx4Var = (tx4) it.next();
            gx4 gx4VarM8047B = AbstractC2606oe.m8047B(tx4Var);
            String str2 = tx4Var.f16559a;
            jb4 jb4VarM7122d = lb4Var.m7122d(gx4VarM8047B);
            Integer numValueOf = jb4VarM7122d != null ? Integer.valueOf(jb4VarM7122d.f8325c) : null;
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) kx4Var.f9527a;
            fr3 fr3VarM3858o = fr3.m3858o(1, "SELECT name FROM workname WHERE work_spec_id=?");
            if (str2 == null) {
                fr3VarM3858o.mo3862N(1);
            } else {
                fr3VarM3858o.mo3859B(1, str2);
            }
            workDatabase_Impl.m1615b();
            Cursor cursorM1619k = workDatabase_Impl.m1619k(fr3VarM3858o);
            try {
                ArrayList arrayList2 = new ArrayList(cursorM1619k.getCount());
                while (cursorM1619k.moveToNext()) {
                    arrayList2.add(cursorM1619k.isNull(0) ? null : cursorM1619k.getString(0));
                }
                cursorM1619k.close();
                fr3VarM3858o.m3866p();
                String strM4367I0 = h10.m4367I0(arrayList2, ",", null, null, null, 62);
                String strM4367I1 = h10.m4367I0(wx4Var.m11132w(str2), ",", null, null, null, 62);
                StringBuilder sbM7642r = n32.m7642r("\n", str2, "\t ");
                sbM7642r.append(tx4Var.f16561c);
                sbM7642r.append("\t ");
                sbM7642r.append(numValueOf);
                sbM7642r.append("\t ");
                switch (tx4Var.f16560b) {
                    case 1:
                        str = "ENQUEUED";
                        break;
                    case 2:
                        str = "RUNNING";
                        break;
                    case 3:
                        str = "SUCCEEDED";
                        break;
                    case 4:
                        str = "FAILED";
                        break;
                    case 5:
                        str = "BLOCKED";
                        break;
                    case 6:
                        str = "CANCELLED";
                        break;
                    default:
                        throw null;
                }
                sbM7642r.append(str);
                sbM7642r.append("\t ");
                sbM7642r.append(strM4367I0);
                sbM7642r.append("\t ");
                sbM7642r.append(strM4367I1);
                sbM7642r.append('\t');
                sb.append(sbM7642r.toString());
            } catch (Throwable th) {
                cursorM1619k.close();
                fr3VarM3858o.m3866p();
                throw th;
            }
        }
        return sb.toString();
    }
}
