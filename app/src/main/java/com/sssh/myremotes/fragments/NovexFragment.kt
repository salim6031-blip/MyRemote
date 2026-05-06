package com.sssh.myremotes.fragments

import android.annotation.SuppressLint
import android.os.Bundle
//import android.util.Log
import android.view.LayoutInflater
import androidx.fragment.app.Fragment
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import com.sssh.myremotes.MainActivity
import com.sssh.myremotes.R
import com.sssh.myremotes.databinding.FragmentNovexBinding
import java.util.Timer
import java.util.TimerTask

class NovexFragment: Fragment() {
    private lateinit var binding: FragmentNovexBinding
    private val timeRC5 = 200L
    private var timer = Timer()

    @SuppressLint("ClickableViewAccessibility")
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        arguments = Bundle().apply { }
        binding = FragmentNovexBinding.inflate(inflater, container, false)
        binding.apply {
            novexcombiPwrBtn.setOnClickListener(onClickListener())
            novexhdmi1.setOnClickListener(onClickListener())

            novexcombiOkBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        novexcombiOkBtn.setBackgroundResource(R.drawable.b_ok_h)
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        sendNec(reverseBitsToLong("71020BF4"), true) // OK
                        novexcombiOkBtn.setBackgroundResource(R.drawable.b_ok)
                    }

                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }

            novexsource.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        //novexcombiOkBtn.setBackgroundResource(R.drawable.b_ok_h)
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        sendNec(reverseBitsToLong("7102C53A"), true) // OK
                        //novexcombiOkBtn.setBackgroundResource(R.drawable.b_ok)
                    }

                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }

            novexcombiMuteBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        novexcombiMuteBtn.setBackgroundResource(R.drawable.b_mute_h)
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        novexcombiMuteBtn.setBackgroundResource(R.drawable.b_mute)
                        //sendRC5(0xD) // Mute Hisense
                        //TimeUnit.MILLISECONDS.sleep(timeRC5)
                        sendNec(reverseBitsToLong("7102C03F"), false)  // Mute LG tv
                    }

                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            novexcombiMouseBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        novexcombiMouseBtn.setBackgroundResource(R.drawable.b_return_h)
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        novexcombiMouseBtn.setBackgroundResource(R.drawable.b_return)
                        sendNec(reverseBitsToLong("71026798"), true)   // back
                    }

                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            novexcombiUpBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        novexcombiUpBtn.setBackgroundResource(R.drawable.b_arrow_up_h)
                        timer = Timer()
                        novextimerStart("novexUp")
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        novexcombiUpBtn.setBackgroundResource(R.drawable.b_arrow_up)
                        timer.cancel()
                    }

                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            novexcombiDownBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        novexcombiDownBtn.setBackgroundResource(R.drawable.b_arrow_down_h)
                        timer = Timer()
                        novextimerStart("novexDown")
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        novexcombiDownBtn.setBackgroundResource(R.drawable.b_arrow_down)
                        timer.cancel()
                    }

                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            novexcombiLeftBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        novexcombiLeftBtn.setBackgroundResource(R.drawable.b_arrow_left_h)
                        timer = Timer()
                        novextimerStart("novexLeft")
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        novexcombiLeftBtn.setBackgroundResource(R.drawable.b_arrow_left)
                        timer.cancel()
                    }

                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            novexcombiRightBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        novexcombiRightBtn.setBackgroundResource(R.drawable.b_arrow_right_h)
                        timer = Timer()
                        novextimerStart("novexRight")
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        novexcombiRightBtn.setBackgroundResource(R.drawable.b_arrow_right)
                        timer.cancel()
                    }

                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }

            novexbVolMinus.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        novexbVolMinus.setBackgroundResource(R.drawable.b_minus_h)
                        timer = Timer()
                        novextimerStart("novexVolDown")
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        timer.cancel()
                        novexbVolMinus.setBackgroundResource(R.drawable.b_long_minus)
                    }

                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }

            novexbVolPlus.setOnTouchListener { _, event ->
                when (event.action) {

                    MotionEvent.ACTION_DOWN -> {
                        //  Log.d("mylog", "novexVolUp = novexVolUp")
                        novexbVolPlus.setBackgroundResource(R.drawable.b_long_plus_h)
                        timer = Timer()

                        novextimerStart("novexVolUp")
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        novexbVolPlus.setBackgroundResource(R.drawable.b_long_plus)
                        timer.cancel()
                    }

                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }

            novexbChPlus.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        novexbChPlus.setBackgroundResource(R.drawable.b_long_plus_h)
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        novexbChPlus.setBackgroundResource(R.drawable.b_long_plus)
                        sendNec(reverseBitsToLong("7102D22D"), false)        //left
                        timer.cancel()
                    }

                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            novexbChMinus.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        novexbChMinus.setBackgroundResource(R.drawable.b_minus_h)
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        novexbChMinus.setBackgroundResource(R.drawable.b_long_minus)
                        sendNec(reverseBitsToLong("7102D32C"), false)        //left
                        //TimeUnit.MILLISECONDS.sleep(timeRC5)
                        //sendNec(0xFB58A7, false)         // Up
                        //TimeUnit.MILLISECONDS.sleep(timeRC5)
                        //sendNec(0xFB609F, true)         //OK
                        timer.cancel()
                    }

                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            novexExit.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        novexExit.setBackgroundResource(R.drawable.b_exit_h)
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        novexExit.setBackgroundResource(R.drawable.b_exit)
                        sendNec(reverseBitsToLong("7102F906"), true) // РІРєР» AndroidBox
                        timer.cancel()
                    }

                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            novexnum0a.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        novexnum0a.setBackgroundResource(R.drawable.b_0_h)
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        novexnum0a.setBackgroundResource(R.drawable.b_0)
                        sendNec(reverseBitsToLong("7102CF30"), true)
                    }

                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            novexnum1a.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        novexnum1a.setBackgroundResource(R.drawable.b_1_h)
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        novexnum1a.setBackgroundResource(R.drawable.b_1)
                        sendNec(reverseBitsToLong("7102CE31"), true)
                    }

                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            novexnum2a.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        novexnum2a.setBackgroundResource(R.drawable.b_2_h)
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        novexnum2a.setBackgroundResource(R.drawable.b_2)
                        sendNec(reverseBitsToLong("7102CD32"), true)
                    }

                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            novexnum3a.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        novexnum3a.setBackgroundResource(R.drawable.b_3_h)
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        novexnum3a.setBackgroundResource(R.drawable.b_3)
                        sendNec(reverseBitsToLong("7102CC33"), true)
                    }

                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            novexnum4a.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        novexnum4a.setBackgroundResource(R.drawable.b_4_h)
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        novexnum4a.setBackgroundResource(R.drawable.b_4)
                        sendNec(reverseBitsToLong("7102CB34"), true)
                    }

                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            novexnum5a.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        novexnum5a.setBackgroundResource(R.drawable.b_5_h)
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        novexnum5a.setBackgroundResource(R.drawable.b_5)
                        sendNec(reverseBitsToLong("7102CA35"), true)
                    }

                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            novexnum6a.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        novexnum6a.setBackgroundResource(R.drawable.b_6_h)
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        novexnum6a.setBackgroundResource(R.drawable.b_6)
                        sendNec(reverseBitsToLong("7102C936"), true)
                    }

                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            novexnum7a.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        novexnum7a.setBackgroundResource(R.drawable.b_7_h)
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        novexnum7a.setBackgroundResource(R.drawable.b_7)
                        sendNec(reverseBitsToLong("7102C837"), true)
                    }

                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            novexnum8a.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        novexnum8a.setBackgroundResource(R.drawable.b_8_h)
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        novexnum8a.setBackgroundResource(R.drawable.b_8)
                        sendNec(reverseBitsToLong("7102C738"), true)
                    }

                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            novexnum9a.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        novexnum9a.setBackgroundResource(R.drawable.b_9_h)
                    }

                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        novexnum9a.setBackgroundResource(R.drawable.b_9)
                        sendNec(reverseBitsToLong("7102C639"), true)
                    }

                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            novexmenu.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {}
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        sendNec(reverseBitsToLong("7102629D"), true)
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            novexchlist.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {}
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        sendNec(reverseBitsToLong("0E0EB34C"), true)
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            novexpict.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {}
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        sendNec(reverseBitsToLong("0E0E17E8"), true)
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            novexepg.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {}
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        sendNec(reverseBitsToLong("710229D6"), true)
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            novexinfo.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {}
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        sendNec(reverseBitsToLong("71025CA3"), true)
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
        }
        return binding.root
    }


    private fun novextimerStart(s: String) {
        timer.schedule(object : TimerTask() {
            override fun run() {
                // Log.d("mylog", "s = $s")
                if (s == "novexUp") {
                    sendNec(reverseBitsToLong("7102A659"), true)
                }
                if (s == "novexDown") {
                    sendNec(reverseBitsToLong("7102A758"), true)
                }
                if (s == "novexLeft") {
                    sendNec(reverseBitsToLong("7102A956"), true)
                }
                if (s == "novexRight") {
                    sendNec(reverseBitsToLong("7102A857"), true)
                }
                if (s == "novexVolUp") {
                    sendNec(reverseBitsToLong("7102D02F"), true)
                }
                if (s == "novexVolDown") {
                    sendNec(reverseBitsToLong("7102D12E"), true)
                }
            }
        }, 0, 170)
    }

    companion object {
        @JvmStatic
        fun newInstance() =
            NovexFragment().apply {
                arguments = Bundle().apply {
                }
            }
    }

    private fun onClickListener(): View.OnClickListener {
        return View.OnClickListener {
            when (it.id) {
                R.id.novexcombiPwrBtn -> combiPower()
               // R.id.novexhdmi1 -> combiHdmi1()
            }
        }
    }

    private fun combiPower() {
        sendNec(reverseBitsToLong("7102D52A"), true) // РІРєР» TV Novex-32 Smart
    }

