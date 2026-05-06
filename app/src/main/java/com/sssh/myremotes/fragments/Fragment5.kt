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
import com.sssh.myremotes.databinding.Fragment5Binding
import java.util.Timer
import java.util.TimerTask

class Fragment5 : Fragment() {
    private lateinit var binding: Fragment5Binding
    private var timer = Timer()
    @SuppressLint("ClickableViewAccessibility")
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        arguments?.let {
            //        ip = it.getString(ARG_PARAM1)
        }
        binding = Fragment5Binding.inflate(inflater, container, false)
        binding.apply {
            tvLgPwrBtn.setOnClickListener(onClickListener())
            tvLgEnergyBtn.setOnClickListener(onClickListener())
            tvLgAVModeBtn.setOnClickListener(onClickListener())
            tvLgInputBtn.setOnClickListener(onClickListener())
            tvLgTvRadioBtn.setOnClickListener(onClickListener())
            tvLg1Btn.setOnClickListener(onClickListener())
            tvLg2Btn.setOnClickListener(onClickListener())
            tvLg3Btn.setOnClickListener(onClickListener())
            tvLg4Btn.setOnClickListener(onClickListener())
            tvLg5Btn.setOnClickListener(onClickListener())
            tvLg6Btn.setOnClickListener(onClickListener())
            tvLg7Btn.setOnClickListener(onClickListener())
            tvLg8Btn.setOnClickListener(onClickListener())
            tvLg9Btn.setOnClickListener(onClickListener())
            tvLg0Btn.setOnClickListener(onClickListener())
            tvLgListBtn.setOnClickListener(onClickListener())
            tvLgQViewBtn.setOnClickListener(onClickListener())
            tvLgUpBtn.setOnClickListener(onClickListener())
            tvLgDownBtn.setOnClickListener(onClickListener())
            tvLgLeftBtn.setOnClickListener(onClickListener())
            tvLgRightBtn.setOnClickListener(onClickListener())
            tvLgOkBtn.setOnClickListener(onClickListener())
            tvLgBackBtn.setOnClickListener(onClickListener())
            tvLgInfoBtn.setOnClickListener(onClickListener())
            tvLgExitBtn.setOnClickListener(onClickListener())
            tvLgRedBtn.setOnClickListener(onClickListener())
            tvLgGreenBtn.setOnClickListener(onClickListener())
            tvLgYellowBtn.setOnClickListener(onClickListener())
            tvLgBlueBtn.setOnClickListener(onClickListener())
            tvLgTextBtn.setOnClickListener(onClickListener())
            tvLgTOptBtn.setOnClickListener(onClickListener())
            tvLgSubtitleBtn.setOnClickListener(onClickListener())
            tvLgStopBtn.setOnClickListener(onClickListener())
            tvLgPlayBtn.setOnClickListener(onClickListener())
            tvLgPauseBtn.setOnClickListener(onClickListener())
            tvLgPrevBtn.setOnClickListener(onClickListener())
            tvLgNextBtn.setOnClickListener(onClickListener())
            tvLgAdBtn.setOnClickListener(onClickListener())
            tvLgFavBtn.setOnClickListener(onClickListener())
            tvLgRatioBtn.setOnClickListener(onClickListener())
            tvLgMuteBtn.setOnClickListener(onClickListener())
            tvLgChpBtn.setOnClickListener(onClickListener())
            tvLgChmBtn.setOnClickListener(onClickListener())
            tvLgQuideBtn.setOnClickListener(onClickListener())
            tvLgHomeBtn.setOnClickListener(onClickListener())
            tvLgSettingsBtn.setOnClickListener(onClickListener())
            tvLgQmenuBtn.setOnClickListener(onClickListener())
            tvLgVolmBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        timer = Timer()
                        timerStart("tvDown")
                    }
                    MotionEvent.ACTION_MOVE -> {}
                    MotionEvent.ACTION_UP -> {timer.cancel()}
                    MotionEvent.ACTION_CANCEL -> {}
                    else -> {}
                }
                true
            }
            tvLgVolpBtn.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        timer = Timer()
                        timerStart("tvUp")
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
    companion object {
        @JvmStatic
        fun newInstance() = Fragment5().apply {
            arguments = Bundle().apply {
                //          putString(ARG_PARAM1, param1)
            }
        }
    }

    private fun onClickListener():View.OnClickListener{
        return View.OnClickListener {
            when (it.id){
                R.id.tvLgPwrBtn -> sendNec(0x20DF10EF)
                R.id.tvLgEnergyBtn -> sendNec(0x20DFA956)
                R.id.tvLgAVModeBtn -> sendNec(0x20DF0CF3)
                R.id.tvLgInputBtn -> sendNec(0x20DFD02F)
                R.id.tvLgTvRadioBtn -> sendNec(0x20DF0FF0)
                R.id.tvLg1Btn -> sendNec(0x20DF8877)
                R.id.tvLg2Btn -> sendNec(0x20DF48B7)
                R.id.tvLg3Btn -> sendNec(0x20DFC837)
                R.id.tvLg4Btn -> sendNec(0x20DF28D7)
                R.id.tvLg5Btn -> sendNec(0x20DFA857)
                R.id.tvLg6Btn -> sendNec(0x20DF6897)
                R.id.tvLg7Btn -> sendNec(0x20DFE817)
                R.id.tvLg8Btn -> sendNec(0x20DF18E7)
                R.id.tvLg9Btn -> sendNec(0x20DF9867)
                R.id.tvLgListBtn -> sendNec(0x20DFCA35)
                R.id.tvLg0Btn -> sendNec(0x20DF08F7)
                R.id.tvLgQViewBtn -> sendNec(0x20DF58A7)
                R.id.tvLgUpBtn -> sendNec(0x20DF02FD)
                R.id.tvLgDownBtn -> sendNec(0x20DF827D)
                R.id.tvLgLeftBtn -> sendNec(0x20DFE01F)
                R.id.tvLgRightBtn -> sendNec(0x20DF609F)
                R.id.tvLgOkBtn -> sendNec(0x20DF22DD)
                R.id.tvLgBackBtn -> sendNec(0x20DF14EB)
                R.id.tvLgInfoBtn -> sendNec(0x20DF55AA)
                R.id.tvLgExitBtn -> sendNec(0x20DFDA25)
                R.id.tvLgRedBtn -> sendNec(0x20DF4EB1)
                R.id.tvLgGreenBtn -> sendNec(0x20DF8E71)
                R.id.tvLgYellowBtn -> sendNec(0x20DFC639)
                R.id.tvLgBlueBtn -> sendNec(0x20DF8679)
                R.id.tvLgTextBtn -> sendNec(0x20DF04FB)
                R.id.tvLgTOptBtn -> sendNec(0x20DF847B)
                R.id.tvLgSubtitleBtn -> sendNec(0x20DF9C63)
                R.id.tvLgStopBtn -> sendNec(0x20DF8D72)
                R.id.tvLgPlayBtn -> sendNec(0x20DF0DF2)
                R.id.tvLgPauseBtn -> sendNec(0x20DF5DA2)
                R.id.tvLgPrevBtn -> sendNec(0x20DFF10E)
                R.id.tvLgNextBtn -> sendNec(0x20DF718E)
                R.id.tvLgAdBtn -> sendNec(0x20DF8976)
                R.id.tvLgFavBtn -> sendNec(0x20DF7887)
                R.id.tvLgRatioBtn -> sendNec(0x20DF9E61)
                R.id.tvLgMuteBtn -> sendNec(0x20DF906F)
                R.id.tvLgChpBtn -> sendNec(0x20DF00FF)
                R.id.tvLgChmBtn -> sendNec(0x20DF807F)
                R.id.tvLgQuideBtn -> sendNec(0x20DFD52A)
                R.id.tvLgSettingsBtn -> sendNec(0x20DFC23D)
                R.id.tvLgHomeBtn -> sendNec(0x20DF3EC1)
                R.id.tvLgQmenuBtn -> sendNec(0x20DFA25D)
            }
        }
    }

    private fun timerStart(s:String) {
        timer.schedule(object : TimerTask() {
            override fun run() {
                if (s == "tvUp"){sendNec(0x20DF40BF)}
                if (s == "tvDown"){sendNec(0x20DFC03F)}
            }
        }, 0, 200)
    }

    private fun sendNec(code: Long) {
        activity?.let {
            (it as MainActivity).sendNecMain(code,true)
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