package com.pichillilorenzo.flutter_inappwebview_android.types;

import android.graphics.Rect;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class InAppWebViewRect {
    private double height;
    private double width;

    /* JADX INFO: renamed from: x */
    private double f3135x;

    /* JADX INFO: renamed from: y */
    private double f3136y;

    public InAppWebViewRect(double d, double d2, double d3, double d4) {
        this.height = d;
        this.width = d2;
        this.f3135x = d3;
        this.f3136y = d4;
    }

    public static InAppWebViewRect fromMap(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return new InAppWebViewRect(((Double) map.get("height")).doubleValue(), ((Double) map.get("width")).doubleValue(), ((Double) map.get("x")).doubleValue(), ((Double) map.get("y")).doubleValue());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            InAppWebViewRect inAppWebViewRect = (InAppWebViewRect) obj;
            if (Double.compare(this.height, inAppWebViewRect.height) == 0 && Double.compare(this.width, inAppWebViewRect.width) == 0 && Double.compare(this.f3135x, inAppWebViewRect.f3135x) == 0 && Double.compare(this.f3136y, inAppWebViewRect.f3136y) == 0) {
                return true;
            }
        }
        return false;
    }

    public double getHeight() {
        return this.height;
    }

    public double getWidth() {
        return this.width;
    }

    public double getX() {
        return this.f3135x;
    }

    public double getY() {
        return this.f3136y;
    }

    public int hashCode() {
        return Double.hashCode(this.f3136y) + ((Double.hashCode(this.f3135x) + ((Double.hashCode(this.width) + (Double.hashCode(this.height) * 31)) * 31)) * 31);
    }

    public void setHeight(double d) {
        this.height = d;
    }

    public void setWidth(double d) {
        this.width = d;
    }

    public void setX(double d) {
        this.f3135x = d;
    }

    public void setY(double d) {
        this.f3136y = d;
    }

    public Map<String, Object> toMap() {
        HashMap map = new HashMap();
        map.put("height", Double.valueOf(this.height));
        map.put("width", Double.valueOf(this.width));
        map.put("x", Double.valueOf(this.f3135x));
        map.put("y", Double.valueOf(this.f3136y));
        return map;
    }

    public Rect toRect() {
        double d = this.f3135x;
        double d2 = this.f3136y;
        return new Rect((int) d, (int) d2, (int) (d + this.width), (int) (d2 + this.height));
    }

    public String toString() {
        return "InAppWebViewRect{height=" + this.height + ", width=" + this.width + ", x=" + this.f3135x + ", y=" + this.f3136y + '}';
    }
}