//    private fun combiHdmi1() {
//        sendNec(0xFB38C7, true) // РІРєР» AndroidBox
//        TimeUnit.MILLISECONDS.sleep(timeRC5)
//
//        sendNec(reverseBitsToLong("0E0E0FF0"), true) // Source
//        TimeUnit.MILLISECONDS.sleep(timeRC5)
//        sendNec(reverseBitsToLong("0E0E45BA"), false) // Right
//        TimeUnit.MILLISECONDS.sleep(timeRC5)
//        sendNec(reverseBitsToLong("0E0E45BA"), false) // Right
//        TimeUnit.MILLISECONDS.sleep(timeRC5)
//        sendNec(reverseBitsToLong("0E0E45BA"), false) // Right
//        TimeUnit.MILLISECONDS.sleep(timeRC5)
//        sendNec(reverseBitsToLong("0E0E45BA"), false) // Right
//        TimeUnit.MILLISECONDS.sleep(timeRC5)
//        sendNec(reverseBitsToLong("0E0E45BA"), false) // Right
//        TimeUnit.MILLISECONDS.sleep(timeRC5)
//        sendNec(reverseBitsToLong("0E0E46B9"), true) // OK
//    }

    private fun sendNec(code: Long, v: Boolean) {
        activity?.let {
            (it as MainActivity).sendNecMain(code, v)
        }
    }

    fun reverseBitsToLong(hexInput: String): Long {
        // РџСЂРѕРІРµСЂРєР°: СЂРѕРІРЅРѕ 8 hex-СЃРёРјРІРѕР»РѕРІ = 4 Р±Р°Р№С‚Р°
        require(hexInput.length == 8) { "Input must be 8 hex digits (4 bytes)" }

        require(hexInput.all { it in '0'..'9' || it in 'a'..'f' || it in 'A'..'F' }) {
            "Input must contain only hexadecimal characters"
        }

        // 1. Р Р°Р·Р±РёРІР°РµРј РЅР° РїР°СЂС‹ Рё РїСЂРµРѕР±СЂР°Р·СѓРµРј РІ Р±Р°Р№С‚С‹ (Р±РµР· Р·РЅР°РєР°, 0вЂ“255)
        val bytes = hexInput
            .chunked(2)
            .map {
                it.toInt(16) // hex в†’ Int РІ РґРёР°РїР°Р·РѕРЅРµ 0вЂ“255
            }

        // 2. Р”Р»СЏ РєР°Р¶РґРѕРіРѕ Р±Р°Р№С‚Р° СЂРµРІРµСЂСЃРёСЂСѓРµРј Р±РёС‚С‹
        val reversedBits = bytes.map { byte ->
            var result = 0
            for (i in 0..7) {
                if (byte and (1 shl i) != 0) {
                    result = result or (1 shl (7 - i))
                }
            }
            result // СѓР¶Рµ Int РІ РґРёР°РїР°Р·РѕРЅРµ 0вЂ“255
        }

        // 3. РЎРѕР±РёСЂР°РµРј 4 Р±Р°Р№С‚Р° РІ РѕРґРЅРѕ 32вЂ‘Р±РёС‚РЅРѕРµ С‡РёСЃР»Рѕ (РєР°Рє unsigned int), Р·Р°С‚РµРј РІ Long
        val combined = (reversedBits[0] shl 24) or
                (reversedBits[1] shl 16) or
                (reversedBits[2] shl 8) or
                reversedBits[3]

        // РџСЂРµРѕР±СЂР°Р·СѓРµРј РІ Long (РІ Kotlin Int Р°РІС‚РѕРјР°С‚РёС‡РµСЃРєРё СЂР°СЃС€РёСЂСЏРµС‚СЃСЏ РґРѕ Long)
        return combined.toLong()
    }

    override fun onDestroy() {
        super.onDestroy()
        timer.cancel()
    }

    override fun onStop() {
        super.onStop()
        timer.cancel()
    }

    override fun onPause() {
        super.onPause()
        timer.cancel()
    }
}