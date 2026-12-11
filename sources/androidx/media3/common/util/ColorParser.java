package androidx.media3.common.util;

import android.graphics.Color;
import android.text.TextUtils;
import io.ktor.sse.ServerSentEventKt;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p000.AbstractC3062yw;
import p000.a73;
import p000.ba0;
import p000.jd1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ColorParser {
    private static final Map<String, Integer> COLOR_MAP;
    private static final String RGB = "rgb";
    private static final String RGBA = "rgba";
    private static final Pattern RGB_PATTERN = Pattern.compile("^rgb\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
    private static final Pattern RGBA_PATTERN_INT_ALPHA = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
    private static final Pattern RGBA_PATTERN_FLOAT_ALPHA = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d*\\.?\\d*?)\\)$");

    static {
        HashMap map = new HashMap();
        COLOR_MAP = map;
        ba0.m1385x(-984833, map, "aliceblue", -332841, "antiquewhite");
        map.put("aqua", -16711681);
        map.put("aquamarine", -8388652);
        ba0.m1385x(-983041, map, "azure", -657956, "beige");
        ba0.m1385x(-6972, map, "bisque", -16777216, "black");
        ba0.m1385x(-5171, map, "blanchedalmond", -16776961, "blue");
        ba0.m1385x(-7722014, map, "blueviolet", -5952982, "brown");
        ba0.m1385x(-2180985, map, "burlywood", -10510688, "cadetblue");
        ba0.m1385x(-8388864, map, "chartreuse", -2987746, "chocolate");
        ba0.m1385x(-32944, map, "coral", -10185235, "cornflowerblue");
        ba0.m1385x(-1828, map, "cornsilk", -2354116, "crimson");
        map.put("cyan", -16711681);
        map.put("darkblue", -16777077);
        ba0.m1385x(-16741493, map, "darkcyan", -4684277, "darkgoldenrod");
        map.put("darkgray", -5658199);
        map.put("darkgreen", -16751616);
        map.put("darkgrey", -5658199);
        map.put("darkkhaki", -4343957);
        ba0.m1385x(-7667573, map, "darkmagenta", -11179217, "darkolivegreen");
        ba0.m1385x(-29696, map, "darkorange", -6737204, "darkorchid");
        ba0.m1385x(-7667712, map, "darkred", -1468806, "darksalmon");
        ba0.m1385x(-7357297, map, "darkseagreen", -12042869, "darkslateblue");
        map.put("darkslategray", -13676721);
        map.put("darkslategrey", -13676721);
        map.put("darkturquoise", -16724271);
        map.put("darkviolet", -7077677);
        ba0.m1385x(-60269, map, "deeppink", -16728065, "deepskyblue");
        map.put("dimgray", -9868951);
        map.put("dimgrey", -9868951);
        map.put("dodgerblue", -14774017);
        map.put("firebrick", -5103070);
        ba0.m1385x(-1296, map, "floralwhite", -14513374, "forestgreen");
        map.put("fuchsia", -65281);
        map.put("gainsboro", -2302756);
        ba0.m1385x(-460545, map, "ghostwhite", -10496, "gold");
        map.put("goldenrod", -2448096);
        map.put("gray", -8355712);
        ba0.m1385x(-16744448, map, "green", -5374161, "greenyellow");
        map.put("grey", -8355712);
        map.put("honeydew", -983056);
        ba0.m1385x(-38476, map, "hotpink", -3318692, "indianred");
        ba0.m1385x(-11861886, map, "indigo", -16, "ivory");
        ba0.m1385x(-989556, map, "khaki", -1644806, "lavender");
        ba0.m1385x(-3851, map, "lavenderblush", -8586240, "lawngreen");
        ba0.m1385x(-1331, map, "lemonchiffon", -5383962, "lightblue");
        ba0.m1385x(-1015680, map, "lightcoral", -2031617, "lightcyan");
        map.put("lightgoldenrodyellow", -329006);
        map.put("lightgray", -2894893);
        map.put("lightgreen", -7278960);
        map.put("lightgrey", -2894893);
        ba0.m1385x(-18751, map, "lightpink", -24454, "lightsalmon");
        ba0.m1385x(-14634326, map, "lightseagreen", -7876870, "lightskyblue");
        map.put("lightslategray", -8943463);
        map.put("lightslategrey", -8943463);
        map.put("lightsteelblue", -5192482);
        map.put("lightyellow", -32);
        ba0.m1385x(-16711936, map, "lime", -13447886, "limegreen");
        map.put("linen", -331546);
        map.put("magenta", -65281);
        ba0.m1385x(-8388608, map, "maroon", -10039894, "mediumaquamarine");
        ba0.m1385x(-16777011, map, "mediumblue", -4565549, "mediumorchid");
        ba0.m1385x(-7114533, map, "mediumpurple", -12799119, "mediumseagreen");
        ba0.m1385x(-8689426, map, "mediumslateblue", -16713062, "mediumspringgreen");
        ba0.m1385x(-12004916, map, "mediumturquoise", -3730043, "mediumvioletred");
        ba0.m1385x(-15132304, map, "midnightblue", -655366, "mintcream");
        ba0.m1385x(-6943, map, "mistyrose", -6987, "moccasin");
        ba0.m1385x(-8531, map, "navajowhite", -16777088, "navy");
        ba0.m1385x(-133658, map, "oldlace", -8355840, "olive");
        ba0.m1385x(-9728477, map, "olivedrab", -23296, "orange");
        ba0.m1385x(-47872, map, "orangered", -2461482, "orchid");
        ba0.m1385x(-1120086, map, "palegoldenrod", -6751336, "palegreen");
        ba0.m1385x(-5247250, map, "paleturquoise", -2396013, "palevioletred");
        ba0.m1385x(-4139, map, "papayawhip", -9543, "peachpuff");
        ba0.m1385x(-3308225, map, "peru", -16181, "pink");
        ba0.m1385x(-2252579, map, "plum", -5185306, "powderblue");
        ba0.m1385x(-8388480, map, "purple", -10079335, "rebeccapurple");
        ba0.m1385x(-65536, map, "red", -4419697, "rosybrown");
        ba0.m1385x(-12490271, map, "royalblue", -7650029, "saddlebrown");
        ba0.m1385x(-360334, map, "salmon", -744352, "sandybrown");
        ba0.m1385x(-13726889, map, "seagreen", -2578, "seashell");
        ba0.m1385x(-6270419, map, "sienna", -4144960, "silver");
        ba0.m1385x(-7876885, map, "skyblue", -9807155, "slateblue");
        map.put("slategray", -9404272);
        map.put("slategrey", -9404272);
        map.put("snow", -1286);
        map.put("springgreen", -16711809);
        ba0.m1385x(-12156236, map, "steelblue", -2968436, "tan");
        ba0.m1385x(-16744320, map, "teal", -2572328, "thistle");
        ba0.m1385x(-40121, map, "tomato", 0, "transparent");
        ba0.m1385x(-12525360, map, "turquoise", -1146130, "violet");
        ba0.m1385x(-663885, map, "wheat", -1, "white");
        ba0.m1385x(-657931, map, "whitesmoke", -256, "yellow");
        map.put("yellowgreen", -6632142);
    }

    private ColorParser() {
    }

    private static int parseColorInternal(String str, boolean z) {
        int i;
        jd1.m6441n(!TextUtils.isEmpty(str));
        String strReplace = str.replace(ServerSentEventKt.SPACE, "");
        if (strReplace.charAt(0) == '#') {
            int i2 = (int) Long.parseLong(strReplace.substring(1), 16);
            if (strReplace.length() == 7) {
                return (-16777216) | i2;
            }
            if (strReplace.length() == 9) {
                return ((i2 & 255) << 24) | (i2 >>> 8);
            }
            a73.m203n();
            return 0;
        }
        if (strReplace.startsWith(RGBA)) {
            Matcher matcher = (z ? RGBA_PATTERN_FLOAT_ALPHA : RGBA_PATTERN_INT_ALPHA).matcher(strReplace);
            if (matcher.matches()) {
                if (z) {
                    String strGroup = matcher.group(4);
                    strGroup.getClass();
                    i = (int) (Float.parseFloat(strGroup) * 255.0f);
                } else {
                    String strGroup2 = matcher.group(4);
                    strGroup2.getClass();
                    i = Integer.parseInt(strGroup2, 10);
                }
                String strGroup3 = matcher.group(1);
                strGroup3.getClass();
                int i3 = Integer.parseInt(strGroup3, 10);
                String strGroup4 = matcher.group(2);
                strGroup4.getClass();
                int i4 = Integer.parseInt(strGroup4, 10);
                String strGroup5 = matcher.group(3);
                strGroup5.getClass();
                return Color.argb(i, i3, i4, Integer.parseInt(strGroup5, 10));
            }
        } else if (strReplace.startsWith(RGB)) {
            Matcher matcher2 = RGB_PATTERN.matcher(strReplace);
            if (matcher2.matches()) {
                String strGroup6 = matcher2.group(1);
                strGroup6.getClass();
                int i5 = Integer.parseInt(strGroup6, 10);
                String strGroup7 = matcher2.group(2);
                strGroup7.getClass();
                int i6 = Integer.parseInt(strGroup7, 10);
                String strGroup8 = matcher2.group(3);
                strGroup8.getClass();
                return Color.rgb(i5, i6, Integer.parseInt(strGroup8, 10));
            }
        } else {
            Integer num = COLOR_MAP.get(AbstractC3062yw.m11792w(strReplace));
            if (num != null) {
                return num.intValue();
            }
        }
        a73.m203n();
        return 0;
    }

    public static int parseCssColor(String str) {
        return parseColorInternal(str, true);
    }

    public static int parseTtmlColor(String str) {
        return parseColorInternal(str, false);
    }
}
