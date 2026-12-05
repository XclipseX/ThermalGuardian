package com.samsung.android.utilityapp.common.ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.preference.CheckBoxPreference;
import androidx.recyclerview.widget.RecyclerView;
import l5.e;

/* compiled from: r8-map-id-8300ef66b8af224e8c0e4c66aae3822b933fb54195df4192a59f6928b603736d */
/* loaded from: classes.dex */
public class RadioButtonPreference extends CheckBoxPreference {
    public RadioButtonPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.checkBoxPreferenceStyle);
        context.getColorStateList(com.samsung.android.thermalguardian.R.color.colorPrimary);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.f4082a, 0, 0);
        obtainStyledAttributes.getDimension(0, RecyclerView.A2);
        obtainStyledAttributes.recycle();
    }
}
