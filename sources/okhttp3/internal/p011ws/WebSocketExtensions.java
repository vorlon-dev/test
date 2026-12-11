package okhttp3.internal.p011ws;

import p000.n32;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class WebSocketExtensions {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: a */
    public final boolean f12722a;

    /* JADX INFO: renamed from: b */
    public final Integer f12723b;

    /* JADX INFO: renamed from: c */
    public final boolean f12724c;

    /* JADX INFO: renamed from: d */
    public final Integer f12725d;

    /* JADX INFO: renamed from: e */
    public final boolean f12726e;

    /* JADX INFO: renamed from: f */
    public final boolean f12727f;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    public WebSocketExtensions(boolean z, Integer num, boolean z2, Integer num2, boolean z3, boolean z4) {
        this.f12722a = z;
        this.f12723b = num;
        this.f12724c = z2;
        this.f12725d = num2;
        this.f12726e = z3;
        this.f12727f = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebSocketExtensions)) {
            return false;
        }
        WebSocketExtensions webSocketExtensions = (WebSocketExtensions) obj;
        return this.f12722a == webSocketExtensions.f12722a && nz1.m7903b(this.f12723b, webSocketExtensions.f12723b) && this.f12724c == webSocketExtensions.f12724c && nz1.m7903b(this.f12725d, webSocketExtensions.f12725d) && this.f12726e == webSocketExtensions.f12726e && this.f12727f == webSocketExtensions.f12727f;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f12722a) * 31;
        Integer num = this.f12723b;
        int iM7626b = n32.m7626b((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.f12724c);
        Integer num2 = this.f12725d;
        return Boolean.hashCode(this.f12727f) + n32.m7626b((iM7626b + (num2 != null ? num2.hashCode() : 0)) * 31, 31, this.f12726e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WebSocketExtensions(perMessageDeflate=");
        sb.append(this.f12722a);
        sb.append(", clientMaxWindowBits=");
        sb.append(this.f12723b);
        sb.append(", clientNoContextTakeover=");
        sb.append(this.f12724c);
        sb.append(", serverMaxWindowBits=");
        sb.append(this.f12725d);
        sb.append(", serverNoContextTakeover=");
        sb.append(this.f12726e);
        sb.append(", unknownValues=");
        return n32.m7637m(sb, this.f12727f, ')');
    }
}
