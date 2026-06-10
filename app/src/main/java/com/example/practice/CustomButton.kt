package com.example.practice

import android.content.Context
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatButton
import androidx.compose.ui.graphics.Color
import androidx.core.content.ContextCompat

class CustomButton @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = androidx.appcompat.R.attr.buttonStyle
): AppCompatButton(context, attrs, defStyleAttr){
    init {

        this.setBackgroundColor(ContextCompat.getColor(context, android.R.color.holo_blue_light))
        this.setTextColor(ContextCompat.getColor(context, android.R.color.white))
        this.textSize = 18f
        this.isAllCaps = false
    }

}