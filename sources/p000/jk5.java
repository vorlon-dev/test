package p000;

import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jk5 extends lv5 {

    /* JADX INFO: renamed from: c */
    public long f8539c;

    /* JADX INFO: renamed from: d */
    public String f8540d;

    @Override // p000.lv5
    /* JADX INFO: renamed from: P */
    public final boolean mo1243P() {
        Calendar calendar = Calendar.getInstance();
        this.f8539c = ((long) (calendar.get(16) + calendar.get(15))) / 60000;
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        String lowerCase = language.toLowerCase(locale2);
        String lowerCase2 = locale.getCountry().toLowerCase(locale2);
        this.f8540d = n32.m7636l(new StringBuilder(String.valueOf(lowerCase).length() + 1 + String.valueOf(lowerCase2).length()), lowerCase, "-", lowerCase2);
        return false;
    }

    /* JADX INFO: renamed from: S */
    public final long m6541S() {
        m7308Q();
        return this.f8539c;
    }

    /* JADX INFO: renamed from: T */
    public final String m6542T() {
        m7308Q();
        return this.f8540d;
    }
}
