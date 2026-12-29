package com.ying.keyboard;

import android.inputmethodservice.InputMethodService;
import android.view.View;
import android.widget.TextView;

public class YingKeyboardService extends InputMethodService {

    @Override
    public View onCreateInputView() {
        TextView text = new TextView(this);
        text.setText("YING Keyboard");
        text.setTextSize(24);
        text.setPadding(30, 30, 30, 30);
        text.setTextColor(0xFF000000);
        text.setBackgroundColor(0xFFFFFFFF);
        return text;
    }
}
