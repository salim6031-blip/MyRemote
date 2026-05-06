package com.sssh.myremotes.fragments

import android.os.*
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.sssh.myremotes.MainActivity
import com.sssh.myremotes.R
import com.sssh.myremotes.databinding.Fragment2Binding

class Fragment2 : Fragment() {
    private lateinit var binding: Fragment2Binding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        arguments?.let {
            // ip = it.getString(ARG_PARAM1)
        }
        binding = Fragment2Binding.inflate(inflater, container, false)
        binding.apply {
            pwrBtn.setOnClickListener(onClickListener())
            muteBtn.setOnClickListener(onClickListener())
            playBtn.setOnClickListener(onClickListener())
            usbBtn.setOnClickListener(onClickListener())
            recBtn.setOnClickListener(onClickListener())
            infoBtn.setOnClickListener(onClickListener())
            redBtn.setOnClickListener(onClickListener())
            greenBtn.setOnClickListener(onClickListener())
            yellowBtn.setOnClickListener(onClickListener())
            blueBtn.setOnClickListener(onClickListener())
            upBtn.setOnClickListener(onClickListener())
            downBtn.setOnClickListener(onClickListener())
            leftBtn.setOnClickListener(onClickListener())
            rightBtn.setOnClickListener(onClickListener())
            okBtn.setOnClickListener(onClickListener())
            favBtn.setOnClickListener(onClickListener())
            satBtn.setOnClickListener(onClickListener())
            menuBtn.setOnClickListener(onClickListener())
            exitBtn.setOnClickListener(onClickListener())
            btn1.setOnClickListener(onClickListener())
            btn2.setOnClickListener(onClickListener())
            btn3.setOnClickListener(onClickListener())
            btn4.setOnClickListener(onClickListener())
            btn5.setOnClickListener(onClickListener())
            btn6.setOnClickListener(onClickListener())
            btn7.setOnClickListener(onClickListener())
            btn8.setOnClickListener(onClickListener())
            btn9.setOnClickListener(onClickListener())
            btn0.setOnClickListener(onClickListener())
            stBtn.setOnClickListener(onClickListener())
            txtBtn.setOnClickListener(onClickListener())
            recallBtn.setOnClickListener(onClickListener())
            audioBtn.setOnClickListener(onClickListener())
            pPlusBtn.setOnClickListener(onClickListener())
            pMinusBtn.setOnClickListener(onClickListener())
            epgBtn.setOnClickListener(onClickListener())
            tvradBtn.setOnClickListener(onClickListener())
            tvPwr2Btn.setOnClickListener(onClickListener())
            tvMute2Btn.setOnClickListener(onClickListener())
        }
        return binding.root
    }

    companion object {
        @JvmStatic
        fun newInstance() = Fragment2().apply {
            arguments = Bundle().apply {
                // putString(ARG_PARAM1, param1)
            }
        }
    }

    private fun onClickListener(): View.OnClickListener {
        return View.OnClickListener {
            when (it.id) {
                R.id.pwrBtn -> sendNec(0x80BF3BC4)
                R.id.muteBtn -> sendNec(0x80BFD12E)
                R.id.playBtn -> sendNec(0x80BF936C)
                R.id.usbBtn -> sendNec(0x80BF13EC)
                R.id.recBtn -> sendNec(0x80BF9966)
                R.id.infoBtn -> sendNec(0x80BFB34C)
                R.id.redBtn -> sendNec(0x80BFE31C)
                R.id.greenBtn -> sendNec(0x80BF639C)
                R.id.yellowBtn -> sendNec(0x80BFA35C)
                R.id.blueBtn -> sendNec(0x80BF23DC)
                R.id.favBtn -> sendNec(0x80BFF906)
                R.id.satBtn -> sendNec(0x80BFD926)
                R.id.menuBtn -> sendNec(0x80BF2BD4)
                R.id.exitBtn -> sendNec(0x80BFEB14)
                R.id.upBtn -> sendNec(0x80BF7B84)
                R.id.downBtn -> sendNec(0x80BF6B94)
                R.id.leftBtn -> sendNec(0x80BFDB24)
                R.id.rightBtn -> sendNec(0x80BF1BE4)
                R.id.okBtn -> sendNec(0x80BF5BA4)
                R.id.stBtn -> sendNec(0x80BFB946)
                R.id.txtBtn -> sendNec(0x80BFBB44)
                R.id.recallBtn -> sendNec(0x80BFC13E)
                R.id.audioBtn -> sendNec(0x80BF738C)
                R.id.pPlusBtn -> sendNec(0x80BF0BF4)
                R.id.pMinusBtn -> sendNec(0x80BF33CC)
                R.id.btn1 -> sendNec(0x80BF718E)
                R.id.btn2 -> sendNec(0x80BF619E)
                R.id.btn3 -> sendNec(0x80BFF10E)
                R.id.btn4 -> sendNec(0x80BF49B6)
                R.id.btn5 -> sendNec(0x80BFE11E)
                R.id.btn6 -> sendNec(0x80BFC936)
                R.id.btn7 -> sendNec(0x80BF6996)
                R.id.btn8 -> sendNec(0x80BF41BE)
                R.id.btn9 -> sendNec(0x80BFE916)
                R.id.btn0 -> sendNec(0x80BF59A6)
                R.id.epgBtn -> sendNec(0x80BFFB04)
                R.id.tvradBtn -> sendNec(0x80BF916E)
                R.id.tvPwr2Btn -> sendRC5(0xC)
                R.id.tvMute2Btn -> sendRC5(0xD)
            }
        }
    }

    private fun sendNec(code: Long) {
        activity?.let {
            (it as MainActivity).sendNecMain(code,true)
        }
    }

    private fun sendRC5(codeHex: Long) {
        activity?.let {
            (it as MainActivity).sendRC5Main(codeHex,true)
        }
    }



}