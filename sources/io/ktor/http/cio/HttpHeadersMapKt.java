package io.ktor.http.cio;

import io.ktor.utils.p007io.pool.DefaultPool;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpHeadersMapKt {
    private static final int EMPTY_INDEX = -1;
    private static final int EXPECTED_HEADERS_QTY = 128;
    private static final int HEADER_ARRAY_POOL_SIZE = 1000;
    private static final int HEADER_ARRAY_SIZE = 768;
    private static final int HEADER_SIZE = 6;
    private static final int OFFSET_HEADER_NAME_END = 2;
    private static final int OFFSET_HEADER_NAME_START = 1;
    private static final int OFFSET_HEADER_VALUE_END = 4;
    private static final int OFFSET_HEADER_VALUE_START = 3;
    private static final int OFFSET_NAME_HASH = 0;
    private static final int OFFSET_NEXT_HEADER = 5;
    private static final double RESIZE_THRESHOLD = 0.75d;
    private static final DefaultPool<int[]> IntArrayPool = new DefaultPool<int[]>() { // from class: io.ktor.http.cio.HttpHeadersMapKt$IntArrayPool$1
        @Override // io.ktor.utils.p007io.pool.DefaultPool
        public int[] clearInstance(int[] iArr) {
            iArr.getClass();
            Arrays.fill(iArr, 0, iArr.length, -1);
            return (int[]) super.clearInstance(iArr);
        }

        @Override // io.ktor.utils.p007io.pool.DefaultPool
        public int[] produceInstance() {
            int[] iArr = new int[768];
            for (int i = 0; i < 768; i++) {
                iArr[i] = -1;
            }
            return iArr;
        }
    };
    private static final DefaultPool<HeadersData> HeadersDataPool = new DefaultPool<HeadersData>() { // from class: io.ktor.http.cio.HttpHeadersMapKt$HeadersDataPool$1
        @Override // io.ktor.utils.p007io.pool.DefaultPool
        public HeadersData clearInstance(HeadersData headersData) {
            headersData.getClass();
            headersData.release();
            return (HeadersData) super.clearInstance(headersData);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.ktor.utils.p007io.pool.DefaultPool
        public HeadersData produceInstance() {
            return new HeadersData();
        }
    };

    public static final void dumpTo(HttpHeadersMap httpHeadersMap, String str, Appendable appendable) throws IOException {
        httpHeadersMap.getClass();
        str.getClass();
        appendable.getClass();
        Iterator it = httpHeadersMap.offsets().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            appendable.append(str);
            appendable.append(httpHeadersMap.nameAtOffset(iIntValue));
            appendable.append(" => ");
            appendable.append(httpHeadersMap.valueAtOffset(iIntValue));
            appendable.append("\n");
        }
    }
}
