package com.sssh.myremotes.fragments

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import com.sssh.myremotes.MainActivity
import com.sssh.myremotes.R
import com.sssh.myremotes.databinding.Fragment4Binding
import java.util.Timer
import java.util.TimerTask

class Fragment4 : Fragment() {
    private lateinit var binding: Fragment4Binding
    private var timer = Timer()
    @SuppressLint("ClickableViewAccessibility")
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        arguments?.let {
            //      ip = it.getString(ARG_PARAM1)
        }

        binding = Fragment4Binding.inflate(inflater, container, false)
        binding.apply {
            a95pwrBtn.setOnClickListener(onClickListener())
            a95ytBtn.setOnClickListener(onClickListener())
            a95netflixBtn.setOnClickListener(onClickListener())
            a95inBtn.setOnClickListener(onClickListener())
            a95helpBtn.setOnClickListener(onClickListener())
            a95HomeBtn.setOnClickListener(onClickListener())
            a95BackBtn.setOnClickListener(onClickListener())
            a95mouseBtn.setOnClickListener(onClickListener())
            a95MenuBtn.setOnClickListener(onClickListener())
            a95okBtn.setOnClickListener(onClickListener())
            a95btn1.setOnClickListener(onClickListener())
            a95btn2.setOnClickListener(onClickListener())
            a95btn3.setOnClickListener(onClickListener())
            a95btn4.setOnClickListener(onClickListener())
            a95btn5.setOnClickListener(onClickListener())
            a95btn6.setOnClickListener(onClickListener())
            a95btn7.setOnClickListener(onClickListener())
            a95btn8.setOnClickListener(onClickListener())
            a95btn9.setOnClickListener(onClickListener())
            a95btn0.setOnClickListener(onClickListener())
            a95funcBtn.setOnClickListener(onClickListener())
            a95deleteBtn.setOnClickListener(onClickListener())
            a95upBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        timer = Timer()
                        timerStart("a95Up")
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {timer.cancel()}
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            a95downBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        timer = Timer()
                        timerStart("a95Down")
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {timer.cancel()}
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            a95leftBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        timer = Timer()
                        timerStart("a95Left")
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {timer.cancel()}
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            a95rightBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        timer = Timer()
                        timerStart("a95Right")
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {timer.cancel()}
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }

            a95volDownBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        timer = Timer()
                        timerStart("a95VolDown")
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {timer.cancel()}
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            a95volUpBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        timer = Timer()
                        timerStart("a95VolUp")
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {timer.cancel()}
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
                if (s == "a95Down"){sendNec(0xFB12ED,false)}
                if (s == "a95Left"){sendNec(0xFBE21D,false)}
                if (s == "a95Right"){sendNec(0xFBE01F,false)}
                if (s == "a95VolUp"){sendNec(0xFBBA45, true)}
                if (s == "a95VolDown"){sendNec(0xFB3AC5, true)}
            }
        }, 0, 170)
    }

    companion object {
        @JvmStatic
        fun newInstance() = Fragment4().apply {
            arguments = Bundle().apply {
                //putString(ARG_PARAM1, param1)
            }
        }
    }

    private fun onClickListener():View.OnClickListener{
        return View.OnClickListener {
            when (it.id){
                R.id.a95pwrBtn -> sendNec(0xFB38C7, true)
                R.id.a95ytBtn -> sendNec(0xFBD22D, true)
                R.id.a95netflixBtn -> sendNec(0xFBF20D, true)
                R.id.a95inBtn -> sendNec(0xFB807F, true)
                R.id.a95helpBtn -> sendNec(0xFBFA05, true)
                R.id.a95HomeBtn -> sendNec(0xFB42BD, true)
                R.id.a95BackBtn -> sendNec(0xFB50AF, true)
                R.id.a95mouseBtn -> sendNec(0xFBC03F, true)
                R.id.a95MenuBtn -> sendNec(0xFB18E7, true)
                R.id.a95okBtn -> sendNec(0xFB609F, true)
                R.id.a95btn1 -> sendNec(0xFB2AD5, true)
                R.id.a95btn2 -> sendNec(0xFB6897, true)
                R.id.a95btn3 -> sendNec(0xFBA857, true)
                R.id.a95btn4 -> sendNec(0xFB0AF5, true)
                R.id.a95btn5 ->sendNec(0xFB48B7, true)
                R.id.a95btn6 -> sendNec(0xFB8877, true)
                R.id.a95btn7 -> sendNec(0xFB32CD, true)
                R.id.a95btn8 -> sendNec(0xFB708F, true)
                R.id.a95btn9 ->sendNec(0xFBB04F, true)
                R.id.a95funcBtn -> sendNec(0xFB827D, true)
                R.id.a95btn0 -> sendNec(0xFB30CF, true)
                R.id.a95deleteBtn -> sendNec(0xFB08F7, true)
            }
        }
    }

    private fun sendNec(code: Long, vibro:Boolean) {
        activity?.let {
            (it as MainActivity).sendNecMain(code,vibro)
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

