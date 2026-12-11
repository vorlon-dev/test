package androidx.media3.extractor.text.ttml;

import android.text.TextUtils;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.regex.Pattern;
import p000.AbstractC3062yw;
import p000.bn3;
import p000.n02;
import p000.oq4;
import p000.q65;
import p000.s34;
import p000.wz3;
import p000.xr1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class TextEmphasis {
    public static final int MARK_SHAPE_AUTO = -1;
    public static final int POSITION_OUTSIDE = -2;
    public final int markFill;
    public final int markShape;
    public final int position;
    private static final Pattern WHITESPACE_PATTERN = Pattern.compile("\\s+");
    private static final xr1 SINGLE_STYLE_VALUES = xr1.m11375i(2, TtmlNode.TEXT_EMPHASIS_AUTO, "none");
    private static final xr1 MARK_SHAPE_VALUES = xr1.m11375i(3, TtmlNode.TEXT_EMPHASIS_MARK_DOT, TtmlNode.TEXT_EMPHASIS_MARK_SESAME, TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
    private static final xr1 MARK_FILL_VALUES = xr1.m11375i(2, TtmlNode.TEXT_EMPHASIS_MARK_FILLED, TtmlNode.TEXT_EMPHASIS_MARK_OPEN);
    private static final xr1 POSITION_VALUES = xr1.m11375i(3, TtmlNode.ANNOTATION_POSITION_AFTER, TtmlNode.ANNOTATION_POSITION_BEFORE, TtmlNode.ANNOTATION_POSITION_OUTSIDE);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Position {
    }

    private TextEmphasis(int i, int i2, int i3) {
        this.markShape = i;
        this.markFill = i2;
        this.position = i3;
    }

    public static TextEmphasis parse(String str) {
        xr1 xr1VarM11375i;
        if (str == null) {
            return null;
        }
        String strM11792w = AbstractC3062yw.m11792w(str.trim());
        if (strM11792w.isEmpty()) {
            return null;
        }
        String[] strArrSplit = TextUtils.split(strM11792w, WHITESPACE_PATTERN);
        int length = strArrSplit.length;
        if (length != 0) {
            xr1VarM11375i = length != 1 ? xr1.m11375i(strArrSplit.length, (Object[]) strArrSplit.clone()) : new s34(strArrSplit[0]);
        } else {
            xr1VarM11375i = bn3.f1643y;
        }
        return parseWords(xr1VarM11375i);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:30:0x007b  */
    /* JADX WARN: Code duplicated, block: B:38:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00db  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ef  */
    private static TextEmphasis parseWords(xr1 xr1Var) {
        int i;
        wz3 wz3VarM8612v;
        int i2;
        wz3 wz3VarM8612v2;
        wz3 wz3VarM8612v3;
        String str;
        int iHashCode;
        int i3;
        String str2;
        int iHashCode2;
        String str3;
        int iHashCode3;
        String str4 = (String) q65.m9085m(TtmlNode.ANNOTATION_POSITION_OUTSIDE, oq4.m8612v(POSITION_VALUES, xr1Var));
        int iHashCode4 = str4.hashCode();
        int i4 = 1;
        if (iHashCode4 != -1392885889) {
            if (iHashCode4 != -1106037339) {
                if (iHashCode4 == 92734940 && str4.equals(TtmlNode.ANNOTATION_POSITION_AFTER)) {
                    i = 2;
                }
            } else if (str4.equals(TtmlNode.ANNOTATION_POSITION_OUTSIDE)) {
                i = -2;
            }
            wz3VarM8612v = oq4.m8612v(SINGLE_STYLE_VALUES, xr1Var);
            i2 = -1;
            if (!wz3VarM8612v.isEmpty()) {
                str3 = (String) new n02(wz3VarM8612v).next();
                iHashCode3 = str3.hashCode();
                if (iHashCode3 != 3005871) {
                    str3.equals(TtmlNode.TEXT_EMPHASIS_AUTO);
                } else if (iHashCode3 == 3387192 && str3.equals("none")) {
                    i2 = 0;
                }
                return new TextEmphasis(i2, 0, i);
            }
            wz3VarM8612v2 = oq4.m8612v(MARK_FILL_VALUES, xr1Var);
            wz3VarM8612v3 = oq4.m8612v(MARK_SHAPE_VALUES, xr1Var);
            if (!wz3VarM8612v2.isEmpty() && wz3VarM8612v3.isEmpty()) {
                return new TextEmphasis(-1, 0, i);
            }
            str = (String) q65.m9085m(TtmlNode.TEXT_EMPHASIS_MARK_FILLED, wz3VarM8612v2);
            iHashCode = str.hashCode();
            if (iHashCode != -1274499742) {
                if (iHashCode == 3417674 && str.equals(TtmlNode.TEXT_EMPHASIS_MARK_OPEN)) {
                    i3 = 2;
                }
                str2 = (String) q65.m9085m(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE, wz3VarM8612v3);
                iHashCode2 = str2.hashCode();
                if (iHashCode2 != -1360216880) {
                    str2.equals(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
                } else if (iHashCode2 != -905816648) {
                    if (iHashCode2 == 99657 && str2.equals(TtmlNode.TEXT_EMPHASIS_MARK_DOT)) {
                        i4 = 2;
                    }
                } else if (str2.equals(TtmlNode.TEXT_EMPHASIS_MARK_SESAME)) {
                    i4 = 3;
                }
                return new TextEmphasis(i4, i3, i);
            }
            str.equals(TtmlNode.TEXT_EMPHASIS_MARK_FILLED);
            i3 = 1;
            str2 = (String) q65.m9085m(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE, wz3VarM8612v3);
            iHashCode2 = str2.hashCode();
            if (iHashCode2 != -1360216880) {
                str2.equals(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
            } else if (iHashCode2 != -905816648) {
                if (iHashCode2 == 99657) {
                    i4 = 2;
                }
            } else if (str2.equals(TtmlNode.TEXT_EMPHASIS_MARK_SESAME)) {
                i4 = 3;
            }
            return new TextEmphasis(i4, i3, i);
        }
        str4.equals(TtmlNode.ANNOTATION_POSITION_BEFORE);
        i = 1;
        wz3VarM8612v = oq4.m8612v(SINGLE_STYLE_VALUES, xr1Var);
        i2 = -1;
        if (!wz3VarM8612v.isEmpty()) {
            str3 = (String) new n02(wz3VarM8612v).next();
            iHashCode3 = str3.hashCode();
            if (iHashCode3 != 3005871) {
                str3.equals(TtmlNode.TEXT_EMPHASIS_AUTO);
            } else if (iHashCode3 == 3387192) {
                i2 = 0;
            }
            return new TextEmphasis(i2, 0, i);
        }
        wz3VarM8612v2 = oq4.m8612v(MARK_FILL_VALUES, xr1Var);
        wz3VarM8612v3 = oq4.m8612v(MARK_SHAPE_VALUES, xr1Var);
        if (!wz3VarM8612v2.isEmpty()) {
        }
        str = (String) q65.m9085m(TtmlNode.TEXT_EMPHASIS_MARK_FILLED, wz3VarM8612v2);
        iHashCode = str.hashCode();
        if (iHashCode != -1274499742) {
            if (iHashCode == 3417674) {
                i3 = 2;
            }
            str2 = (String) q65.m9085m(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE, wz3VarM8612v3);
            iHashCode2 = str2.hashCode();
            if (iHashCode2 != -1360216880) {
                str2.equals(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
            } else if (iHashCode2 != -905816648) {
                if (iHashCode2 == 99657) {
                    i4 = 2;
                }
            } else if (str2.equals(TtmlNode.TEXT_EMPHASIS_MARK_SESAME)) {
                i4 = 3;
            }
            return new TextEmphasis(i4, i3, i);
        }
        str.equals(TtmlNode.TEXT_EMPHASIS_MARK_FILLED);
        i3 = 1;
        str2 = (String) q65.m9085m(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE, wz3VarM8612v3);
        iHashCode2 = str2.hashCode();
        if (iHashCode2 != -1360216880) {
            str2.equals(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
        } else if (iHashCode2 != -905816648) {
            if (iHashCode2 == 99657) {
                i4 = 2;
            }
        } else if (str2.equals(TtmlNode.TEXT_EMPHASIS_MARK_SESAME)) {
            i4 = 3;
        }
        return new TextEmphasis(i4, i3, i);
    }
}
