package p000;

import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wg3 extends fm2 {

    /* JADX INFO: renamed from: wg3$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2958a extends o52 implements l91 {

        /* JADX INFO: renamed from: a */
        public static final C2958a f18307a = new C2958a();

        public C2958a() {
            super(0);
        }

        @Override // p000.l91
        public final /* bridge */ /* synthetic */ Object invoke() {
            return "US";
        }
    }

    /* JADX INFO: renamed from: wg3$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2959b extends o52 implements l91 {
        public C2959b() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            return new ch2(wg3.this, "tags");
        }
    }

    public wg3() {
        super(null, null, 3, null);
    }

    @Override // p000.fm2
    /* JADX INFO: renamed from: b */
    public final fm2 mo3320b(String str, JSONObject jSONObject) throws JSONException {
        if (!str.equals("tags")) {
            return null;
        }
        ch2 ch2Var = new ch2(this, "tags");
        Iterator<String> itKeys = jSONObject.keys();
        itKeys.getClass();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            next.getClass();
            String string = jSONObject.getString(next);
            string.getClass();
            fm2.m3679E(ch2Var, next, string, 12);
        }
        return ch2Var;
    }

    public final String getCountry() {
        return m3696p("country", C2958a.f18307a);
    }

    public final String getLanguage() {
        return (String) m3693k("language", null);
    }

    public final Float getLocationAccuracy() {
        Object objM3693k = m3693k("locationAccuracy", null);
        if (objM3693k == null) {
            return null;
        }
        if (objM3693k instanceof Float) {
            return (Float) objM3693k;
        }
        if (objM3693k instanceof Double) {
            return Float.valueOf((float) ((Number) objM3693k).doubleValue());
        }
        if (objM3693k instanceof Integer) {
            return Float.valueOf(((Number) objM3693k).intValue());
        }
        return objM3693k instanceof Long ? Float.valueOf(((Number) objM3693k).longValue()) : (Float) objM3693k;
    }

    public final Boolean getLocationBackground() {
        return fm2.m3681l(this, "locationBackground");
    }

    public final Double getLocationLatitude() {
        return fm2.m3682m(this, "locationLatitude");
    }

    public final Double getLocationLongitude() {
        return fm2.m3682m(this, "locationLongitude");
    }

    public final Long getLocationTimestamp() {
        return m3695o("locationTimestamp", null);
    }

    public final Integer getLocationType() {
        return m3694n("locationType", null);
    }

    public final String getOnesignalId() {
        String str = (String) m3693k("onesignalId", null);
        str.getClass();
        return str;
    }

    public final ch2 getTags() {
        ch2 ch2Var = (ch2) m3693k("tags", new C2959b());
        ch2Var.getClass();
        return ch2Var;
    }

    public final String getTimezone() {
        return (String) m3693k("timezone", null);
    }
}
