package p000;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class rm3 implements Serializable {
    public static final mm3 Companion = new mm3();

    /* JADX INFO: renamed from: a */
    public final Pattern f14892a;

    public rm3(String str) {
        str.getClass();
        Pattern patternCompile = Pattern.compile(str);
        patternCompile.getClass();
        this.f14892a = patternCompile;
    }

    /* JADX INFO: renamed from: a */
    public final ph2 m9608a(int i, String str) {
        str.getClass();
        Matcher matcherRegion = this.f14892a.matcher(str).useAnchoringBounds(false).useTransparentBounds(true).region(i, str.length());
        if (matcherRegion.lookingAt()) {
            return new ph2(matcherRegion, str);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m9609b(CharSequence charSequence) {
        charSequence.getClass();
        return this.f14892a.matcher(charSequence).matches();
    }

    /* JADX INFO: renamed from: c */
    public final String m9610c(String str) {
        String strReplaceAll = this.f14892a.matcher(str).replaceAll("");
        strReplaceAll.getClass();
        return strReplaceAll;
    }

    public final String toString() {
        String string = this.f14892a.toString();
        string.getClass();
        return string;
    }
}
