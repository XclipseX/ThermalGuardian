package com.samsung.android.utilityapp.common;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.View;
import com.samsung.android.thermalguardian.R;
import d1.e;
import t.p;

/* compiled from: r8-map-id-8300ef66b8af224e8c0e4c66aae3822b933fb54195df4192a59f6928b603736d */
/* loaded from: classes.dex */
public class GGCommonButton extends p {

    /* renamed from: h, reason: collision with root package name */
    public final e f2175h;

    public GGCommonButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e eVar = new e();
        eVar.f2295b = 1.0f;
        this.f2175h = eVar;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        e eVar = this.f2175h;
        eVar.getClass();
        if (configuration != null) {
            float f6 = configuration.fontScale;
            if (f6 != eVar.f2295b) {
                eVar.f2295b = f6;
                if (f6 > 1.2f) {
                    eVar.f2295b = 1.2f;
                }
                setTextSize(0, eVar.f2294a * eVar.f2295b);
            }
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        e eVar = this.f2175h;
        eVar.getClass();
        eVar.f2295b = getResources().getConfiguration().fontScale;
        float textSize = getTextSize();
        float f6 = eVar.f2295b;
        float f10 = textSize / f6;
        eVar.f2294a = f10;
        if (f6 > 1.2f) {
            eVar.f2295b = 1.2f;
        }
        setTextSize(0, f10 * eVar.f2295b);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i10) {
        int fraction = (int) (getResources().getFraction(R.fraction.contained_button_max_width_ratio, 1, 1) * getResources().getDisplayMetrics().widthPixels);
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            i = View.MeasureSpec.makeMeasureSpec(fraction, Integer.MIN_VALUE);
        }
        super.onMeasure(i, i10);
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z8) {
        setAlpha(z8 ? 1.0f : 0.4f);
        super.setEnabled(z8);
    }
}
