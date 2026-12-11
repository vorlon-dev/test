package com.zen.music.zenmusic.dsp.core.parser;

import com.zen.music.zenmusic.dsp.core.models.FilterType;
import com.zen.music.zenmusic.dsp.core.models.ParametricEQ;
import com.zen.music.zenmusic.dsp.core.models.ParametricEQBand;
import io.ktor.sse.ServerSentEventKt;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p000.AbstractC3062yw;
import p000.C0522cg;
import p000.C2542my;
import p000.ba0;
import p000.i10;
import p000.n32;
import p000.nh2;
import p000.o74;
import p000.oq4;
import p000.ph2;
import p000.rm3;
import p000.si0;
import p000.u74;
import p000.v74;
import p000.vx5;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ParametricEQParser {
    public static final ParametricEQParser INSTANCE = new ParametricEQParser();

    private ParametricEQParser() {
    }

    private final ParametricEQBand parseFilterLine(String str) {
        FilterType filterType;
        Double value;
        try {
            if (o74.m7975V0(str, "ON", true) && (filterType = parseFilterType(str)) != null && (value = parseValue(str, "Fc", "Hz")) != null) {
                double dDoubleValue = value.doubleValue();
                Double value2 = parseValue(str, "Gain", "dB");
                if (value2 != null) {
                    double dDoubleValue2 = value2.doubleValue();
                    Double value3 = parseValue(str, "Q", null);
                    if (value3 != null) {
                        return new ParametricEQBand(dDoubleValue, dDoubleValue2, value3.doubleValue(), filterType, false, 16, (si0) null);
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private final FilterType parseFilterType(String str) {
        if (o74.m7975V0(str, "LSC", true)) {
            return FilterType.LSC;
        }
        if (o74.m7975V0(str, "HSC", true)) {
            return FilterType.HSC;
        }
        if (o74.m7975V0(str, "PK", true)) {
            return FilterType.PK;
        }
        if (o74.m7975V0(str, "LPQ", true)) {
            return FilterType.LPQ;
        }
        if (o74.m7975V0(str, "HPQ", true)) {
            return FilterType.HPQ;
        }
        return null;
    }

    private final double parsePreamp(String str) {
        String str2;
        Double dM10333G0;
        rm3.Companion.getClass();
        Pattern patternCompile = Pattern.compile("Preamp:\\s*([-+]?\\d+\\.?\\d*)\\s*dB", 66);
        patternCompile.getClass();
        str.getClass();
        Matcher matcher = patternCompile.matcher(str);
        matcher.getClass();
        ph2 ph2VarM10762a = vx5.m10762a(matcher, 0, str);
        if (ph2VarM10762a == null || (str2 = (String) ((nh2) ph2VarM10762a.m8897a()).get(1)) == null || (dM10333G0 = u74.m10333G0(str2)) == null) {
            return 0.0d;
        }
        return dM10333G0.doubleValue();
    }

    private final Double parseValue(String str, String str2, String str3) {
        String str4;
        String strM1375n = ba0.m1375n(str2, "\\s+([-+]?\\d+\\.?\\d*)", str3 != null ? "\\s*".concat(str3) : "");
        rm3.Companion.getClass();
        Pattern patternCompile = Pattern.compile(strM1375n, 66);
        patternCompile.getClass();
        str.getClass();
        Matcher matcher = patternCompile.matcher(str);
        matcher.getClass();
        ph2 ph2VarM10762a = vx5.m10762a(matcher, 0, str);
        if (ph2VarM10762a == null || (str4 = (String) ((nh2) ph2VarM10762a.m8897a()).get(1)) == null) {
            return null;
        }
        return u74.m10333G0(str4);
    }

    public final ParametricEQ parseFile(File file) throws IOException {
        file.getClass();
        if (!file.exists()) {
            C0522cg.m1952l(n32.m7632h("File does not exist: ", file.getAbsolutePath()));
            return null;
        }
        Charset charset = C2542my.f10865b;
        charset.getClass();
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strM8569I = oq4.m8569I(inputStreamReader);
            inputStreamReader.close();
            return parseText(strM8569I);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC3062yw.m11776e(inputStreamReader, th);
                throw th2;
            }
        }
    }

    public final ParametricEQ parseText(String str) {
        str.getClass();
        List listM7990k1 = o74.m7990k1(str);
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = listM7990k1.iterator();
        double preamp = 0.0d;
        while (it.hasNext()) {
            String string = o74.m7974G1((String) it.next()).toString();
            if (string.length() != 0) {
                if (v74.m10604R0(string, "Preamp:", true)) {
                    preamp = parsePreamp(string);
                } else if (v74.m10604R0(string, "Filter", true)) {
                    ParametricEQBand filterLine = parseFilterLine(string);
                    if (filterLine != null) {
                        arrayList.add(filterLine);
                    }
                } else {
                    List listM8001v1 = o74.m8001v1(string, new String[]{ServerSentEventKt.COLON}, 2, 2);
                    if (listM8001v1.size() == 2) {
                        linkedHashMap.put(o74.m7974G1((String) listM8001v1.get(0)).toString(), o74.m7974G1((String) listM8001v1.get(1)).toString());
                    }
                }
            }
        }
        return new ParametricEQ(preamp, arrayList, linkedHashMap);
    }

    public final String toFileFormat(ParametricEQ parametricEQ) {
        parametricEQ.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("Preamp: " + parametricEQ.getPreamp() + " dB");
        sb.append('\n');
        int i = 0;
        for (Object obj : parametricEQ.getBands()) {
            int i2 = i + 1;
            if (i < 0) {
                i10.m4766s0();
                throw null;
            }
            ParametricEQBand parametricEQBand = (ParametricEQBand) obj;
            sb.append("Filter " + i2 + ": ON " + parametricEQBand.getFilterType() + " Fc " + ((int) parametricEQBand.getFrequency()) + " Hz Gain " + parametricEQBand.getGain() + " dB Q " + String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(parametricEQBand.getQ())}, 1)));
            sb.append('\n');
            i = i2;
        }
        return sb.toString();
    }

    public final String toString(ParametricEQ parametricEQ) {
        parametricEQ.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("Preamp: " + parametricEQ.getPreamp() + " dB");
        sb.append('\n');
        int i = 0;
        for (Object obj : parametricEQ.getBands()) {
            int i2 = i + 1;
            if (i < 0) {
                i10.m4766s0();
                throw null;
            }
            ParametricEQBand parametricEQBand = (ParametricEQBand) obj;
            sb.append("Filter " + i2 + ": " + parametricEQBand.getFilterType() + " Fc " + parametricEQBand.getFrequency() + " Hz Gain " + parametricEQBand.getGain() + " dB Q " + parametricEQBand.getQ());
            sb.append('\n');
            i = i2;
        }
        return sb.toString();
    }

    public final List<String> validate(ParametricEQ parametricEQ) {
        parametricEQ.getClass();
        ArrayList arrayList = new ArrayList();
        if (parametricEQ.getPreamp() < -50.0d || parametricEQ.getPreamp() > 50.0d) {
            arrayList.add("Preamp value " + parametricEQ.getPreamp() + " dB is out of range (-50 to +50 dB)");
        }
        if (parametricEQ.getBands().isEmpty()) {
            arrayList.add("EQ profile must have at least one band");
        }
        if (parametricEQ.getBands().size() > 20) {
            arrayList.add("EQ profile has " + parametricEQ.getBands().size() + " bands, maximum is 20");
        }
        int i = 0;
        for (Object obj : parametricEQ.getBands()) {
            int i2 = i + 1;
            if (i < 0) {
                i10.m4766s0();
                throw null;
            }
            ParametricEQBand parametricEQBand = (ParametricEQBand) obj;
            if (parametricEQBand.getFrequency() <= 0.0d || parametricEQBand.getFrequency() > 100000.0d) {
                arrayList.add("Band " + i2 + ": Frequency " + parametricEQBand.getFrequency() + " Hz is out of range (1 to 100000 Hz)");
            }
            if (parametricEQBand.getGain() < -30.0d || parametricEQBand.getGain() > 30.0d) {
                arrayList.add("Band " + i2 + ": Gain " + parametricEQBand.getGain() + " dB is out of range (-30 to +30 dB)");
            }
            if (parametricEQBand.getQ() <= 0.0d || parametricEQBand.getQ() > 20.0d) {
                arrayList.add("Band " + i2 + ": Q factor " + parametricEQBand.getQ() + " is out of range (0.01 to 20)");
            }
            i = i2;
        }
        return arrayList;
    }

    public final ParametricEQ parseFile(String str) {
        str.getClass();
        return parseFile(new File(str));
    }
}
