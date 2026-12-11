package p000;

import android.util.Log;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class nj4 {

    /* JADX INFO: renamed from: d */
    public static final Pattern f11198d = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* JADX INFO: renamed from: a */
    public final String f11199a;

    /* JADX INFO: renamed from: b */
    public final String f11200b;

    /* JADX INFO: renamed from: c */
    public final String f11201c;

    public nj4(String str, String str2) {
        String strSubstring;
        if (str2 == null || !str2.startsWith("/topics/")) {
            strSubstring = str2;
        } else {
            Log.w("FirebaseMessaging", "Format /topics/topic-name is deprecated. Only 'topic-name' should be used in " + str + ".");
            strSubstring = str2.substring(8);
        }
        if (strSubstring == null || !f11198d.matcher(strSubstring).matches()) {
            C0522cg.m1952l(n32.m7633i("Invalid topic name: ", strSubstring, " does not match the allowed format [a-zA-Z0-9-_.~%]{1,900}."));
            throw null;
        }
        this.f11199a = strSubstring;
        this.f11200b = str;
        this.f11201c = ba0.m1375n(str, "!", str2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nj4)) {
            return false;
        }
        nj4 nj4Var = (nj4) obj;
        return this.f11199a.equals(nj4Var.f11199a) && this.f11200b.equals(nj4Var.f11200b);
    }

    public final int hashCode() {
        return Objects.hash(this.f11200b, this.f11199a);
    }
}
