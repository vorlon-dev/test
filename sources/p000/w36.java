package p000;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class w36 {

    /* JADX INFO: renamed from: b */
    public static final w36 f18051b = new w36();

    /* JADX INFO: renamed from: a */
    public final HashMap f18052a = new HashMap();

    /* JADX INFO: renamed from: a */
    public final synchronized void m10839a(String str, um5 um5Var) {
        try {
            boolean zContainsKey = this.f18052a.containsKey(str);
            HashMap map = this.f18052a;
            if (!zContainsKey) {
                map.put(str, um5Var);
                return;
            }
            if (((um5) map.get(str)).equals(um5Var)) {
                return;
            }
            throw new GeneralSecurityException("Parameters object with name " + str + " already exists (" + String.valueOf(this.f18052a.get(str)) + "), cannot insert " + String.valueOf(um5Var));
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m10840b(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            m10839a((String) entry.getKey(), (um5) entry.getValue());
        }
    }
}
