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
import com.sssh.myremotes.databinding.Fragment3Binding
import java.util.Timer
import java.util.TimerTask

class Fragment3 : Fragment() {
    private lateinit var binding: Fragment3Binding
    private var timer = Timer()
    @SuppressLint("ClickableViewAccessibility")
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        arguments?.let {
            //ip = it.getString(ARG_PARAM1)
        }
        binding = Fragment3Binding.inflate(inflater, container, false)
        binding.apply {
            tvPwrHBtn.setOnClickListener(onClickListener())
            tvSourceHBtn.setOnClickListener(onClickListener())
            tvDtvBtn.setOnClickListener(onClickListener())
            tvRadioHBtn.setOnClickListener(onClickListener())
            tvZoomBtn.setOnClickListener(onClickListener())
            tvMuteBtn.setOnClickListener(onClickListener())
            tvMediaBtn.setOnClickListener(onClickListener())
            tvSleepBtn.setOnClickListener(onClickListener())
            tvIiBtn.setOnClickListener(onClickListener())
            tvLangBtn.setOnClickListener(onClickListener())
            tvSubtitleBtn.setOnClickListener(onClickListener())
            tvFavBtn.setOnClickListener(onClickListener())
            tvFavmBtn.setOnClickListener(onClickListener())
            tvFavpBtn.setOnClickListener(onClickListener())
            tvRedBtn.setOnClickListener(onClickListener())
            tvGreenBtn.setOnClickListener(onClickListener())
            tvYellowBtn.setOnClickListener(onClickListener())
            tvBlueBtn.setOnClickListener(onClickListener())
            tvMenuBtn.setOnClickListener(onClickListener())
            tvExitBtn.setOnClickListener(onClickListener())
            tvUpHBtn.setOnClickListener(onClickListener())
            tvDownHBtn.setOnClickListener(onClickListener())
            tvLeftHBtn.setOnClickListener(onClickListener())
            tvRightHBtn.setOnClickListener(onClickListener())
            tvOkHBtn.setOnClickListener(onClickListener())
            tvInfoBtn.setOnClickListener(onClickListener())
            tvEpgBtn.setOnClickListener(onClickListener())
            tvChpBtn.setOnClickListener(onClickListener())
            tvChmBtn.setOnClickListener(onClickListener())
            tvPictureBtn.setOnClickListener(onClickListener())
            tvSoundBtn.setOnClickListener(onClickListener())
           // tvVolmBtn.setOnClickListener(onClickListener())
           // tvVolpBtn.setOnClickListener(onClickListener())
            tvVolmBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        timer = Timer()
                        timerStart("hisenseDown")
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {timer.cancel()}
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }

            tvVolpBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        timer = Timer()
                        timerStart("hisenseUp")
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {timer.cancel()}
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }


            tv1Btn.setOnClickListener(onClickListener())
            tv2Btn.setOnClickListener(onClickListener())
            tv3Btn.setOnClickListener(onClickListener())
            tv4Btn.setOnClickListener(onClickListener())
            tv5Btn.setOnClickListener(onClickListener())
            tv6Btn.setOnClickListener(onClickListener())
            tv7Btn.setOnClickListener(onClickListener())
            tv8Btn.setOnClickListener(onClickListener())
            tv9Btn.setOnClickListener(onClickListener())
            tvStillBtn.setOnClickListener(onClickListener())
            tv0Btn.setOnClickListener(onClickListener())
            tvRecallBtn.setOnClickListener(onClickListener())
            tvTextBtn.setOnClickListener(onClickListener())
            tvPlayPauseBtn.setOnClickListener(onClickListener())
            tvBackBtn.setOnClickListener(onClickListener())
            tvForwardBtn.setOnClickListener(onClickListener())
            tvStopBtn.setOnClickListener(onClickListener())
            tvBack2Btn.setOnClickListener(onClickListener())
            tvForward2Btn.setOnClickListener(onClickListener())
        }
        return binding.root
    }

    companion object {
        @JvmStatic
        fun newInstance() = Fragment3().apply {
            arguments = Bundle().apply {
              //  putString(ARG_PARAM1, param1)
            }
        }
    }

    private fun onClickListener():View.OnClickListener{
        return View.OnClickListener {
            when (it.id){
                R.id.tvPwrHBtn -> sendRC5(0xC)
                R.id.tvSourceHBtn -> sendRC5(0x38)
                R.id.tvDtvBtn -> sendRC5(0x3F)
                R.id.tvRadioHBtn -> sendRC5(0x2C)
                R.id.tvZoomBtn -> sendRC5(0xB)
                R.id.tvMuteBtn -> sendRC5(0xD)
                R.id.tvMediaBtn -> sendRC5(0x17)
                R.id.tvSleepBtn -> sendRC5(0x26)
                R.id.tvIiBtn -> sendRC5(0x23)
                R.id.tvLangBtn -> sendRC5(0x3E)
                R.id.tvSubtitleBtn -> sendRC5(0x19)
                R.id.tvFavBtn -> sendRC5(0x1E)
                R.id.tvFavmBtn -> sendRC5(0x1A)
                R.id.tvFavpBtn -> sendRC5(0x18)
                R.id.tvRedBtn -> sendRC5(0x37)
                R.id.tvGreenBtn -> sendRC5(0x36)
                R.id.tvYellowBtn -> sendRC5(0x32)
                R.id.tvBlueBtn -> sendRC5(0x34)
                R.id.tvMenuBtn -> sendRC5(0x2E)
                R.id.tvExitBtn -> sendRC5(0x1F)
                R.id.tvUpHBtn -> sendRC5(0x2F)
                R.id.tvDownHBtn -> sendRC5(0x30)
                R.id.tvLeftHBtn -> sendRC5(0x31)
                R.id.tvRightHBtn -> sendRC5(0x33)
                R.id.tvOkHBtn -> sendRC5(0x1B)
                R.id.tvInfoBtn -> sendRC5(0xF)
                R.id.tvEpgBtn -> sendRC5(0x35)
                R.id.tvChpBtn -> sendRC5(0x20)
                R.id.tvChmBtn -> sendRC5(0x21)
                R.id.tvPictureBtn -> sendRC5(0xE)
                R.id.tvSoundBtn -> sendRC5(0x24)
               // R.id.tvVolpBtn -> sendRC5(0x10)
               // R.id.tvVolmBtn -> sendRC5(0x11)
                R.id.tv1Btn -> sendRC5(0x1)
                R.id.tv2Btn -> sendRC5(0x2)
                R.id.tv3Btn -> sendRC5(0x3)
                R.id.tv4Btn -> sendRC5(0x4)
                R.id.tv5Btn -> sendRC5(0x5)
                R.id.tv6Btn -> sendRC5(0x6)
                R.id.tv7Btn -> sendRC5(0x7)
                R.id.tv8Btn -> sendRC5(0x8)
                R.id.tv9Btn -> sendRC5(0x9)
                R.id.tvStillBtn -> sendRC5(0x3D)
                R.id.tv0Btn -> sendRC5(0x0)
                R.id.tvRecallBtn -> sendRC5(0x22)
                R.id.tvTextBtn -> sendRC5(0x27)
                R.id.tvPlayPauseBtn -> sendRC5(0x39)
                R.id.tvBackBtn -> sendRC5(0x3C)
                R.id.tvForwardBtn -> sendRC5(0x3B)
                R.id.tvStopBtn -> sendRC5(0x3A)
                R.id.tvBack2Btn -> sendRC5(0x25)
                R.id.tvForward2Btn -> sendRC5(0x29)
            }
        }
    }

    private fun sendRC5(codeHex: Long) {
        activity?.let {
            (it as MainActivity).sendRC5Main(codeHex,true)
        }
    }

    private fun timerStart(s:String) {
        timer.schedule(object : TimerTask() {
            override fun run() {
                if (s == "hisenseDown"){sendRC5(0x11)}
                if (s == "hisenseUp"){sendRC5(0x10)}
            }
        }, 0, 200)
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