package p000;

import android.database.sqlite.SQLiteQuery;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class h54 {

    /* JADX INFO: renamed from: a */
    public final String f6370a;

    /* JADX INFO: renamed from: b */
    public final List f6371b;

    public h54(String str, List list) {
        this.f6370a = str;
        this.f6371b = list == null ? new ArrayList() : list;
    }

    /* JADX INFO: renamed from: c */
    public static Object m4427c(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof List)) {
            return obj;
        }
        List list = (List) obj;
        byte[] bArr = new byte[list.size()];
        for (int i = 0; i < list.size(); i++) {
            bArr[i] = (byte) ((Integer) list.get(i)).intValue();
        }
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    public final void m4428a(SQLiteQuery sQLiteQuery) {
        List list = this.f6371b;
        if (list != null) {
            int size = list.size();
            int i = 0;
            while (i < size) {
                Object objM4427c = m4427c(list.get(i));
                int i2 = i + 1;
                if (objM4427c == null) {
                    sQLiteQuery.bindNull(i2);
                } else if (objM4427c instanceof byte[]) {
                    sQLiteQuery.bindBlob(i2, (byte[]) objM4427c);
                } else if (objM4427c instanceof Double) {
                    sQLiteQuery.bindDouble(i2, ((Double) objM4427c).doubleValue());
                } else if (objM4427c instanceof Integer) {
                    sQLiteQuery.bindLong(i2, ((Integer) objM4427c).intValue());
                } else if (objM4427c instanceof Long) {
                    sQLiteQuery.bindLong(i2, ((Long) objM4427c).longValue());
                } else if (objM4427c instanceof String) {
                    sQLiteQuery.bindString(i2, (String) objM4427c);
                } else {
                    if (!(objM4427c instanceof Boolean)) {
                        throw new IllegalArgumentException("Could not bind " + objM4427c + " from index " + i + ": Supported types are null, byte[], double, long, boolean and String");
                    }
                    sQLiteQuery.bindLong(i2, ((Boolean) objM4427c).booleanValue() ? 1L : 0L);
                }
                i = i2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object[] m4429b() {
        ArrayList arrayList = new ArrayList();
        List list = this.f6371b;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(m4427c(it.next()));
            }
        }
        return arrayList.toArray(new Object[0]);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h54)) {
            return false;
        }
        h54 h54Var = (h54) obj;
        List list = h54Var.f6371b;
        String str = h54Var.f6370a;
        String str2 = this.f6370a;
        if (str2 != null) {
            if (!str2.equals(str)) {
                return false;
            }
        } else if (str != null) {
            return false;
        }
        List list2 = this.f6371b;
        if (list2.size() != list.size()) {
            return false;
        }
        for (int i = 0; i < list2.size(); i++) {
            if ((list2.get(i) instanceof byte[]) && (list.get(i) instanceof byte[])) {
                if (!Arrays.equals((byte[]) list2.get(i), (byte[]) list.get(i))) {
                    return false;
                }
            } else if (!list2.get(i).equals(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        String str = this.f6370a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f6370a);
        List list = this.f6371b;
        if (list == null || list.isEmpty()) {
            str = "";
        } else {
            str = ServerSentEventKt.SPACE + list;
        }
        sb.append(str);
        return sb.toString();
    }
}
