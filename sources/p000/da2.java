package p000;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class da2 {

    /* JADX INFO: renamed from: b */
    public static final da2 f3545b = new da2(new ea2(new LocaleList(new Locale[0])));

    /* JADX INFO: renamed from: a */
    public final ea2 f3546a;

    public da2(ea2 ea2Var) {
        this.f3546a = ea2Var;
    }

    /* JADX INFO: renamed from: a */
    public static da2 m2942a(String str) {
        if (str == null || str.isEmpty()) {
            return f3545b;
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            localeArr[i] = Locale.forLanguageTag(strArrSplit[i]);
        }
        return new da2(new ea2(new LocaleList(localeArr)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof da2) {
            return this.f3546a.equals(((da2) obj).f3546a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3546a.f4176a.hashCode();
    }

    public final String toString() {
        return this.f3546a.f4176a.toString();
    }
}
