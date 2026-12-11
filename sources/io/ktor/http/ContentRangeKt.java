package io.ktor.http;

import androidx.webkit.ProxyConfig;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.util.date.GMTDateParser;
import p000.ue2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ContentRangeKt {
    public static final String contentRangeHeaderValue(ue2 ue2Var, Long l, String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(ServerSentEventKt.SPACE);
        if (ue2Var != null) {
            sb.append(ue2Var.f14716a);
            sb.append('-');
            sb.append(ue2Var.f14717b);
        } else {
            sb.append(GMTDateParser.ANY);
        }
        sb.append('/');
        Object obj = l;
        if (l == null) {
            obj = ProxyConfig.MATCH_ALL_SCHEMES;
        }
        sb.append(obj);
        return sb.toString();
    }

    public static /* synthetic */ String contentRangeHeaderValue$default(ue2 ue2Var, Long l, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            l = null;
        }
        if ((i & 4) != 0) {
            str = RangeUnits.Bytes.getUnitToken();
        }
        return contentRangeHeaderValue(ue2Var, l, str);
    }

    public static /* synthetic */ String contentRangeHeaderValue$default(ue2 ue2Var, Long l, RangeUnits rangeUnits, int i, Object obj) {
        if ((i & 2) != 0) {
            l = null;
        }
        if ((i & 4) != 0) {
            rangeUnits = RangeUnits.Bytes;
        }
        return contentRangeHeaderValue(ue2Var, l, rangeUnits);
    }

    public static final String contentRangeHeaderValue(ue2 ue2Var, Long l, RangeUnits rangeUnits) {
        rangeUnits.getClass();
        return contentRangeHeaderValue(ue2Var, l, rangeUnits.getUnitToken());
    }
}
