package io.ktor.sse;

import androidx.media3.extractor.text.ttml.TtmlNode;
import io.ktor.utils.p007io.InternalAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import p000.jd1;
import p000.o74;
import p000.rm3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ServerSentEventKt {
    public static final String COLON = ":";
    public static final String END_OF_LINE = "\r\n";
    private static final rm3 END_OF_LINE_VARIANTS = new rm3("\r\n|\r|\n");
    public static final String SPACE = " ";

    private static final <T> void appendField(StringBuilder sb, String str, T t) {
        List listM6413S;
        if (t != null) {
            String string = t.toString();
            rm3 rm3Var = END_OF_LINE_VARIANTS;
            rm3Var.getClass();
            string.getClass();
            int iEnd = 0;
            o74.m7998s1(0);
            Matcher matcher = rm3Var.f14892a.matcher(string);
            if (matcher.find()) {
                ArrayList arrayList = new ArrayList(10);
                do {
                    arrayList.add(string.subSequence(iEnd, matcher.start()).toString());
                    iEnd = matcher.end();
                } while (matcher.find());
                arrayList.add(string.subSequence(iEnd, string.length()).toString());
                listM6413S = arrayList;
            } else {
                listM6413S = jd1.m6413S(string.toString());
            }
            Iterator<T> it = listM6413S.iterator();
            while (it.hasNext()) {
                sb.append(str + ": " + ((String) it.next()) + END_OF_LINE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String eventToString(String str, String str2, String str3, Long l, String str4) {
        StringBuilder sb = new StringBuilder();
        appendField(sb, "data", str);
        appendField(sb, "event", str2);
        appendField(sb, TtmlNode.ATTR_ID, str3);
        appendField(sb, "retry", l);
        appendField(sb, "", str4);
        return sb.toString();
    }

    public static final rm3 getEND_OF_LINE_VARIANTS() {
        return END_OF_LINE_VARIANTS;
    }

    @InternalAPI
    public static /* synthetic */ void getCOLON$annotations() {
    }

    @InternalAPI
    public static /* synthetic */ void getEND_OF_LINE$annotations() {
    }

    @InternalAPI
    public static /* synthetic */ void getEND_OF_LINE_VARIANTS$annotations() {
    }

    @InternalAPI
    public static /* synthetic */ void getSPACE$annotations() {
    }
}
