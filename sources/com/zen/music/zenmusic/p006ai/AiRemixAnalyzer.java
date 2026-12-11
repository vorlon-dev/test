package com.zen.music.zenmusic.p006ai;

import ai.onnxruntime.NodeInfo;
import ai.onnxruntime.OnnxTensor;
import ai.onnxruntime.OnnxTensorLike;
import ai.onnxruntime.OrtEnvironment;
import ai.onnxruntime.OrtSession;
import ai.onnxruntime.TensorInfo;
import ai.onnxruntime.ValueInfo;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.view.Surface;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.OpusUtil;
import com.google.firebase.firestore.FirebaseFirestoreSettings;
import io.ktor.sse.ServerSentEventKt;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import p000.C0522cg;
import p000.C2686q2;
import p000.bb4;
import p000.c93;
import p000.dc0;
import p000.h10;
import p000.jh2;
import p000.v74;
import p000.w52;
import p000.w95;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class AiRemixAnalyzer {
    private static final int FFT_HOP = 512;
    private static final int FFT_WIN = 1024;
    public static final AiRemixAnalyzer INSTANCE = new AiRemixAnalyzer();
    private static final w52 env$delegate = new bb4(new C2686q2(4));
    private static final ConcurrentHashMap<String, OrtSession> sessions = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, float[][]> melCache = new ConcurrentHashMap<>();

    private AiRemixAnalyzer() {
    }

    private final float[] decodeToMono(String str, int i, double d) {
        MediaCodec mediaCodecCreateDecoderByType;
        MediaFormat trackFormat;
        ArrayList arrayList;
        long j;
        ArrayList arrayList2;
        MediaExtractor mediaExtractor = new MediaExtractor();
        float[] fArr = null;
        try {
            mediaExtractor.setDataSource(str);
            int trackCount = mediaExtractor.getTrackCount();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 >= trackCount) {
                    i3 = -1;
                    trackFormat = null;
                    break;
                }
                try {
                    trackFormat = mediaExtractor.getTrackFormat(i3);
                    trackFormat.getClass();
                    String string = trackFormat.getString("mime");
                    if (string != null && v74.m10604R0(string, "audio/", false)) {
                        break;
                    }
                    i3++;
                } catch (Throwable unused) {
                    mediaCodecCreateDecoderByType = null;
                    fArr = null;
                }
            }
            if (i3 < 0 || trackFormat == null) {
                try {
                    mediaExtractor.release();
                } catch (Throwable unused2) {
                }
                return null;
            }
            String string2 = trackFormat.getString("mime");
            string2.getClass();
            int integer = trackFormat.getInteger("sample-rate");
            boolean z = true;
            int iM10942f = w95.m10942f(trackFormat.getInteger("channel-count"), 1, 8);
            mediaExtractor.selectTrack(i3);
            mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(string2);
            try {
                mediaCodecCreateDecoderByType.configure(trackFormat, (Surface) null, (MediaCrypto) null, 0);
                mediaCodecCreateDecoderByType.start();
                ArrayList arrayList3 = new ArrayList(FirebaseFirestoreSettings.DEFAULT_GRPC_FLOW_CONTROL_WINDOW);
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                long j2 = (long) (((double) integer) * d * ((double) iM10942f));
                boolean z2 = false;
                boolean z3 = false;
                while (!z2 && arrayList3.size() < j2) {
                    if (z3) {
                        fArr = fArr;
                        arrayList = arrayList3;
                        j2 = j2;
                        j = 10000;
                    } else {
                        long j3 = j2;
                        int iDequeueInputBuffer = mediaCodecCreateDecoderByType.dequeueInputBuffer(10000L);
                        if (iDequeueInputBuffer >= 0) {
                            ByteBuffer inputBuffer = mediaCodecCreateDecoderByType.getInputBuffer(iDequeueInputBuffer);
                            if (inputBuffer == null) {
                                j2 = j3;
                                fArr = fArr;
                                arrayList = arrayList3;
                                j = 10000;
                                try {
                                    mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 0);
                                } catch (Throwable unused3) {
                                }
                            } else {
                                fArr = fArr;
                                arrayList = arrayList3;
                                j = 10000;
                                j2 = j3;
                                inputBuffer.clear();
                                int sampleData = mediaExtractor.readSampleData(inputBuffer, 0);
                                if (sampleData < 0) {
                                    mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                                    z3 = z;
                                } else {
                                    mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, mediaExtractor.getSampleTime(), 0);
                                    mediaExtractor.advance();
                                }
                            }
                        } else {
                            fArr = fArr;
                            arrayList = arrayList3;
                            j = 10000;
                            j2 = j3;
                        }
                    }
                    int iDequeueOutputBuffer = mediaCodecCreateDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                    if (iDequeueOutputBuffer >= 0) {
                        ByteBuffer outputBuffer = mediaCodecCreateDecoderByType.getOutputBuffer(iDequeueOutputBuffer);
                        char c = 4;
                        if (outputBuffer == null || bufferInfo.size <= 0) {
                            arrayList2 = arrayList;
                        } else {
                            outputBuffer.order(ByteOrder.nativeOrder());
                            MediaFormat outputFormat = mediaCodecCreateDecoderByType.getOutputFormat();
                            outputFormat.getClass();
                            try {
                                if (outputFormat.getInteger("pcm-encoding") == 4) {
                                    FloatBuffer floatBufferAsFloatBuffer = outputBuffer.asFloatBuffer();
                                    int iRemaining = floatBufferAsFloatBuffer.remaining() / iM10942f;
                                    int i4 = 0;
                                    while (i4 < iRemaining) {
                                        float f = 0.0f;
                                        for (int i5 = 0; i5 < iM10942f; i5++) {
                                            f += floatBufferAsFloatBuffer.get((i4 * iM10942f) + i5);
                                        }
                                        ArrayList arrayList4 = arrayList;
                                        arrayList4.add(Float.valueOf(f / iM10942f));
                                        i4++;
                                        arrayList = arrayList4;
                                    }
                                    arrayList2 = arrayList;
                                } else {
                                    arrayList2 = arrayList;
                                    ShortBuffer shortBufferAsShortBuffer = outputBuffer.asShortBuffer();
                                    int iRemaining2 = shortBufferAsShortBuffer.remaining() / iM10942f;
                                    int i6 = 0;
                                    while (i6 < iRemaining2) {
                                        int i7 = 0;
                                        float f2 = 0.0f;
                                        while (i7 < iM10942f) {
                                            f2 = (shortBufferAsShortBuffer.get((i6 * iM10942f) + i7) / 32768.0f) + f2;
                                            i7++;
                                            c = c;
                                        }
                                        arrayList2.add(Float.valueOf(f2 / iM10942f));
                                        i6++;
                                        c = c;
                                    }
                                }
                            } catch (Exception unused4) {
                            }
                        }
                        mediaCodecCreateDecoderByType.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        if ((bufferInfo.flags & 4) != 0) {
                            arrayList3 = arrayList2;
                            z2 = true;
                        }
                        z = true;
                    } else {
                        arrayList2 = arrayList;
                    }
                    arrayList3 = arrayList2;
                    z = true;
                }
                fArr = fArr;
                ArrayList arrayList5 = arrayList3;
                float[] fArr2 = new float[arrayList5.size()];
                Iterator it = arrayList5.iterator();
                while (it.hasNext()) {
                    fArr2[i2] = ((Number) it.next()).floatValue();
                    i2++;
                }
                float[] fArrResample = resample(fArr2, integer, i);
                try {
                    mediaCodecCreateDecoderByType.stop();
                } catch (Throwable unused5) {
                }
                try {
                    mediaCodecCreateDecoderByType.release();
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable unused6) {
                    Unit unit2 = Unit.INSTANCE;
                }
                try {
                    mediaExtractor.release();
                } catch (Throwable unused7) {
                }
                return fArrResample;
            } catch (Throwable unused8) {
                fArr = fArr;
            }
        } catch (Throwable unused9) {
            fArr = null;
            mediaCodecCreateDecoderByType = null;
        }
        if (mediaCodecCreateDecoderByType != null) {
            try {
                mediaCodecCreateDecoderByType.stop();
            } catch (Throwable unused10) {
            }
        }
        if (mediaCodecCreateDecoderByType != null) {
            try {
                mediaCodecCreateDecoderByType.release();
                Unit unit3 = Unit.INSTANCE;
            } catch (Throwable unused11) {
                Unit unit4 = Unit.INSTANCE;
            }
        }
        try {
            mediaExtractor.release();
        } catch (Throwable unused12) {
        }
        return fArr;
    }

    private final double dspTempo(float[] fArr, int i) {
        int iRound;
        int i2;
        int i3;
        int length = (fArr.length - 1024) / 512;
        double d = 0.0d;
        if (length < 64) {
            return 0.0d;
        }
        double[] dArr = new double[length];
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = i4 * 512;
            double d2 = 0.0d;
            for (int i6 = 0; i6 < 1024; i6++) {
                double d3 = fArr[i5 + i6];
                d2 += d3 * d3;
            }
            dArr[i4] = d2;
        }
        double[] dArr2 = new double[length];
        for (int i7 = 1; i7 < length; i7++) {
            double d4 = dArr[i7] - dArr[i7 - 1];
            if (d4 <= 0.0d) {
                d4 = 0.0d;
            }
            dArr2[i7] = d4;
        }
        double d5 = 0.0d;
        for (int i8 = 0; i8 < length; i8++) {
            d5 += dArr2[i8];
        }
        double d6 = d5 / ((double) length);
        if (d6 <= 0.0d) {
            return 0.0d;
        }
        for (int i9 = 0; i9 < length; i9++) {
            dArr2[i9] = dArr2[i9] / d6;
        }
        double d7 = ((double) i) / 512.0d;
        double d8 = 60.0d;
        double d9 = -1.0d;
        double d10 = 0.0d;
        double d11 = 60.0d;
        while (d11 <= 190.0d) {
            double d12 = (d7 * d8) / d11;
            if (Double.isNaN(d12)) {
                double d13 = d;
                C0522cg.m1952l("Cannot round NaN value.");
                return d13;
            }
            if (d12 > 2.147483647E9d) {
                iRound = Integer.MAX_VALUE;
            } else {
                if (d12 < -2.147483648E9d) {
                    iRound = Integer.MIN_VALUE;
                } else {
                    iRound = (int) Math.round(d12);
                }
                if (iRound < 2 && (i2 = length - iRound) > 8) {
                    double d14 = d;
                    for (int i10 = 0; i10 < i2; i10++) {
                        d14 = (dArr2[i10] * dArr2[i10 + iRound]) + d14;
                    }
                    double d15 = d14 / ((double) i2);
                    int i11 = iRound / 2;
                    if (i11 >= 2 && (i3 = length - i11) > 8) {
                        double d16 = d;
                        for (int i12 = 0; i12 < i3; i12++) {
                            d16 = (dArr2[i12] * dArr2[i12 + i11]) + d16;
                        }
                        d15 = ((d16 / ((double) i3)) * 0.5d) + d15;
                    }
                    if (d15 > d9) {
                        d10 = d11;
                        d9 = d15;
                    }
                }
                d11 += 0.5d;
                d = d;
                d8 = 60.0d;
            }
            if (iRound < 2) {
            }
            d11 += 0.5d;
            d = d;
            d8 = 60.0d;
        }
        return d10;
    }

    private final void fft(double[] dArr, double[] dArr2) {
        int length = dArr.length;
        int i = 0;
        for (int i2 = 1; i2 < length; i2++) {
            int i3 = length >> 1;
            while ((i & i3) != 0) {
                i ^= i3;
                i3 >>= 1;
            }
            i |= i3;
            if (i2 < i) {
                double d = dArr[i2];
                dArr[i2] = dArr[i];
                dArr[i] = d;
                double d2 = dArr2[i2];
                dArr2[i2] = dArr2[i];
                dArr2[i] = d2;
            }
        }
        for (int i4 = 2; i4 <= length; i4 <<= 1) {
            double d3 = (-6.283185307179586d) / ((double) i4);
            double dCos = Math.cos(d3);
            double dSin = Math.sin(d3);
            int i5 = i4 >> 1;
            for (int i6 = 0; i6 < length; i6 += i4) {
                double d4 = 1.0d;
                double d5 = 0.0d;
                int i7 = 0;
                while (i7 < i5) {
                    int i8 = i6 + i7;
                    int i9 = i8 + i5;
                    double d6 = dArr[i9];
                    double d7 = dArr2[i9];
                    double d8 = (d6 * d4) - (d7 * d5);
                    double d9 = (d7 * d4) + (d6 * d5);
                    dArr[i9] = dArr[i8] - d8;
                    dArr2[i9] = dArr2[i8] - d9;
                    dArr[i8] = dArr[i8] + d8;
                    dArr2[i8] = dArr2[i8] + d9;
                    double d10 = (d4 * dCos) - (d5 * dSin);
                    d5 = (d5 * dCos) + (d4 * dSin);
                    i7++;
                    d4 = d10;
                }
            }
        }
    }

    private final float[] flattenFloats(Object obj) {
        for (int i = 0; (obj instanceof Object[]) && i < 4; i++) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length == 0) {
                return new float[0];
            }
            obj = objArr[0];
        }
        if (obj instanceof float[]) {
            return (float[]) obj;
        }
        if (!(obj instanceof double[])) {
            if (obj instanceof Float) {
                return new float[]{((Number) obj).floatValue()};
            }
            return obj instanceof Number ? new float[]{((Number) obj).floatValue()} : new float[0];
        }
        double[] dArr = (double[]) obj;
        int length = dArr.length;
        float[] fArr = new float[length];
        for (int i2 = 0; i2 < length; i2++) {
            fArr[i2] = (float) dArr[i2];
        }
        return fArr;
    }

    private final OrtEnvironment getEnv() {
        Object value = env$delegate.getValue();
        value.getClass();
        return (OrtEnvironment) value;
    }

    private final float[][] melFilterbank(int i, int i2) {
        int i3;
        double d;
        double d2;
        String str = i + ServerSentEventKt.COLON + i2 + ":1024";
        float[][] fArr = melCache.get(str);
        if (fArr != null) {
            return fArr;
        }
        double dMelFilterbank$hz2mel = melFilterbank$hz2mel(20.0d);
        double d3 = i;
        double dMelFilterbank$hz2mel2 = melFilterbank$hz2mel(d3 / 2.0d);
        int i4 = i2 + 2;
        double[] dArr = new double[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            dArr[i5] = melFilterbank$mel2hz((((dMelFilterbank$hz2mel2 - dMelFilterbank$hz2mel) * ((double) i5)) / ((double) (i2 + 1))) + dMelFilterbank$hz2mel);
        }
        double d4 = d3 / 1024.0d;
        float[][] fArr2 = new float[i2][];
        int i6 = 0;
        while (true) {
            i3 = 512;
            if (i6 >= i2) {
                break;
            }
            fArr2[i6] = new float[512];
            i6++;
        }
        int i7 = 0;
        while (i7 < i2) {
            double d5 = dArr[i7];
            int i8 = i7 + 1;
            double d6 = dArr[i8];
            double d7 = dArr[i7 + 2];
            int i9 = 0;
            while (i9 < i3) {
                double d8 = d4;
                double d9 = d8 * ((double) i9);
                if (d9 > d5 && d9 < d7) {
                    float[] fArr3 = fArr2[i7];
                    if (d9 <= d6) {
                        d = d9 - d5;
                        d2 = d6 - d5;
                    } else {
                        d = d7 - d9;
                        d2 = d7 - d6;
                    }
                    fArr3[i9] = (float) (d / d2);
                }
                i9++;
                d4 = d8;
                i3 = 512;
            }
            i7 = i8;
        }
        melCache.put(str, fArr2);
        return fArr2;
    }

    private static final double melFilterbank$hz2mel(double d) {
        return Math.log10((d / 700.0d) + 1.0d) * 2595.0d;
    }

    private static final double melFilterbank$mel2hz(double d) {
        return (Math.pow(10.0d, d / 2595.0d) - 1.0d) * 700.0d;
    }

    private final float[] melSpectrogram(float[] fArr, int i, int i2, int i3) {
        int i4 = 1024;
        if (fArr.length < 1024) {
            return null;
        }
        float[][] fArrMelFilterbank = melFilterbank(i, i2);
        double[] dArr = new double[1024];
        for (int i5 = 0; i5 < 1024; i5++) {
            dArr[i5] = (1.0d - Math.cos((((double) i5) * 6.283185307179586d) / 1023.0d)) * 0.5d;
        }
        double[] dArr2 = new double[1024];
        double[] dArr3 = new double[1024];
        double[] dArr4 = new double[512];
        float[] fArr2 = new float[i2 * i3];
        int length = fArr.length >= 1024 ? ((fArr.length - 1024) / 512) + 1 : 0;
        int i6 = 0;
        while (i6 < i3 && i6 < length) {
            int i7 = i6 * 512;
            int i8 = 0;
            while (i8 < i4) {
                dArr2[i8] = ((double) fArr[i7 + i8]) * dArr[i8];
                dArr3[i8] = 0.0d;
                i8++;
                dArr4 = dArr4;
                i4 = 1024;
            }
            double[] dArr5 = dArr4;
            fft(dArr2, dArr3);
            for (int i9 = 0; i9 < 512; i9++) {
                double d = dArr2[i9];
                double d2 = dArr3[i9];
                dArr5[i9] = (d2 * d2) + (d * d);
            }
            for (int i10 = 0; i10 < i2; i10++) {
                float[] fArr3 = fArrMelFilterbank[i10];
                double d3 = 0.0d;
                int i11 = 0;
                while (i11 < 512) {
                    float f = fArr3[i11];
                    if (f > 0.0f) {
                        d3 = (((double) f) * dArr5[i11]) + d3;
                    }
                    i11++;
                    fArr2 = fArr2;
                }
                fArr2[(i10 * i3) + i6] = (float) Math.log(d3 + 1.0E-6d);
            }
            i6++;
            dArr4 = dArr5;
            i4 = 1024;
        }
        return fArr2;
    }

    private final float[] resample(float[] fArr, int i, int i2) {
        if (i == i2 || fArr.length == 0) {
            return fArr;
        }
        int length = (int) ((((long) fArr.length) * ((long) i2)) / ((long) i));
        if (length <= 0) {
            return new float[0];
        }
        float[] fArr2 = new float[length];
        double d = ((double) i) / ((double) i2);
        double d2 = 0.0d;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = (int) d2;
            double d3 = d2 - ((double) i4);
            fArr2[i3] = (float) ((((double) fArr[Math.min(i4 + 1, fArr.length - 1)]) * d3) + ((1.0d - d3) * ((double) fArr[i4])));
            d2 += d;
        }
        return fArr2;
    }

    private final Double runModel(String str, float[] fArr, int i, Map<String, ? extends Object> map) throws Exception {
        Double dValueOf;
        OrtSession ortSessionPutIfAbsent;
        ConcurrentHashMap<String, OrtSession> concurrentHashMap = sessions;
        OrtSession ortSessionCreateSession = concurrentHashMap.get(str);
        if (ortSessionCreateSession == null && (ortSessionPutIfAbsent = concurrentHashMap.putIfAbsent(str, (ortSessionCreateSession = INSTANCE.getEnv().createSession(str, new OrtSession.SessionOptions())))) != null) {
            ortSessionCreateSession = ortSessionPutIfAbsent;
        }
        OrtSession ortSession = ortSessionCreateSession;
        Set<String> inputNames = ortSession.getInputNames();
        inputNames.getClass();
        String str2 = (String) h10.m4363E0(inputNames);
        if (str2 != null) {
            NodeInfo nodeInfo = ortSession.getInputInfo().get(str2);
            ValueInfo info = nodeInfo != null ? nodeInfo.getInfo() : null;
            TensorInfo tensorInfo = info instanceof TensorInfo ? (TensorInfo) info : null;
            long[] shape = tensorInfo != null ? tensorInfo.getShape() : null;
            Object obj = map.get("melBins");
            Number number = obj instanceof Number ? (Number) obj : null;
            int i2 = 0;
            int iIntValue = number != null ? number.intValue() : 0;
            Object obj2 = map.get("frames");
            Number number2 = obj2 instanceof Number ? (Number) obj2 : null;
            int iIntValue2 = number2 != null ? number2.intValue() : 0;
            int i3 = 2;
            if (shape != null && shape.length >= 2) {
                long j = shape[shape.length - 2];
                long j2 = shape[shape.length - 1];
                if (iIntValue <= 0 && j > 0) {
                    iIntValue = (int) j;
                }
                if (iIntValue2 <= 0 && j2 > 0) {
                    iIntValue2 = (int) j2;
                }
            }
            if (iIntValue <= 0) {
                iIntValue = 96;
            }
            if (iIntValue2 <= 0) {
                iIntValue2 = 1291;
            }
            int iM10942f = w95.m10942f(iIntValue, 8, 512);
            int iM10942f2 = w95.m10942f(iIntValue2, 16, 4096);
            float[] fArrMelSpectrogram = melSpectrogram(fArr, i, iM10942f, iM10942f2);
            if (fArrMelSpectrogram != null) {
                OnnxTensor onnxTensorCreateTensor = OnnxTensor.createTensor(getEnv(), FloatBuffer.wrap(fArrMelSpectrogram), new long[]{1, 1, iM10942f, iM10942f2});
                try {
                    Map<String, ? extends OnnxTensorLike> mapSingletonMap = Collections.singletonMap(str2, onnxTensorCreateTensor);
                    mapSingletonMap.getClass();
                    OrtSession.Result resultRun = ortSession.run(mapSingletonMap);
                    try {
                        float[] fArrFlattenFloats = INSTANCE.flattenFloats(resultRun.get(0).getValue());
                        if (fArrFlattenFloats.length == 0) {
                            dc0.m2972M(resultRun, null);
                            dc0.m2972M(onnxTensorCreateTensor, null);
                            return null;
                        }
                        Object obj3 = map.get("outputKind");
                        String str3 = obj3 instanceof String ? (String) obj3 : null;
                        if (str3 == null) {
                            str3 = "softmax_bins";
                        }
                        Object obj4 = map.get("bins");
                        Number number3 = obj4 instanceof Number ? (Number) obj4 : null;
                        if (number3 != null) {
                            int iIntValue3 = number3.intValue();
                            if (iIntValue3 >= 2) {
                                i3 = iIntValue3;
                            }
                        } else {
                            i3 = 256;
                        }
                        Object obj5 = map.get("minBpm");
                        Number number4 = obj5 instanceof Number ? (Number) obj5 : null;
                        double dDoubleValue = number4 != null ? number4.doubleValue() : 30.0d;
                        Object obj6 = map.get("maxBpm");
                        Number number5 = obj6 instanceof Number ? (Number) obj6 : null;
                        double dDoubleValue2 = number5 != null ? number5.doubleValue() : 286.0d;
                        if (str3.equals("regression")) {
                            dValueOf = Double.valueOf(fArrFlattenFloats[0]);
                        } else {
                            int length = fArrFlattenFloats.length;
                            for (int i4 = 1; i4 < length; i4++) {
                                if (fArrFlattenFloats[i4] > fArrFlattenFloats[i2]) {
                                    i2 = i4;
                                }
                            }
                            dValueOf = Double.valueOf((((dDoubleValue2 - dDoubleValue) * ((double) i2)) / ((double) Math.max(1, i3 - 1))) + dDoubleValue);
                        }
                        dc0.m2972M(resultRun, null);
                        dc0.m2972M(onnxTensorCreateTensor, null);
                        return dValueOf;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            dc0.m2972M(resultRun, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        dc0.m2972M(onnxTensorCreateTensor, th3);
                        throw th4;
                    }
                }
            }
        }
        return null;
    }

    public final Map<String, Object> analyze(String str, String str2, Map<String, ? extends Object> map) {
        str.getClass();
        map.getClass();
        Object obj = map.get("sampleRate");
        Number number = obj instanceof Number ? (Number) obj : null;
        int iM10942f = number != null ? w95.m10942f(number.intValue(), 8000, OpusUtil.SAMPLE_RATE) : AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND;
        Object obj2 = map.get("maxSeconds");
        Number number2 = obj2 instanceof Number ? (Number) obj2 : null;
        float[] fArrDecodeToMono = decodeToMono(str, iM10942f, number2 != null ? w95.m10938d(number2.doubleValue(), 5.0d, 120.0d) : 45.0d);
        if (fArrDecodeToMono == null || fArrDecodeToMono.length < 8192) {
            return jh2.m6506L(new c93("bpm", Double.valueOf(0.0d)), new c93("source", "dsp"));
        }
        if (str2 != null && new File(str2).exists()) {
            try {
                Double dRunModel = runModel(str2, fArrDecodeToMono, iM10942f, map);
                if (dRunModel != null && dRunModel.doubleValue() > 0.0d) {
                    return jh2.m6506L(new c93("bpm", dRunModel), new c93("source", "model"));
                }
            } catch (Throwable unused) {
            }
        }
        return jh2.m6506L(new c93("bpm", Double.valueOf(dspTempo(fArrDecodeToMono, iM10942f))), new c93("source", "dsp"));
    }
}
