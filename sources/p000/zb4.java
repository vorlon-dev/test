package p000;

import android.database.Cursor;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zb4 {
    public static final ub4 Companion = new ub4();

    /* JADX INFO: renamed from: a */
    public final String f20419a;

    /* JADX INFO: renamed from: b */
    public final Map f20420b;

    /* JADX INFO: renamed from: c */
    public final Set f20421c;

    /* JADX INFO: renamed from: d */
    public final Set f20422d;

    public zb4(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        abstractSet.getClass();
        this.f20419a = str;
        this.f20420b = map;
        this.f20421c = abstractSet;
        this.f20422d = abstractSet2;
    }

    /* JADX INFO: renamed from: a */
    public static final zb4 m11912a(a91 a91Var, String str) {
        Map mapM10025b;
        Companion.getClass();
        Cursor cursorM228T = a91Var.m228T(new n34("PRAGMA table_info(`" + str + "`)"));
        try {
            if (cursorM228T.getColumnCount() <= 0) {
                mapM10025b = nr0.f11321a;
                cursorM228T.close();
            } else {
                int columnIndex = cursorM228T.getColumnIndex("name");
                int columnIndex2 = cursorM228T.getColumnIndex("type");
                int columnIndex3 = cursorM228T.getColumnIndex("notnull");
                int columnIndex4 = cursorM228T.getColumnIndex("pk");
                int columnIndex5 = cursorM228T.getColumnIndex("dflt_value");
                tg2 tg2Var = new tg2();
                while (cursorM228T.moveToNext()) {
                    String string = cursorM228T.getString(columnIndex);
                    String string2 = cursorM228T.getString(columnIndex2);
                    boolean z = cursorM228T.getInt(columnIndex3) != 0;
                    int i = cursorM228T.getInt(columnIndex4);
                    String string3 = cursorM228T.getString(columnIndex5);
                    string.getClass();
                    string2.getClass();
                    tg2Var.put(string, new tb4(i, string, string2, string3, z, 2));
                }
                mapM10025b = tg2Var.m10025b();
                cursorM228T.close();
            }
            Cursor cursorM228T2 = a91Var.m228T(new n34(n32.m7633i("PRAGMA foreign_key_list(`", str, "`)")));
            try {
                int columnIndex6 = cursorM228T2.getColumnIndex(TtmlNode.ATTR_ID);
                int columnIndex7 = cursorM228T2.getColumnIndex("seq");
                int columnIndex8 = cursorM228T2.getColumnIndex("table");
                int columnIndex9 = cursorM228T2.getColumnIndex("on_delete");
                int columnIndex10 = cursorM228T2.getColumnIndex("on_update");
                List listM9987v = t93.m9987v(cursorM228T2);
                cursorM228T2.moveToPosition(-1);
                tz3 tz3Var = new tz3();
                while (cursorM228T2.moveToNext()) {
                    if (cursorM228T2.getInt(columnIndex7) == 0) {
                        int i2 = cursorM228T2.getInt(columnIndex6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int i3 = columnIndex6;
                        ArrayList<wb4> arrayList3 = new ArrayList();
                        for (Object obj : listM9987v) {
                            int i4 = columnIndex7;
                            List list = listM9987v;
                            if (((wb4) obj).f18203a == i2) {
                                arrayList3.add(obj);
                            }
                            columnIndex7 = i4;
                            listM9987v = list;
                        }
                        int i5 = columnIndex7;
                        List list2 = listM9987v;
                        for (wb4 wb4Var : arrayList3) {
                            arrayList.add(wb4Var.f18205c);
                            arrayList2.add(wb4Var.f18206d);
                        }
                        String string4 = cursorM228T2.getString(columnIndex8);
                        string4.getClass();
                        String string5 = cursorM228T2.getString(columnIndex9);
                        string5.getClass();
                        String string6 = cursorM228T2.getString(columnIndex10);
                        string6.getClass();
                        tz3Var.add(new vb4(string4, string5, string6, arrayList, arrayList2));
                        columnIndex6 = i3;
                        columnIndex7 = i5;
                        listM9987v = list2;
                    }
                }
                tz3 tz3VarM4773d = i15.m4773d(tz3Var);
                cursorM228T2.close();
                Cursor cursorM228T3 = a91Var.m228T(new n34("PRAGMA index_list(`" + str + "`)"));
                try {
                    int columnIndex11 = cursorM228T3.getColumnIndex("name");
                    int columnIndex12 = cursorM228T3.getColumnIndex(TtmlNode.ATTR_TTS_ORIGIN);
                    int columnIndex13 = cursorM228T3.getColumnIndex("unique");
                    tz3 tz3VarM4773d2 = null;
                    if (columnIndex11 == -1 || columnIndex12 == -1 || columnIndex13 == -1) {
                        cursorM228T3.close();
                    } else {
                        tz3 tz3Var2 = new tz3();
                        while (cursorM228T3.moveToNext()) {
                            if ("c".equals(cursorM228T3.getString(columnIndex12))) {
                                String string7 = cursorM228T3.getString(columnIndex11);
                                boolean z2 = cursorM228T3.getInt(columnIndex13) == 1;
                                string7.getClass();
                                yb4 yb4VarM9988w = t93.m9988w(a91Var, string7, z2);
                                if (yb4VarM9988w == null) {
                                    cursorM228T3.close();
                                } else {
                                    tz3Var2.add(yb4VarM9988w);
                                }
                            }
                        }
                        tz3VarM4773d2 = i15.m4773d(tz3Var2);
                        cursorM228T3.close();
                    }
                    return new zb4(str, mapM10025b, tz3VarM4773d, tz3VarM4773d2);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC3062yw.m11776e(cursorM228T3, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    AbstractC3062yw.m11776e(cursorM228T2, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                AbstractC3062yw.m11776e(cursorM228T, th5);
                throw th6;
            }
        }
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zb4)) {
            return false;
        }
        zb4 zb4Var = (zb4) obj;
        if (!this.f20419a.equals(zb4Var.f20419a) || !this.f20420b.equals(zb4Var.f20420b) || !nz1.m7903b(this.f20421c, zb4Var.f20421c)) {
            return false;
        }
        Set set2 = this.f20422d;
        if (set2 == null || (set = zb4Var.f20422d) == null) {
            return true;
        }
        return set2.equals(set);
    }

    public final int hashCode() {
        return this.f20421c.hashCode() + ((this.f20420b.hashCode() + (this.f20419a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TableInfo{name='" + this.f20419a + "', columns=" + this.f20420b + ", foreignKeys=" + this.f20421c + ", indices=" + this.f20422d + '}';
    }
}
