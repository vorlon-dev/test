package p000;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bt5 extends lv5 {

    /* JADX INFO: renamed from: O */
    public static final Pair f1729O = new Pair("", 0L);

    /* JADX INFO: renamed from: A */
    public final ts5 f1730A;

    /* JADX INFO: renamed from: B */
    public final u11 f1731B;

    /* JADX INFO: renamed from: C */
    public final by3 f1732C;

    /* JADX INFO: renamed from: D */
    public final ts5 f1733D;

    /* JADX INFO: renamed from: E */
    public final ws5 f1734E;

    /* JADX INFO: renamed from: F */
    public final ws5 f1735F;

    /* JADX INFO: renamed from: G */
    public boolean f1736G;

    /* JADX INFO: renamed from: H */
    public final ts5 f1737H;

    /* JADX INFO: renamed from: I */
    public final ts5 f1738I;

    /* JADX INFO: renamed from: J */
    public final ws5 f1739J;

    /* JADX INFO: renamed from: K */
    public final u11 f1740K;

    /* JADX INFO: renamed from: L */
    public final u11 f1741L;

    /* JADX INFO: renamed from: M */
    public final ws5 f1742M;

    /* JADX INFO: renamed from: N */
    public final by3 f1743N;

    /* JADX INFO: renamed from: c */
    public SharedPreferences f1744c;

    /* JADX INFO: renamed from: d */
    public SharedPreferences f1745d;

    /* JADX INFO: renamed from: e */
    public ys5 f1746e;

    /* JADX INFO: renamed from: f */
    public final ws5 f1747f;

    /* JADX INFO: renamed from: v */
    public final u11 f1748v;

    /* JADX INFO: renamed from: w */
    public String f1749w;

    /* JADX INFO: renamed from: x */
    public boolean f1750x;

    /* JADX INFO: renamed from: y */
    public long f1751y;

    /* JADX INFO: renamed from: z */
    public final ws5 f1752z;

    public bt5(gu5 gu5Var) {
        super(gu5Var);
        this.f1752z = new ws5(this, "session_timeout", 1800000L);
        this.f1730A = new ts5(this, "start_new_session", true);
        this.f1734E = new ws5(this, "last_pause_time", 0L);
        this.f1735F = new ws5(this, "session_id", 0L);
        this.f1731B = new u11(this, "non_personalized_ads");
        this.f1732C = new by3(this, "last_received_uri_timestamps_by_source");
        this.f1733D = new ts5(this, "allow_remote_dynamite", false);
        this.f1747f = new ws5(this, "first_open_time", 0L);
        lh0.m7225h("app_install_time");
        this.f1748v = new u11(this, "app_instance_id");
        this.f1737H = new ts5(this, "app_backgrounded", false);
        this.f1738I = new ts5(this, "deep_link_retrieval_complete", false);
        this.f1739J = new ws5(this, "deep_link_retrieval_attempts", 0L);
        this.f1740K = new u11(this, "firebase_feature_rollouts");
        this.f1741L = new u11(this, "deferred_attribution_cache");
        this.f1742M = new ws5(this, "deferred_attribution_cache_timestamp", 0L);
        this.f1743N = new by3(this, "default_event_parameters");
    }

    @Override // p000.lv5
    /* JADX INFO: renamed from: P */
    public final boolean mo1243P() {
        return true;
    }

    /* JADX INFO: renamed from: S */
    public final SharedPreferences m1640S() {
        mo1242N();
        m7308Q();
        lh0.m7228k(this.f1744c);
        return this.f1744c;
    }

    /* JADX INFO: renamed from: T */
    public final SharedPreferences m1641T() {
        mo1242N();
        m7308Q();
        if (this.f1745d == null) {
            gu5 gu5Var = (gu5) this.f19021a;
            String strValueOf = String.valueOf(gu5Var.f6165a.getPackageName());
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            zr5 zr5Var = cs5Var.f3244C;
            String strConcat = strValueOf.concat("_preferences");
            zr5Var.m12036b(strConcat, "Default prefs file");
            this.f1745d = gu5Var.f6165a.getSharedPreferences(strConcat, 0);
        }
        return this.f1745d;
    }

    /* JADX INFO: renamed from: U */
    public final SparseArray m1642U() {
        Bundle bundleM1703t = this.f1732C.m1703t();
        int[] intArray = bundleM1703t.getIntArray("uriSources");
        long[] longArray = bundleM1703t.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray();
        }
        if (intArray.length != longArray.length) {
            cs5 cs5Var = ((gu5) this.f19021a).f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12035a("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray();
        }
        SparseArray sparseArray = new SparseArray();
        for (int i = 0; i < intArray.length; i++) {
            sparseArray.put(intArray[i], Long.valueOf(longArray[i]));
        }
        return sparseArray;
    }

    /* JADX INFO: renamed from: V */
    public final vv5 m1643V() {
        mo1242N();
        return vv5.m10739c(m1640S().getInt("consent_source", 100), m1640S().getString("consent_settings", "G1"));
    }

    /* JADX INFO: renamed from: W */
    public final void m1644W(boolean z) {
        mo1242N();
        cs5 cs5Var = ((gu5) this.f19021a).f6170f;
        gu5.m4323m(cs5Var);
        cs5Var.f3244C.m12036b(Boolean.valueOf(z), "App measurement setting deferred collection");
        SharedPreferences.Editor editorEdit = m1640S().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: X */
    public final boolean m1645X(long j) {
        return j - this.f1752z.m11090a() > this.f1734E.m11090a();
    }
}
