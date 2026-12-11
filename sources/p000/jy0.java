package p000;

import android.net.Uri;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.http.ContentDisposition;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class jy0 {

    /* JADX INFO: renamed from: a */
    public final String f8796a;

    /* JADX INFO: renamed from: b */
    public final String f8797b;

    /* JADX INFO: renamed from: c */
    public final Uri f8798c;

    /* JADX INFO: renamed from: d */
    public final Long f8799d;

    /* JADX INFO: renamed from: e */
    public final HashMap f8800e;

    public jy0(String str, String str2, Uri uri, Long l, HashMap map) {
        this.f8796a = str;
        this.f8797b = str2;
        this.f8798c = uri;
        this.f8799d = l;
        this.f8800e = map;
    }

    /* JADX INFO: renamed from: a */
    public final HashMap m6639a() {
        c93[] c93VarArr = {new c93("path", this.f8796a), new c93("name", this.f8797b), new c93(Constants.IDENTIFIER, String.valueOf(this.f8798c)), new c93("safHandle", this.f8800e)};
        HashMap map = new HashMap(jh2.m6505K(4));
        jh2.m6510P(map, c93VarArr);
        Long l = this.f8799d;
        if (l != null) {
            map.put(ContentDisposition.Parameters.Size, Long.valueOf(l.longValue()));
        }
        return map;
    }
}
