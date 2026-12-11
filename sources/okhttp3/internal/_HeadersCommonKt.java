package okhttp3.internal;

import androidx.media3.exoplayer.rtsp.SessionDescription;
import java.util.ArrayList;
import okhttp3.Headers;
import p000.AbstractC2606oe;
import p000.C0522cg;
import p000.o74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class _HeadersCommonKt {
    /* JADX INFO: renamed from: a */
    public static final void m8251a(Headers.Builder builder, String str, String str2) {
        builder.getClass();
        str2.getClass();
        ArrayList arrayList = builder.f12023a;
        arrayList.add(str);
        arrayList.add(o74.m7974G1(str2).toString());
    }

    /* JADX INFO: renamed from: b */
    public static final void m8252b(String str) {
        str.getClass();
        if (str.length() <= 0) {
            C0522cg.m1952l("name is empty");
            return;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ('!' > cCharAt || cCharAt >= 127) {
                StringBuilder sb = new StringBuilder("Unexpected char 0x");
                AbstractC2606oe.m8084g(16);
                String string = Integer.toString(cCharAt, 16);
                string.getClass();
                if (string.length() < 2) {
                    string = SessionDescription.SUPPORTED_SDP_VERSION.concat(string);
                }
                sb.append(string);
                sb.append(" at ");
                sb.append(i);
                sb.append(" in header name: ");
                sb.append(str);
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m8253c(String str, String str2) {
        str.getClass();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                StringBuilder sb = new StringBuilder("Unexpected char 0x");
                AbstractC2606oe.m8084g(16);
                String string = Integer.toString(cCharAt, 16);
                string.getClass();
                if (string.length() < 2) {
                    string = SessionDescription.SUPPORTED_SDP_VERSION.concat(string);
                }
                sb.append(string);
                sb.append(" at ");
                sb.append(i);
                sb.append(" in ");
                sb.append(str2);
                sb.append(" value");
                sb.append(_UtilCommonKt.m8268m(str2) ? "" : ": ".concat(str));
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }
}
