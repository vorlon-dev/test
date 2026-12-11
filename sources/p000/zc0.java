package p000;

import android.util.Base64;
import android.util.JsonReader;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.http.ContentDisposition;
import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zc0 {

    /* JADX INFO: renamed from: a */
    public static final kl5 f20426a;

    static {
        o22 o22Var = new o22();
        C2609oh c2609oh = C2609oh.f11816a;
        o22Var.m7944a(xc0.class, c2609oh);
        o22Var.m7944a(C2525mj.class, c2609oh);
        C2960wh c2960wh = C2960wh.f18316a;
        o22Var.m7944a(wc0.class, c2960wh);
        o22Var.m7944a(C3005xj.class, c2960wh);
        C2834th c2834th = C2834th.f16109a;
        o22Var.m7944a(ec0.class, c2834th);
        o22Var.m7944a(C3049yj.class, c2834th);
        C2873uh c2873uh = C2873uh.f17016a;
        o22Var.m7944a(dc0.class, c2873uh);
        o22Var.m7944a(AbstractC3094zj.class, c2873uh);
        C2523mi c2523mi = C2523mi.f10615a;
        o22Var.m7944a(vc0.class, c2523mi);
        o22Var.m7944a(C3050yk.class, c2523mi);
        C2470li c2470li = C2470li.f9946a;
        o22Var.m7944a(uc0.class, c2470li);
        o22Var.m7944a(C3006xk.class, c2470li);
        C2918vh c2918vh = C2918vh.f17680a;
        o22Var.m7944a(fc0.class, c2918vh);
        o22Var.m7944a(C0482bk.class, c2918vh);
        C1482gi c1482gi = C1482gi.f5922a;
        o22Var.m7944a(tc0.class, c1482gi);
        o22Var.m7944a(C1318dk.class, c1482gi);
        C3003xh c3003xh = C3003xh.f18968a;
        o22Var.m7944a(nc0.class, c3003xh);
        o22Var.m7944a(C1444fk.class, c3003xh);
        C3091zh c3091zh = C3091zh.f20515a;
        o22Var.m7944a(lc0.class, c3091zh);
        o22Var.m7944a(C1484gk.class, c3091zh);
        C0524ci c0524ci = C0524ci.f2265a;
        o22Var.m7944a(kc0.class, c0524ci);
        o22Var.m7944a(C2418kk.class, c0524ci);
        C1316di c1316di = C1316di.f3695a;
        o22Var.m7944a(jc0.class, c1316di);
        o22Var.m7944a(C2526mk.class, c1316di);
        C0025ai c0025ai = C0025ai.f330a;
        o22Var.m7944a(hc0.class, c0025ai);
        o22Var.m7944a(C1573ik.class, c0025ai);
        C2522mh c2522mh = C2522mh.f10594a;
        o22Var.m7944a(xb0.class, c2522mh);
        o22Var.m7944a(C2662pj.class, c2522mh);
        C2469lh c2469lh = C2469lh.f9930a;
        o22Var.m7944a(wb0.class, c2469lh);
        o22Var.m7944a(C2705qj.class, c2469lh);
        C2745rh c2745rh = C2745rh.f14749a;
        o22Var.m7944a(cc0.class, c2745rh);
        o22Var.m7944a(C2875uj.class, c2745rh);
        C2793sh c2793sh = C2793sh.f15448a;
        o22Var.m7944a(bc0.class, c2793sh);
        o22Var.m7944a(C2921vj.class, c2793sh);
        C0480bi c0480bi = C0480bi.f1551a;
        o22Var.m7944a(ic0.class, c0480bi);
        o22Var.m7944a(C2369jk.class, c0480bi);
        C3047yh c3047yh = C3047yh.f19668a;
        o22Var.m7944a(gc0.class, c3047yh);
        o22Var.m7944a(C1533hk.class, c3047yh);
        C2564nh c2564nh = C2564nh.f11154a;
        o22Var.m7944a(yb0.class, c2564nh);
        o22Var.m7944a(C2748rj.class, c2564nh);
        C1389ei c1389ei = C1389ei.f4411a;
        o22Var.m7944a(mc0.class, c1389ei);
        o22Var.m7944a(C2612ok.class, c1389ei);
        C1442fi c1442fi = C1442fi.f5060a;
        o22Var.m7944a(oc0.class, c1442fi);
        o22Var.m7944a(C2706qk.class, c1442fi);
        C1531hi c1531hi = C1531hi.f6620a;
        o22Var.m7944a(pc0.class, c1531hi);
        o22Var.m7944a(C2749rk.class, c1531hi);
        C2416ki c2416ki = C2416ki.f9244a;
        o22Var.m7944a(sc0.class, c2416ki);
        o22Var.m7944a(C2922vk.class, c2416ki);
        C1571ii c1571ii = C1571ii.f7227a;
        o22Var.m7944a(rc0.class, c1571ii);
        o22Var.m7944a(C2837tk.class, c1571ii);
        C2367ji c2367ji = C2367ji.f8458a;
        o22Var.m7944a(qc0.class, c2367ji);
        o22Var.m7944a(C2876uk.class, c2367ji);
        C2660ph c2660ph = C2660ph.f13434a;
        o22Var.m7944a(ac0.class, c2660ph);
        o22Var.m7944a(C2795sj.class, c2660ph);
        C2703qh c2703qh = C2703qh.f14150a;
        o22Var.m7944a(zb0.class, c2703qh);
        o22Var.m7944a(C2836tj.class, c2703qh);
        o22Var.f11554d = true;
        f20426a = new kl5(o22Var, 16);
    }

    /* JADX INFO: renamed from: a */
    public static C2526mk m11939a(JsonReader jsonReader) throws IOException {
        C2472lk c2472lk = new C2472lk();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "offset":
                    c2472lk.f10002d = jsonReader.nextLong();
                    c2472lk.f10004f = (byte) (c2472lk.f10004f | 2);
                    break;
                case "symbol":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        C0522cg.m1954n("Null symbol");
                        return null;
                    }
                    c2472lk.f10000b = strNextString;
                    break;
                    break;
                case "pc":
                    c2472lk.f9999a = jsonReader.nextLong();
                    c2472lk.f10004f = (byte) (c2472lk.f10004f | 1);
                    break;
                case "file":
                    c2472lk.f10001c = jsonReader.nextString();
                    break;
                case "importance":
                    c2472lk.f10003e = jsonReader.nextInt();
                    c2472lk.f10004f = (byte) (c2472lk.f10004f | 4);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return c2472lk.m7259a();
    }

    /* JADX INFO: renamed from: b */
    public static C2748rj m11940b(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        String strNextString = null;
        String strNextString2 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals(Constants.KEY)) {
                strNextString = jsonReader.nextString();
                if (strNextString == null) {
                    C0522cg.m1954n("Null key");
                    return null;
                }
            } else if (strNextName.equals("value")) {
                strNextString2 = jsonReader.nextString();
                if (strNextString2 == null) {
                    C0522cg.m1954n("Null value");
                    return null;
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (strNextString != null && strNextString2 != null) {
            return new C2748rj(strNextString, strNextString2);
        }
        StringBuilder sb = new StringBuilder();
        if (strNextString == null) {
            sb.append(" key");
        }
        if (strNextString2 == null) {
            sb.append(" value");
        }
        C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb));
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static C2662pj m11941c(JsonReader jsonReader) throws IOException {
        C2611oj c2611oj = new C2611oj();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildIdMappingForArch":
                    c2611oj.f11861i = m11942d(jsonReader, new C0522cg(24));
                    break;
                case "pid":
                    c2611oj.f11853a = jsonReader.nextInt();
                    c2611oj.f11862j = (byte) (c2611oj.f11862j | 1);
                    break;
                case "pss":
                    c2611oj.f11857e = jsonReader.nextLong();
                    c2611oj.f11862j = (byte) (c2611oj.f11862j | 8);
                    break;
                case "rss":
                    c2611oj.f11858f = jsonReader.nextLong();
                    c2611oj.f11862j = (byte) (c2611oj.f11862j | 16);
                    break;
                case "timestamp":
                    c2611oj.f11859g = jsonReader.nextLong();
                    c2611oj.f11862j = (byte) (c2611oj.f11862j | 32);
                    break;
                case "processName":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        C0522cg.m1954n("Null processName");
                        return null;
                    }
                    c2611oj.f11854b = strNextString;
                    break;
                    break;
                case "reasonCode":
                    c2611oj.f11855c = jsonReader.nextInt();
                    c2611oj.f11862j = (byte) (c2611oj.f11862j | 2);
                    break;
                case "traceFile":
                    c2611oj.f11860h = jsonReader.nextString();
                    break;
                case "importance":
                    c2611oj.f11856d = jsonReader.nextInt();
                    c2611oj.f11862j = (byte) (c2611oj.f11862j | 4);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return c2611oj.m8149a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:105:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:13:0x004c  */
    /* JADX WARN: Code duplicated, block: B:193:0x0311  */
    /* JADX WARN: Code duplicated, block: B:60:0x0101  */
    /* JADX INFO: renamed from: d */
    public static List m11942d(JsonReader jsonReader, C0522cg c0522cg) throws IOException {
        Object objM11939a;
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            Object c2705qj = null;
            switch (c0522cg.f2234a) {
                case 24:
                    jsonReader.beginObject();
                    String strNextString = null;
                    String strNextString2 = null;
                    String strNextString3 = null;
                    while (true) {
                        if (jsonReader.hasNext()) {
                            String strNextName = jsonReader.nextName();
                            strNextName.getClass();
                            switch (strNextName) {
                                case "libraryName":
                                    strNextString2 = jsonReader.nextString();
                                    if (strNextString2 != null) {
                                        break;
                                    } else {
                                        C0522cg.m1954n("Null libraryName");
                                        break;
                                    }
                                    break;
                                case "arch":
                                    strNextString = jsonReader.nextString();
                                    if (strNextString != null) {
                                        break;
                                    } else {
                                        C0522cg.m1954n("Null arch");
                                        break;
                                    }
                                    break;
                                case "buildId":
                                    strNextString3 = jsonReader.nextString();
                                    if (strNextString3 != null) {
                                        break;
                                    } else {
                                        C0522cg.m1954n("Null buildId");
                                        break;
                                    }
                                    break;
                                default:
                                    jsonReader.skipValue();
                                    break;
                            }
                        } else {
                            jsonReader.endObject();
                            if (strNextString == null || strNextString2 == null || strNextString3 == null) {
                                StringBuilder sb = new StringBuilder();
                                if (strNextString == null) {
                                    sb.append(" arch");
                                }
                                if (strNextString2 == null) {
                                    sb.append(" libraryName");
                                }
                                if (strNextString3 == null) {
                                    sb.append(" buildId");
                                }
                                C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb));
                            } else {
                                c2705qj = new C2705qj(strNextString, strNextString2, strNextString3);
                            }
                        }
                    }
                    objM11939a = c2705qj;
                    break;
                case 25:
                    jsonReader.beginObject();
                    String strNextString4 = null;
                    byte[] bArrDecode = null;
                    while (true) {
                        if (jsonReader.hasNext()) {
                            String strNextName2 = jsonReader.nextName();
                            strNextName2.getClass();
                            if (strNextName2.equals(ContentDisposition.Parameters.FileName)) {
                                strNextString4 = jsonReader.nextString();
                                if (strNextString4 == null) {
                                    C0522cg.m1954n("Null filename");
                                }
                            } else if (strNextName2.equals("contents")) {
                                bArrDecode = Base64.decode(jsonReader.nextString(), 2);
                                if (bArrDecode == null) {
                                    C0522cg.m1954n("Null contents");
                                }
                            } else {
                                jsonReader.skipValue();
                            }
                        } else {
                            jsonReader.endObject();
                            if (strNextString4 == null || bArrDecode == null) {
                                StringBuilder sb2 = new StringBuilder();
                                if (strNextString4 == null) {
                                    sb2.append(" filename");
                                }
                                if (bArrDecode == null) {
                                    sb2.append(" contents");
                                }
                                C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb2));
                            } else {
                                c2705qj = new C2836tj(strNextString4, bArrDecode);
                            }
                        }
                    }
                    objM11939a = c2705qj;
                    break;
                case 26:
                    C2796sk c2796sk = new C2796sk();
                    jsonReader.beginObject();
                    while (true) {
                        if (jsonReader.hasNext()) {
                            String strNextName3 = jsonReader.nextName();
                            strNextName3.getClass();
                            switch (strNextName3) {
                                case "parameterKey":
                                    String strNextString5 = jsonReader.nextString();
                                    if (strNextString5 != null) {
                                        c2796sk.f15494b = strNextString5;
                                        break;
                                    } else {
                                        C0522cg.m1954n("Null parameterKey");
                                        break;
                                    }
                                    break;
                                case "templateVersion":
                                    c2796sk.f15496d = jsonReader.nextLong();
                                    c2796sk.f15497e = (byte) (c2796sk.f15497e | 1);
                                    break;
                                case "rolloutVariant":
                                    jsonReader.beginObject();
                                    String strNextString6 = null;
                                    String strNextString7 = null;
                                    while (true) {
                                        if (!jsonReader.hasNext()) {
                                            jsonReader.endObject();
                                            if (strNextString6 == null || strNextString7 == null) {
                                                StringBuilder sb3 = new StringBuilder();
                                                if (strNextString6 == null) {
                                                    sb3.append(" rolloutId");
                                                }
                                                if (strNextString7 == null) {
                                                    sb3.append(" variantId");
                                                }
                                                C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb3));
                                            } else {
                                                c2796sk.f15493a = new C2876uk(strNextString6, strNextString7);
                                            }
                                            break;
                                        } else {
                                            String strNextName4 = jsonReader.nextName();
                                            strNextName4.getClass();
                                            if (strNextName4.equals("variantId")) {
                                                strNextString7 = jsonReader.nextString();
                                                if (strNextString7 == null) {
                                                    C0522cg.m1954n("Null variantId");
                                                    break;
                                                }
                                            } else if (strNextName4.equals("rolloutId")) {
                                                strNextString6 = jsonReader.nextString();
                                                if (strNextString6 == null) {
                                                    C0522cg.m1954n("Null rolloutId");
                                                    break;
                                                }
                                            } else {
                                                jsonReader.skipValue();
                                            }
                                        }
                                    }
                                    break;
                                case "parameterValue":
                                    String strNextString8 = jsonReader.nextString();
                                    if (strNextString8 != null) {
                                        c2796sk.f15495c = strNextString8;
                                        break;
                                    } else {
                                        C0522cg.m1954n("Null parameterValue");
                                        break;
                                    }
                                    break;
                                default:
                                    jsonReader.skipValue();
                                    break;
                            }
                        } else {
                            jsonReader.endObject();
                            c2705qj = c2796sk.m9852a();
                        }
                    }
                    objM11939a = c2705qj;
                    break;
                case 27:
                    jsonReader.beginObject();
                    byte b = 0;
                    int iNextInt = 0;
                    String strNextString9 = null;
                    List listM11942d = null;
                    while (true) {
                        if (jsonReader.hasNext()) {
                            String strNextName5 = jsonReader.nextName();
                            strNextName5.getClass();
                            switch (strNextName5) {
                                case "frames":
                                    listM11942d = m11942d(jsonReader, new C0522cg(29));
                                    if (listM11942d != null) {
                                        break;
                                    } else {
                                        C0522cg.m1954n("Null frames");
                                        break;
                                    }
                                    break;
                                case "name":
                                    strNextString9 = jsonReader.nextString();
                                    if (strNextString9 == null) {
                                        C0522cg.m1954n("Null name");
                                        break;
                                    }
                                    break;
                                case "importance":
                                    iNextInt = jsonReader.nextInt();
                                    b = (byte) (b | 1);
                                    break;
                                default:
                                    jsonReader.skipValue();
                                    break;
                            }
                        } else {
                            jsonReader.endObject();
                            if (b != 1 || strNextString9 == null || listM11942d == null) {
                                StringBuilder sb4 = new StringBuilder();
                                if (strNextString9 == null) {
                                    sb4.append(" name");
                                }
                                if ((b & 1) == 0) {
                                    sb4.append(" importance");
                                }
                                if (listM11942d == null) {
                                    sb4.append(" frames");
                                }
                                C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb4));
                            } else {
                                c2705qj = new C2418kk(strNextString9, iNextInt, listM11942d);
                            }
                        }
                    }
                    objM11939a = c2705qj;
                    break;
                case 28:
                    jsonReader.beginObject();
                    byte b2 = 0;
                    String strNextString10 = null;
                    String str = null;
                    long jNextLong = 0;
                    long jNextLong2 = 0;
                    while (true) {
                        if (jsonReader.hasNext()) {
                            String strNextName6 = jsonReader.nextName();
                            strNextName6.getClass();
                            switch (strNextName6) {
                                case "name":
                                    strNextString10 = jsonReader.nextString();
                                    if (strNextString10 != null) {
                                        break;
                                    } else {
                                        C0522cg.m1954n("Null name");
                                        break;
                                    }
                                    break;
                                case "size":
                                    b2 = (byte) (b2 | 2);
                                    jNextLong2 = jsonReader.nextLong();
                                    break;
                                case "uuid":
                                    str = new String(Base64.decode(jsonReader.nextString(), 2), xc0.f18886a);
                                    break;
                                case "baseAddress":
                                    b2 = (byte) (b2 | 1);
                                    jNextLong = jsonReader.nextLong();
                                    break;
                                default:
                                    jsonReader.skipValue();
                                    break;
                            }
                        } else {
                            jsonReader.endObject();
                            if (b2 != 3 || strNextString10 == null) {
                                StringBuilder sb5 = new StringBuilder();
                                if ((b2 & 1) == 0) {
                                    sb5.append(" baseAddress");
                                }
                                if ((b2 & 2) == 0) {
                                    sb5.append(" size");
                                }
                                if (strNextString10 == null) {
                                    sb5.append(" name");
                                }
                                C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb5));
                            } else {
                                c2705qj = new C1533hk(jNextLong, jNextLong2, strNextString10, str);
                            }
                        }
                    }
                    objM11939a = c2705qj;
                    break;
                default:
                    objM11939a = m11939a(jsonReader);
                    break;
            }
            arrayList.add(objM11939a);
        }
        jsonReader.endArray();
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:111:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:162:0x0260  */
    /* JADX WARN: Code duplicated, block: B:247:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r22v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [hc0] */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r23v7 */
    /* JADX WARN: Type inference failed for: r23v8 */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1, types: [xb0] */
    /* JADX WARN: Type inference failed for: r24v2, types: [pj] */
    /* JADX WARN: Type inference failed for: r24v3 */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1, types: [cc0] */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1, types: [jk] */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r27v4 */
    /* JADX WARN: Type inference failed for: r27v5 */
    /* JADX WARN: Type inference failed for: r27v6 */
    /* JADX WARN: Type inference failed for: r27v7 */
    /* JADX WARN: Type inference failed for: r27v8 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX INFO: renamed from: e */
    public static C1318dk m11943e(JsonReader jsonReader) throws IOException {
        byte b;
        C0526ck c0526ck = new C0526ck();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "device":
                    b = 0;
                    break;
                case "rollouts":
                    b = 1;
                    break;
                case "app":
                    b = 2;
                    break;
                case "log":
                    b = 3;
                    break;
                case "type":
                    b = 4;
                    break;
                case "timestamp":
                    b = 5;
                    break;
                default:
                    b = -1;
                    break;
            }
            C1318dk c1318dk = null;
            switch (b) {
                case 0:
                    C2663pk c2663pk = new C2663pk();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        switch (strNextName2) {
                            case "batteryLevel":
                                c2663pk.f13502a = Double.valueOf(jsonReader.nextDouble());
                                break;
                            case "batteryVelocity":
                                c2663pk.f13503b = jsonReader.nextInt();
                                c2663pk.f13508g = (byte) (c2663pk.f13508g | 1);
                                break;
                            case "orientation":
                                c2663pk.f13505d = jsonReader.nextInt();
                                c2663pk.f13508g = (byte) (c2663pk.f13508g | 4);
                                break;
                            case "diskUsed":
                                c2663pk.f13507f = jsonReader.nextLong();
                                c2663pk.f13508g = (byte) (c2663pk.f13508g | 16);
                                break;
                            case "ramUsed":
                                c2663pk.f13506e = jsonReader.nextLong();
                                c2663pk.f13508g = (byte) (c2663pk.f13508g | 8);
                                break;
                            case "proximityOn":
                                c2663pk.f13504c = jsonReader.nextBoolean();
                                c2663pk.f13508g = (byte) (c2663pk.f13508g | 2);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    c0526ck.f2315d = c2663pk.m8910a();
                    break;
                case 1:
                    jsonReader.beginObject();
                    List listM11942d = null;
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        strNextName3.getClass();
                        if (strNextName3.equals("assignments")) {
                            listM11942d = m11942d(jsonReader, new C0522cg(26));
                            if (listM11942d == null) {
                                C0522cg.m1954n("Null rolloutAssignments");
                                return null;
                            }
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (listM11942d == null) {
                        C0522cg.m1953m("Missing required properties: rolloutAssignments");
                        return null;
                    }
                    c0526ck.f2317f = new C2922vk(listM11942d);
                    break;
                    break;
                case 2:
                    jsonReader.beginObject();
                    C1484gk c1484gk = null;
                    List listUnmodifiableList = null;
                    List listUnmodifiableList2 = null;
                    Boolean boolValueOf = null;
                    C2612ok c2612okM11945g = null;
                    List listUnmodifiableList3 = null;
                    boolean z = false;
                    int iNextInt = 0;
                    while (true) {
                        C1318dk c1318dk2 = c1318dk;
                        if (!jsonReader.hasNext()) {
                            jsonReader.endObject();
                            if (z && c1484gk != null) {
                                c0526ck.f2314c = new C1444fk(c1484gk, listUnmodifiableList, listUnmodifiableList2, boolValueOf, c2612okM11945g, listUnmodifiableList3, iNextInt);
                                break;
                            }
                            StringBuilder sb = new StringBuilder();
                            if (c1484gk == null) {
                                sb.append(" execution");
                            }
                            if (!z) {
                                sb.append(" uiOrientation");
                            }
                            C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb));
                            return c1318dk2;
                        }
                        String strNextName4 = jsonReader.nextName();
                        strNextName4.getClass();
                        switch (strNextName4) {
                            case "appProcessDetails":
                                ArrayList arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList.add(m11945g(jsonReader));
                                }
                                jsonReader.endArray();
                                listUnmodifiableList3 = Collections.unmodifiableList(arrayList);
                                c1318dk = c1318dk2;
                                break;
                            case "background":
                                boolValueOf = Boolean.valueOf(jsonReader.nextBoolean());
                                c1318dk = c1318dk2;
                                break;
                            case "execution":
                                jsonReader.beginObject();
                                ?? M11942d = c1318dk2;
                                ?? M11944f = M11942d;
                                ?? M11941c = M11944f;
                                ?? M11946h = M11941c;
                                ?? c2369jk = M11946h;
                                ?? r27 = c2369jk;
                                while (jsonReader.hasNext()) {
                                    String strNextName5 = jsonReader.nextName();
                                    strNextName5.getClass();
                                    switch (strNextName5) {
                                        case "appExitInfo":
                                            M11941c = m11941c(jsonReader);
                                            break;
                                        case "threads":
                                            M11942d = m11942d(jsonReader, new C0522cg(27));
                                            break;
                                        case "signal":
                                            jsonReader.beginObject();
                                            long jNextLong = 0;
                                            byte b2 = 0;
                                            ?? NextString = c1318dk2;
                                            ?? NextString2 = NextString;
                                            while (jsonReader.hasNext()) {
                                                String strNextName6 = jsonReader.nextName();
                                                strNextName6.getClass();
                                                switch (strNextName6) {
                                                    case "address":
                                                        b2 = (byte) (b2 | 1);
                                                        jNextLong = jsonReader.nextLong();
                                                        break;
                                                    case "code":
                                                        NextString2 = jsonReader.nextString();
                                                        if (NextString2 == 0) {
                                                            C0522cg.m1954n("Null code");
                                                            return c1318dk2;
                                                        }
                                                        break;
                                                        break;
                                                    case "name":
                                                        NextString = jsonReader.nextString();
                                                        if (NextString == 0) {
                                                            C0522cg.m1954n("Null name");
                                                            return c1318dk2;
                                                        }
                                                        break;
                                                        break;
                                                    default:
                                                        jsonReader.skipValue();
                                                        break;
                                                }
                                            }
                                            jsonReader.endObject();
                                            if (b2 == 1 && NextString != 0 && NextString2 != 0) {
                                                c2369jk = new C2369jk(jNextLong, NextString, NextString2);
                                                break;
                                            } else {
                                                StringBuilder sb2 = new StringBuilder();
                                                if (NextString == 0) {
                                                    sb2.append(" name");
                                                }
                                                if (NextString2 == 0) {
                                                    sb2.append(" code");
                                                }
                                                if ((b2 & 1) == 0) {
                                                    sb2.append(" address");
                                                }
                                                C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb2));
                                                return c1318dk2;
                                            }
                                            break;
                                        case "binaries":
                                            List listM11942d2 = m11942d(jsonReader, new C0522cg(28));
                                            M11944f = M11944f;
                                            M11946h = M11946h;
                                            r27 = listM11942d2;
                                            if (listM11942d2 == null) {
                                                C0522cg.m1954n("Null binaries");
                                                return c1318dk2;
                                            }
                                            break;
                                        case "profilingManagerInfo":
                                            M11944f = M11944f;
                                            M11946h = m11946h(jsonReader);
                                            r27 = r27;
                                            break;
                                        case "exception":
                                            M11944f = m11944f(jsonReader);
                                            M11946h = M11946h;
                                            r27 = r27;
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            M11944f = M11944f;
                                            M11946h = M11946h;
                                            r27 = r27;
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                if (c2369jk != 0 && r27 != 0) {
                                    c1484gk = new C1484gk(M11942d, M11944f, M11941c, M11946h, c2369jk, r27);
                                    c1318dk = c1318dk2;
                                    break;
                                } else {
                                    StringBuilder sb3 = new StringBuilder();
                                    if (c2369jk == 0) {
                                        sb3.append(" signal");
                                    }
                                    if (r27 == 0) {
                                        sb3.append(" binaries");
                                    }
                                    C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb3));
                                    return c1318dk2;
                                }
                                break;
                            case "internalKeys":
                                ArrayList arrayList2 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList2.add(m11940b(jsonReader));
                                }
                                jsonReader.endArray();
                                listUnmodifiableList2 = Collections.unmodifiableList(arrayList2);
                                c1318dk = c1318dk2;
                                break;
                            case "customAttributes":
                                ArrayList arrayList3 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList3.add(m11940b(jsonReader));
                                }
                                jsonReader.endArray();
                                listUnmodifiableList = Collections.unmodifiableList(arrayList3);
                                c1318dk = c1318dk2;
                                break;
                            case "uiOrientation":
                                iNextInt = jsonReader.nextInt();
                                z = true;
                                c1318dk = c1318dk2;
                                break;
                            case "currentProcessDetails":
                                c2612okM11945g = m11945g(jsonReader);
                                c1318dk = c1318dk2;
                                break;
                            default:
                                jsonReader.skipValue();
                                c1318dk = c1318dk2;
                                break;
                        }
                    }
                    break;
                case 3:
                    jsonReader.beginObject();
                    String strNextString = null;
                    while (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals("content")) {
                            strNextString = jsonReader.nextString();
                            if (strNextString == null) {
                                C0522cg.m1954n("Null content");
                                return null;
                            }
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (strNextString == null) {
                        C0522cg.m1953m("Missing required properties: content");
                        return null;
                    }
                    c0526ck.f2316e = new C2749rk(strNextString);
                    break;
                    break;
                case 4:
                    String strNextString2 = jsonReader.nextString();
                    if (strNextString2 == null) {
                        C0522cg.m1954n("Null type");
                        return null;
                    }
                    c0526ck.f2313b = strNextString2;
                    break;
                    break;
                case 5:
                    c0526ck.f2312a = jsonReader.nextLong();
                    c0526ck.f2318g = (byte) (c0526ck.f2318g | 1);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return c0526ck.m1985a();
    }

    /* JADX INFO: renamed from: f */
    public static C1573ik m11944f(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        byte b = 0;
        int iNextInt = 0;
        String strNextString = null;
        String strNextString2 = null;
        List listM11942d = null;
        C1573ik c1573ikM11944f = null;
        while (true) {
            if (!jsonReader.hasNext()) {
                jsonReader.endObject();
                if (b == 1 && strNextString != null && listM11942d != null) {
                    return new C1573ik(strNextString, strNextString2, listM11942d, c1573ikM11944f, iNextInt);
                }
                StringBuilder sb = new StringBuilder();
                if (strNextString == null) {
                    sb.append(" type");
                }
                if (listM11942d == null) {
                    sb.append(" frames");
                }
                if ((b & 1) == 0) {
                    sb.append(" overflowCount");
                }
                C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb));
                return null;
            }
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    listM11942d = m11942d(jsonReader, new C0522cg(29));
                    if (listM11942d == null) {
                        C0522cg.m1954n("Null frames");
                        return null;
                    }
                    break;
                    break;
                case "reason":
                    strNextString2 = jsonReader.nextString();
                    break;
                case "type":
                    strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        C0522cg.m1954n("Null type");
                        return null;
                    }
                    break;
                    break;
                case "causedBy":
                    c1573ikM11944f = m11944f(jsonReader);
                    break;
                case "overflowCount":
                    iNextInt = jsonReader.nextInt();
                    b = (byte) (b | 1);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static C2612ok m11945g(JsonReader jsonReader) throws IOException {
        C2567nk c2567nk = new C2567nk();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "pid":
                    c2567nk.f11205b = jsonReader.nextInt();
                    c2567nk.f11208e = (byte) (c2567nk.f11208e | 1);
                    break;
                case "processName":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        C0522cg.m1954n("Null processName");
                        return null;
                    }
                    c2567nk.f11204a = strNextString;
                    break;
                    break;
                case "defaultProcess":
                    c2567nk.f11207d = jsonReader.nextBoolean();
                    c2567nk.f11208e = (byte) (c2567nk.f11208e | 4);
                    break;
                case "importance":
                    c2567nk.f11206c = jsonReader.nextInt();
                    c2567nk.f11208e = (byte) (c2567nk.f11208e | 2);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return c2567nk.m7761a();
    }

    /* JADX INFO: renamed from: h */
    public static C2875uj m11946h(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        C2921vj c2921vj = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("profilingTrigger")) {
                jsonReader.beginObject();
                boolean z = false;
                int iNextInt = 0;
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    strNextName2.getClass();
                    if (strNextName2.equals("trigger")) {
                        iNextInt = jsonReader.nextInt();
                        z = true;
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (!z) {
                    C0522cg.m1953m("Missing required properties: trigger");
                    return null;
                }
                c2921vj = new C2921vj(iNextInt);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (c2921vj != null) {
            return new C2875uj(c2921vj);
        }
        C0522cg.m1953m("Missing required properties: profilingTrigger");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:170:0x0256  */
    /* JADX INFO: renamed from: i */
    public static C2525mj m11947i(JsonReader jsonReader) throws IOException {
        byte b;
        Charset charset = xc0.f18886a;
        C2471lj c2471lj = new C2471lj();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "ndkPayload":
                    jsonReader.beginObject();
                    List listM11942d = null;
                    String strNextString = null;
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        if (strNextName2.equals("files")) {
                            listM11942d = m11942d(jsonReader, new C0522cg(25));
                            if (listM11942d == null) {
                                C0522cg.m1954n("Null files");
                                return null;
                            }
                        } else if (strNextName2.equals("orgId")) {
                            strNextString = jsonReader.nextString();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (listM11942d == null) {
                        C0522cg.m1953m("Missing required properties: files");
                        return null;
                    }
                    c2471lj.f9971k = new C2795sj(listM11942d, strNextString);
                    continue;
                    break;
                    break;
                case "sdkVersion":
                    String strNextString2 = jsonReader.nextString();
                    if (strNextString2 == null) {
                        C0522cg.m1954n("Null sdkVersion");
                        return null;
                    }
                    c2471lj.f9961a = strNextString2;
                    break;
                    break;
                case "appQualitySessionId":
                    c2471lj.f9967g = jsonReader.nextString();
                    break;
                case "appExitInfo":
                    c2471lj.f9972l = m11941c(jsonReader);
                    break;
                case "buildVersion":
                    String strNextString3 = jsonReader.nextString();
                    if (strNextString3 == null) {
                        C0522cg.m1954n("Null buildVersion");
                        return null;
                    }
                    c2471lj.f9968h = strNextString3;
                    break;
                    break;
                case "firebaseAuthenticationToken":
                    c2471lj.f9966f = jsonReader.nextString();
                    break;
                case "gmpAppId":
                    String strNextString4 = jsonReader.nextString();
                    if (strNextString4 == null) {
                        C0522cg.m1954n("Null gmpAppId");
                        return null;
                    }
                    c2471lj.f9962b = strNextString4;
                    break;
                    break;
                case "installationUuid":
                    String strNextString5 = jsonReader.nextString();
                    if (strNextString5 == null) {
                        C0522cg.m1954n("Null installationUuid");
                        return null;
                    }
                    c2471lj.f9964d = strNextString5;
                    break;
                    break;
                case "firebaseInstallationId":
                    c2471lj.f9965e = jsonReader.nextString();
                    break;
                case "platform":
                    c2471lj.f9963c = jsonReader.nextInt();
                    c2471lj.f9973m = (byte) (c2471lj.f9973m | 1);
                    break;
                case "displayVersion":
                    String strNextString6 = jsonReader.nextString();
                    if (strNextString6 == null) {
                        C0522cg.m1954n("Null displayVersion");
                        return null;
                    }
                    c2471lj.f9969i = strNextString6;
                    break;
                    break;
                case "session":
                    C2962wj c2962wj = new C2962wj();
                    c2962wj.f18379f = false;
                    c2962wj.f18386m = (byte) (c2962wj.f18386m | 2);
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        strNextName3.getClass();
                        switch (strNextName3) {
                            case "startedAt":
                                c2962wj.f18377d = jsonReader.nextLong();
                                c2962wj.f18386m = (byte) (c2962wj.f18386m | 1);
                                break;
                            case "appQualitySessionId":
                                c2962wj.f18376c = jsonReader.nextString();
                                break;
                            case "identifier":
                                c2962wj.f18375b = new String(Base64.decode(jsonReader.nextString(), 2), xc0.f18886a);
                                break;
                            case "endedAt":
                                c2962wj.f18378e = Long.valueOf(jsonReader.nextLong());
                                break;
                            case "device":
                                C0037ak c0037ak = new C0037ak();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName4 = jsonReader.nextName();
                                    strNextName4.getClass();
                                    switch (strNextName4) {
                                        case "simulator":
                                            c0037ak.f403f = jsonReader.nextBoolean();
                                            c0037ak.f407j = (byte) (c0037ak.f407j | 16);
                                            break;
                                        case "manufacturer":
                                            String strNextString7 = jsonReader.nextString();
                                            if (strNextString7 == null) {
                                                C0522cg.m1954n("Null manufacturer");
                                                return null;
                                            }
                                            c0037ak.f405h = strNextString7;
                                            break;
                                            break;
                                        case "ram":
                                            c0037ak.f401d = jsonReader.nextLong();
                                            c0037ak.f407j = (byte) (c0037ak.f407j | 4);
                                            break;
                                        case "arch":
                                            c0037ak.f398a = jsonReader.nextInt();
                                            c0037ak.f407j = (byte) (c0037ak.f407j | 1);
                                            break;
                                        case "diskSpace":
                                            c0037ak.f402e = jsonReader.nextLong();
                                            c0037ak.f407j = (byte) (c0037ak.f407j | 8);
                                            break;
                                        case "cores":
                                            c0037ak.f400c = jsonReader.nextInt();
                                            c0037ak.f407j = (byte) (c0037ak.f407j | 2);
                                            break;
                                        case "model":
                                            String strNextString8 = jsonReader.nextString();
                                            if (strNextString8 == null) {
                                                C0522cg.m1954n("Null model");
                                                return null;
                                            }
                                            c0037ak.f399b = strNextString8;
                                            break;
                                            break;
                                        case "state":
                                            c0037ak.f404g = jsonReader.nextInt();
                                            c0037ak.f407j = (byte) (c0037ak.f407j | 32);
                                            break;
                                        case "modelClass":
                                            String strNextString9 = jsonReader.nextString();
                                            if (strNextString9 == null) {
                                                C0522cg.m1954n("Null modelClass");
                                                return null;
                                            }
                                            c0037ak.f406i = strNextString9;
                                            break;
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                c2962wj.f18383j = c0037ak.m393a();
                                break;
                            case "events":
                                ArrayList arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList.add(m11943e(jsonReader));
                                }
                                jsonReader.endArray();
                                c2962wj.f18384k = Collections.unmodifiableList(arrayList);
                                break;
                            case "os":
                                C2964wk c2964wk = new C2964wk();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName5 = jsonReader.nextName();
                                    strNextName5.getClass();
                                    switch (strNextName5) {
                                        case "buildVersion":
                                            String strNextString10 = jsonReader.nextString();
                                            if (strNextString10 == null) {
                                                C0522cg.m1954n("Null buildVersion");
                                                return null;
                                            }
                                            c2964wk.f18414c = strNextString10;
                                            break;
                                            break;
                                        case "jailbroken":
                                            c2964wk.f18415d = jsonReader.nextBoolean();
                                            c2964wk.f18416e = (byte) (c2964wk.f18416e | 2);
                                            break;
                                        case "version":
                                            String strNextString11 = jsonReader.nextString();
                                            if (strNextString11 == null) {
                                                C0522cg.m1954n("Null version");
                                                return null;
                                            }
                                            c2964wk.f18413b = strNextString11;
                                            break;
                                            break;
                                        case "platform":
                                            c2964wk.f18412a = jsonReader.nextInt();
                                            c2964wk.f18416e = (byte) (c2964wk.f18416e | 1);
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                c2962wj.f18382i = c2964wk.m11047a();
                                break;
                            case "app":
                                jsonReader.beginObject();
                                String strNextString12 = null;
                                String strNextString13 = null;
                                String strNextString14 = null;
                                String strNextString15 = null;
                                String strNextString16 = null;
                                String strNextString17 = null;
                                while (jsonReader.hasNext()) {
                                    String strNextName6 = jsonReader.nextName();
                                    strNextName6.getClass();
                                    switch (strNextName6.hashCode()) {
                                        case -1618432855:
                                            if (!strNextName6.equals(Constants.IDENTIFIER)) {
                                                b = -1;
                                            } else {
                                                b = 0;
                                            }
                                            break;
                                        case -519438642:
                                            if (!strNextName6.equals("developmentPlatform")) {
                                                b = -1;
                                            } else {
                                                b = 1;
                                            }
                                            break;
                                        case 213652010:
                                            if (!strNextName6.equals("developmentPlatformVersion")) {
                                                b = -1;
                                            } else {
                                                b = 2;
                                            }
                                            break;
                                        case 351608024:
                                            b = !strNextName6.equals("version") ? (byte) -1 : (byte) 3;
                                            break;
                                        case 719853845:
                                            b = !strNextName6.equals("installationUuid") ? (byte) -1 : (byte) 4;
                                            break;
                                        case 1975623094:
                                            b = !strNextName6.equals("displayVersion") ? (byte) -1 : (byte) 5;
                                            break;
                                        default:
                                            b = -1;
                                            break;
                                    }
                                    switch (b) {
                                        case 0:
                                            strNextString17 = jsonReader.nextString();
                                            if (strNextString17 == null) {
                                                C0522cg.m1954n("Null identifier");
                                                return null;
                                            }
                                            break;
                                            break;
                                        case 1:
                                            strNextString15 = jsonReader.nextString();
                                            break;
                                        case 2:
                                            strNextString16 = jsonReader.nextString();
                                            break;
                                        case 3:
                                            strNextString12 = jsonReader.nextString();
                                            if (strNextString12 == null) {
                                                C0522cg.m1954n("Null version");
                                                return null;
                                            }
                                            break;
                                            break;
                                        case 4:
                                            strNextString14 = jsonReader.nextString();
                                            break;
                                        case 5:
                                            strNextString13 = jsonReader.nextString();
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                if (strNextString17 != null && strNextString12 != null) {
                                    c2962wj.f18380g = new C3049yj(strNextString17, strNextString12, strNextString13, strNextString14, strNextString15, strNextString16);
                                    break;
                                } else {
                                    StringBuilder sb = new StringBuilder();
                                    if (strNextString17 == null) {
                                        sb.append(" identifier");
                                    }
                                    if (strNextString12 == null) {
                                        sb.append(" version");
                                    }
                                    C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb));
                                    return null;
                                }
                                break;
                            case "user":
                                jsonReader.beginObject();
                                String strNextString18 = null;
                                while (jsonReader.hasNext()) {
                                    if (jsonReader.nextName().equals(Constants.IDENTIFIER)) {
                                        strNextString18 = jsonReader.nextString();
                                        if (strNextString18 == null) {
                                            C0522cg.m1954n("Null identifier");
                                            return null;
                                        }
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                                if (strNextString18 == null) {
                                    C0522cg.m1953m("Missing required properties: identifier");
                                    return null;
                                }
                                c2962wj.f18381h = new C3050yk(strNextString18);
                                break;
                                break;
                            case "generator":
                                String strNextString19 = jsonReader.nextString();
                                if (strNextString19 == null) {
                                    C0522cg.m1954n("Null generator");
                                    return null;
                                }
                                c2962wj.f18374a = strNextString19;
                                break;
                                break;
                            case "crashed":
                                c2962wj.f18379f = jsonReader.nextBoolean();
                                c2962wj.f18386m = (byte) (c2962wj.f18386m | 2);
                                break;
                            case "generatorType":
                                c2962wj.f18385l = jsonReader.nextInt();
                                c2962wj.f18386m = (byte) (c2962wj.f18386m | 4);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    c2471lj.f9970j = c2962wj.m11026a();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return c2471lj.m7247a();
    }

    /* JADX INFO: renamed from: j */
    public static C2525mj m11948j(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                C2525mj c2525mjM11947i = m11947i(jsonReader);
                jsonReader.close();
                return c2525mjM11947i;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }
}
