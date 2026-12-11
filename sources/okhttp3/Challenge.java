package okhttp3;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import p000.ba0;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Challenge {

    /* JADX INFO: renamed from: a */
    public final String f11959a;

    /* JADX INFO: renamed from: b */
    public final Map f11960b;

    public Challenge(String str, Map map) {
        String lowerCase;
        this.f11959a = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            if (str2 != null) {
                Locale locale = Locale.US;
                locale.getClass();
                lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            linkedHashMap.put(lowerCase, str3);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        mapUnmodifiableMap.getClass();
        this.f11960b = mapUnmodifiableMap;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Challenge)) {
            return false;
        }
        Challenge challenge = (Challenge) obj;
        return challenge.f11959a.equals(this.f11959a) && nz1.m7903b(challenge.f11960b, this.f11960b);
    }

    public final int hashCode() {
        return this.f11960b.hashCode() + ba0.m1367f(899, 31, this.f11959a);
    }

    public final String toString() {
        return this.f11959a + " authParams=" + this.f11960b;
    }
}
