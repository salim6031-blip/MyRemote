package com.sssh.myremotes.fragments


import android.annotation.SuppressLint
import android.os.*
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.sssh.myremotes.MainActivity
import com.sssh.myremotes.R
import com.sssh.myremotes.databinding.Fragment1Binding
import java.util.Timer
import java.util.TimerTask
import java.util.concurrent.TimeUnit
class Fragment1 : Fragment() {
    private lateinit var binding: Fragment1Binding
    private val timeRC5 = 200L
    private var timer = Timer()

    @SuppressLint("ClickableViewAccessibility")
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        arguments = Bundle().apply {
        }
        binding = Fragment1Binding.inflate(inflater, container, false)
        binding.apply {
            combiPwrBtn.setOnClickListener(onClickListener())
            combiOkBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        combiOkBtn.setBackgroundResource(R.drawable.b_ok_h)
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        sendNec(0xFB609F, true) // OK
                        combiOkBtn.setBackgroundResource(R.drawable.b_ok)
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }

            combiMuteBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        combiMuteBtn.setBackgroundResource(R.drawable.b_mute_h)
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        combiMuteBtn.setBackgroundResource(R.drawable.b_mute)
                        sendRC5(0xD) // Mute Hisense
                        TimeUnit.MILLISECONDS.sleep(timeRC5)
                        sendNec(0x20DF906F, false)  // Mute LG tv
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }

            combiBackBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        combiBackBtn.setBackgroundResource(R.drawable.b_return_h)
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        combiBackBtn.setBackgroundResource(R.drawable.b_return)
                        sendNec(0xFB50AF, true)   // back
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }

            combiUpBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        combiUpBtn.setBackgroundResource(R.drawable.b_arrow_up_h)
                        timer = Timer()
                        timerStart("a95Up")
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        combiUpBtn.setBackgroundResource(R.drawable.b_arrow_up)
                        timer.cancel()
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }

            combiDownBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        combiDownBtn.setBackgroundResource(R.drawable.b_arrow_down_h)
                        timer = Timer()
                        timerStart("a95Down")
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        combiDownBtn.setBackgroundResource(R.drawable.b_arrow_down)
                        timer.cancel()
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            combiLeftBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        combiLeftBtn.setBackgroundResource(R.drawable.b_arrow_left_h)
                        timer = Timer()
                        timerStart("a95Left")
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        combiLeftBtn.setBackgroundResource(R.drawable.b_arrow_left)
                        timer.cancel()
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            combiRightBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        combiRightBtn.setBackgroundResource(R.drawable.b_arrow_right_h)
                        timer = Timer()
                        timerStart("a95Right")
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        combiRightBtn.setBackgroundResource(R.drawable.b_arrow_right)
                        timer.cancel()
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }

            bVolMinus.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        bVolMinus.setBackgroundResource(R.drawable.b_minus_h)
                        timer = Timer()
                        timerStart("a95VolDown")
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        timer.cancel()
                        bVolMinus.setBackgroundResource(R.drawable.b_long_minus)
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }

            bVolPlus.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        bVolPlus.setBackgroundResource(R.drawable.b_long_plus_h)
                        timer = Timer()
                        timerStart("a95VolUp")
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        bVolPlus.setBackgroundResource(R.drawable.b_long_plus)
                        timer.cancel()
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }

            bChPlus.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        bChPlus.setBackgroundResource(R.drawable.b_long_plus_h)
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        bChPlus.setBackgroundResource(R.drawable.b_long_plus)
                        sendNec(0xFBE21D, false)        //left
                        TimeUnit.MILLISECONDS.sleep(timeRC5)
                        sendNec(0xFB12ED, false)         // down
                        TimeUnit.MILLISECONDS.sleep(timeRC5)
                        sendNec(0xFB609F, true)         //OK
                        timer.cancel()
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }

            bChMinus.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        bChMinus.setBackgroundResource(R.drawable.b_minus_h)
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        bChMinus.setBackgroundResource(R.drawable.b_long_minus)
                        sendNec(0xFBE21D, false)        //left
                        TimeUnit.MILLISECONDS.sleep(timeRC5)
                        sendNec(0xFB58A7, false)         // Up
                        TimeUnit.MILLISECONDS.sleep(timeRC5)
                        sendNec(0xFB609F, true)         //OK
                        timer.cancel()
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }

            smartBoxOnOf.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        smartBoxOnOf.setBackgroundResource(R.drawable.b_exit_h)
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        smartBoxOnOf.setBackgroundResource(R.drawable.b_exit)
                        sendNec(0xFB38C7, true) // вкл AndroidBox
                        timer.cancel()
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }

            num0a.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        num0a.setBackgroundResource(R.drawable.b_0_h)
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        num0a.setBackgroundResource(R.drawable.b_0)
                        sendNec(0xFB30CF, true)
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }

            num1a.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        num1a.setBackgroundResource(R.drawable.b_1_h)
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        num1a.setBackgroundResource(R.drawable.b_1)
                        sendNec(0xFB2AD5, true)
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            num2a.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        num2a.setBackgroundResource(R.drawable.b_2_h)
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        num2a.setBackgroundResource(R.drawable.b_2)
                        sendNec(0xFB6897, true)
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            num3a.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        num3a.setBackgroundResource(R.drawable.b_3_h)
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        num3a.setBackgroundResource(R.drawable.b_3)
                        sendNec(0xFBA857, true)
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            num4a.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        num4a.setBackgroundResource(R.drawable.b_4_h)
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        num4a.setBackgroundResource(R.drawable.b_4)
                        sendNec(0xFB0AF5, true)
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            num5a.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        num5a.setBackgroundResource(R.drawable.b_5_h)
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        num5a.setBackgroundResource(R.drawable.b_5)
                        sendNec(0xFB48B7, true)
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            num6a.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        num6a.setBackgroundResource(R.drawable.b_6_h)
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        num6a.setBackgroundResource(R.drawable.b_6)
                        sendNec(0xFB8877, true)
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            num7a.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        num7a.setBackgroundResource(R.drawable.b_7_h)
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        num7a.setBackgroundResource(R.drawable.b_7)
                        sendNec(0xFB32CD, true)
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            num8a.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        num8a.setBackgroundResource(R.drawable.b_8_h)
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        num8a.setBackgroundResource(R.drawable.b_8)
                        sendNec(0xFB708F, true)
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            num9a.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        num9a.setBackgroundResource(R.drawable.b_9_h)
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {
                        num9a.setBackgroundResource(R.drawable.b_9)
                        sendNec(0xFBB04F, true)
                    }
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
        }
        return binding.root
    }


    private fun timerStart(s:String) {
        timer.schedule(object : TimerTask() {
            override fun run() {
                if (s == "a95Up"){sendNec(0xFB58A7, false)}
                if (s == "a95Down"){sendNec(0xFB12ED, false)}
                if (s == "a95Left"){sendNec(0xFBE21D, false)}
                if (s == "a95Right"){sendNec(0xFBE01F, false)}
                if (s == "a95VolUp"){sendNec(0xFBBA45, true)}
                if (s == "a95VolDown"){sendNec(0xFB3AC5, true)}
            }
        }, 0, 170)
    }

    companion object {
        @JvmStatic
        fun newInstance() =
            Fragment1().apply {
                arguments = Bundle().apply {
                }
            }
    }

    private fun onClickListener(): View.OnClickListener {
        return View.OnClickListener {
            when (it.id) {
                R.id.combiPwrBtn -> combiPower()
              //  R.id.combiMuteBtn -> sendRC5(0xD) // Mute Hisense
              //  R.id.combiBackBtn -> sendNec(0xFB50AF, true)
                //R.id.combiOkBtn -> sendNec(0xFB609F, true)
                //R.id.yuotube -> sendNec(0xFBD22D, true)
                //R.id.num0a -> sendNec(0xFB30CF, true)
                //R.id.num1a -> sendNec(0xFB2AD5, true)
               // R.id.num2a -> sendNec(0xFB6897, true)
                //R.id.num3a -> sendNec(0xFBA857, true)
                //R.id.num4a -> sendNec(0xFB0AF5, true)
               // R.id.num5a ->sendNec(0xFB48B7, true)
                //R.id.num6a -> sendNec(0xFB8877, true)
                //R.id.num7a -> sendNec(0xFB32CD, true)
               // R.id.num8a -> sendNec(0xFB708F, true)
                //R.id.num9a ->sendNec(0xFBB04F, true)
            }
        }
    }

    private fun combiPower() {
        sendRC5(0xC)  // вкл Hisense
        TimeUnit.MILLISECONDS.sleep(timeRC5)
        sendNec(0xFB38C7, true) // вкл AndroidBox
        TimeUnit.MILLISECONDS.sleep(timeRC5)
        sendNec(0x20DF10EF, false) // вкл LG tv
    }

    private fun sendRC5(codeHex: Long) {
        activity?.let {
            (it as MainActivity).sendRC5Main(codeHex,true)
        }
    }

    private fun sendNec(code: Long, v:Boolean) {
        activity?.let {
            (it as MainActivity).sendNecMain(code, v)
        }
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