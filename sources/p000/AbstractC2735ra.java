package p000;

import android.content.res.Configuration;
import android.os.LocaleList;

/* JADX INFO: renamed from: ra */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2735ra {
    /* JADX INFO: renamed from: a */
    public static void m9482a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    /* JADX INFO: renamed from: b */
    public static da2 m9483b(Configuration configuration) {
        return da2.m2942a(configuration.getLocales().toLanguageTags());
    }

    /* JADX INFO: renamed from: c */
    public static void m9484c(da2 da2Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(da2Var.f3546a.f4176a.toLanguageTags()));
    }

    /* JADX INFO: renamed from: d */
    public static void m9485d(Configuration configuration, da2 da2Var) {
        configuration.setLocales(LocaleList.forLanguageTags(da2Var.f3546a.f4176a.toLanguageTags()));
    }
}
